package bytedance.jvm.time.zone;

import bytedance.jvm.time.Clock;
import bytedance.jvm.time.Duration;
import bytedance.jvm.time.Instant;
import bytedance.jvm.time.LocalDate;
import bytedance.jvm.time.LocalDateTime;
import bytedance.jvm.time.ZoneOffset;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes49.dex */
public final class ZoneRules implements Serializable {
    public static final long serialVersionUID = 3044319355680032515L;
    public final transient ConcurrentMap<Integer, ZoneOffsetTransition[]> a = new ConcurrentHashMap();
    public final ZoneOffsetTransitionRule[] lastRules;
    public final long[] savingsInstantTransitions;
    public final LocalDateTime[] savingsLocalTransitions;
    public final ZoneOffset[] standardOffsets;
    public final long[] standardTransitions;
    public final TimeZone timeZone;
    public final ZoneOffset[] wallOffsets;
    public static final long[] EMPTY_LONG_ARRAY = new long[0];
    public static final ZoneOffsetTransitionRule[] EMPTY_LASTRULES = new ZoneOffsetTransitionRule[0];
    public static final LocalDateTime[] EMPTY_LDT_ARRAY = new LocalDateTime[0];
    public static final ZoneOffsetTransition[] NO_TRANSITIONS = new ZoneOffsetTransition[0];

    private Object writeReplace() {
        byte b;
        if (this.timeZone != null) {
            b = 100;
        } else {
            b = 1;
        }
        return new Ser(b, this);
    }

    public List<ZoneOffsetTransitionRule> getTransitionRules() {
        ZoneOffsetTransitionRule[] zoneOffsetTransitionRuleArr = this.lastRules;
        ArrayList arrayList = new ArrayList(zoneOffsetTransitionRuleArr.length);
        for (ZoneOffsetTransitionRule zoneOffsetTransitionRule : zoneOffsetTransitionRuleArr) {
            Objects.requireNonNull(zoneOffsetTransitionRule);
            arrayList.add(zoneOffsetTransitionRule);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public List<ZoneOffsetTransition> getTransitions() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < this.savingsInstantTransitions.length) {
            long j = this.savingsInstantTransitions[i];
            ZoneOffset[] zoneOffsetArr = this.wallOffsets;
            ZoneOffset zoneOffset = zoneOffsetArr[i];
            i++;
            arrayList.add(new ZoneOffsetTransition(j, zoneOffset, zoneOffsetArr[i]));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int hashCode() {
        return ((((Objects.hashCode(this.timeZone) ^ Arrays.hashCode(this.standardTransitions)) ^ Arrays.hashCode(this.standardOffsets)) ^ Arrays.hashCode(this.savingsInstantTransitions)) ^ Arrays.hashCode(this.wallOffsets)) ^ Arrays.hashCode(this.lastRules);
    }

    public boolean isFixedOffset() {
        TimeZone timeZone = this.timeZone;
        if (timeZone != null) {
            if (!timeZone.useDaylightTime() && this.timeZone.getDSTSavings() == 0 && previousTransition(Instant.now()) == null) {
                return true;
            }
            return false;
        }
        if (this.savingsInstantTransitions.length == 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        if (this.timeZone != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ZoneRules[timeZone=");
            sb.append(this.timeZone.getID());
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ZoneRules[currentStandardOffset=");
        sb2.append(this.standardOffsets[r1.length - 1]);
        sb2.append("]");
        return StringBuilderCache.release(sb2);
    }

    public static ZoneOffset LJ(int i) {
        return ZoneOffset.ofTotalSeconds(i / 1000);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static ZoneRules of(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return new ZoneRules(zoneOffset);
    }

    public static ZoneRules readExternalTimeZone(DataInput dataInput) {
        return new ZoneRules(TimeZone.getTimeZone(dataInput.readUTF()));
    }

    public ZoneOffsetTransition getTransition(LocalDateTime localDateTime) {
        Object objLIZLLL = LIZLLL(localDateTime);
        if (objLIZLLL instanceof ZoneOffsetTransition) {
            return (ZoneOffsetTransition) objLIZLLL;
        }
        return null;
    }

    public boolean isDaylightSavings(Instant instant) {
        return !getStandardOffset(instant).equals(getOffset(instant));
    }

    public void writeExternalTimeZone(DataOutput dataOutput) {
        dataOutput.writeUTF(this.timeZone.getID());
    }

    public ZoneOffset getOffset(LocalDateTime localDateTime) {
        Object objLIZLLL = LIZLLL(localDateTime);
        if (objLIZLLL instanceof ZoneOffsetTransition) {
            return ((ZoneOffsetTransition) objLIZLLL).getOffsetBefore();
        }
        return (ZoneOffset) objLIZLLL;
    }

    public List<ZoneOffset> getValidOffsets(LocalDateTime localDateTime) {
        Object objLIZLLL = LIZLLL(localDateTime);
        if (objLIZLLL instanceof ZoneOffsetTransition) {
            return ((ZoneOffsetTransition) objLIZLLL).getValidOffsets();
        }
        return Collections.singletonList(objLIZLLL);
    }

    public ZoneRules(ZoneOffset zoneOffset) {
        ZoneOffset[] zoneOffsetArr = {zoneOffset};
        this.standardOffsets = zoneOffsetArr;
        long[] jArr = EMPTY_LONG_ARRAY;
        this.standardTransitions = jArr;
        this.savingsInstantTransitions = jArr;
        this.savingsLocalTransitions = EMPTY_LDT_ARRAY;
        this.wallOffsets = zoneOffsetArr;
        this.lastRules = EMPTY_LASTRULES;
        this.timeZone = null;
    }

    public Duration getDaylightSavings(Instant instant) {
        if (this.timeZone != null) {
            return Duration.ofMillis(r2.getOffset(instant.toEpochMilli()) - this.timeZone.getRawOffset());
        }
        if (this.savingsInstantTransitions.length == 0) {
            return Duration.ZERO;
        }
        return Duration.ofSeconds(getOffset(instant).getTotalSeconds() - getStandardOffset(instant).getTotalSeconds());
    }

    public ZoneOffset getStandardOffset(Instant instant) {
        TimeZone timeZone = this.timeZone;
        if (timeZone != null) {
            return LJ(timeZone.getRawOffset());
        }
        if (this.savingsInstantTransitions.length == 0) {
            return this.standardOffsets[0];
        }
        int iBinarySearch = Arrays.binarySearch(this.standardTransitions, instant.getEpochSecond());
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return this.standardOffsets[iBinarySearch + 1];
    }

    public ZoneRules(TimeZone timeZone) {
        ZoneOffset[] zoneOffsetArr = {LJ(timeZone.getRawOffset())};
        this.standardOffsets = zoneOffsetArr;
        long[] jArr = EMPTY_LONG_ARRAY;
        this.standardTransitions = jArr;
        this.savingsInstantTransitions = jArr;
        this.savingsLocalTransitions = EMPTY_LDT_ARRAY;
        this.wallOffsets = zoneOffsetArr;
        this.lastRules = EMPTY_LASTRULES;
        this.timeZone = timeZone;
    }

    public static ZoneRules readExternal(DataInput dataInput) throws IOException {
        long[] jArr;
        long[] jArr2;
        ZoneOffsetTransitionRule[] zoneOffsetTransitionRuleArr;
        int i = dataInput.readInt();
        if (i == 0) {
            jArr = EMPTY_LONG_ARRAY;
        } else {
            jArr = new long[i];
        }
        for (int i2 = 0; i2 < i; i2++) {
            jArr[i2] = Ser.readEpochSec(dataInput);
        }
        int i3 = i + 1;
        ZoneOffset[] zoneOffsetArr = new ZoneOffset[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            zoneOffsetArr[i4] = Ser.readOffset(dataInput);
        }
        int i5 = dataInput.readInt();
        if (i5 == 0) {
            jArr2 = EMPTY_LONG_ARRAY;
        } else {
            jArr2 = new long[i5];
        }
        for (int i6 = 0; i6 < i5; i6++) {
            jArr2[i6] = Ser.readEpochSec(dataInput);
        }
        int i7 = i5 + 1;
        ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            zoneOffsetArr2[i8] = Ser.readOffset(dataInput);
        }
        int i9 = dataInput.readByte();
        if (i9 == 0) {
            zoneOffsetTransitionRuleArr = EMPTY_LASTRULES;
        } else {
            zoneOffsetTransitionRuleArr = new ZoneOffsetTransitionRule[i9];
        }
        for (int i10 = 0; i10 < i9; i10++) {
            zoneOffsetTransitionRuleArr[i10] = ZoneOffsetTransitionRule.readExternal(dataInput);
        }
        return new ZoneRules(jArr, zoneOffsetArr, jArr2, zoneOffsetArr2, zoneOffsetTransitionRuleArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZoneRules)) {
            return false;
        }
        ZoneRules zoneRules = (ZoneRules) obj;
        if (Objects.equals(this.timeZone, zoneRules.timeZone) && Arrays.equals(this.standardTransitions, zoneRules.standardTransitions) && Arrays.equals(this.standardOffsets, zoneRules.standardOffsets) && Arrays.equals(this.savingsInstantTransitions, zoneRules.savingsInstantTransitions) && Arrays.equals(this.wallOffsets, zoneRules.wallOffsets) && Arrays.equals(this.lastRules, zoneRules.lastRules)) {
            return true;
        }
        return false;
    }

    public ZoneOffset getOffset(Instant instant) {
        TimeZone timeZone = this.timeZone;
        if (timeZone != null) {
            return LJ(timeZone.getOffset(instant.toEpochMilli()));
        }
        if (this.savingsInstantTransitions.length == 0) {
            return this.standardOffsets[0];
        }
        long epochSecond = instant.getEpochSecond();
        if (this.lastRules.length > 0) {
            if (epochSecond > this.savingsInstantTransitions[r1.length - 1]) {
                ZoneOffsetTransition[] zoneOffsetTransitionArrLIZIZ = LIZIZ(LIZJ(epochSecond, this.wallOffsets[r1.length - 1]));
                ZoneOffsetTransition zoneOffsetTransition = null;
                for (int i = 0; i < zoneOffsetTransitionArrLIZIZ.length; i++) {
                    zoneOffsetTransition = zoneOffsetTransitionArrLIZIZ[i];
                    if (epochSecond < zoneOffsetTransition.toEpochSecond()) {
                        return zoneOffsetTransition.getOffsetBefore();
                    }
                }
                return zoneOffsetTransition.getOffsetAfter();
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.savingsInstantTransitions, epochSecond);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        }
        return this.wallOffsets[iBinarySearch + 1];
    }

    public void writeExternal(DataOutput dataOutput) {
        dataOutput.writeInt(this.standardTransitions.length);
        for (long j : this.standardTransitions) {
            Ser.writeEpochSec(j, dataOutput);
        }
        for (ZoneOffset zoneOffset : this.standardOffsets) {
            Ser.writeOffset(zoneOffset, dataOutput);
        }
        dataOutput.writeInt(this.savingsInstantTransitions.length);
        for (long j2 : this.savingsInstantTransitions) {
            Ser.writeEpochSec(j2, dataOutput);
        }
        for (ZoneOffset zoneOffset2 : this.wallOffsets) {
            Ser.writeOffset(zoneOffset2, dataOutput);
        }
        dataOutput.writeByte(this.lastRules.length);
        for (ZoneOffsetTransitionRule zoneOffsetTransitionRule : this.lastRules) {
            zoneOffsetTransitionRule.writeExternal(dataOutput);
        }
    }

    public final ZoneOffsetTransition[] LIZIZ(int i) {
        Integer numValueOf = Integer.valueOf(i);
        ZoneOffsetTransition[] zoneOffsetTransitionArr = (ZoneOffsetTransition[]) ((ConcurrentHashMap) this.a).get(numValueOf);
        if (zoneOffsetTransitionArr != null) {
            return zoneOffsetTransitionArr;
        }
        if (this.timeZone != null) {
            if (i < 1800) {
                return NO_TRANSITIONS;
            }
            long epochSecond = LocalDateTime.of(i - 1, 12, 31, 0, 0).toEpochSecond(this.standardOffsets[0]);
            int offset = this.timeZone.getOffset(epochSecond * 1000);
            long j = 31968000 + epochSecond;
            ZoneOffsetTransition[] zoneOffsetTransitionArr2 = NO_TRANSITIONS;
            while (epochSecond < j) {
                long j2 = 7776000 + epochSecond;
                if (offset == this.timeZone.getOffset(j2 * 1000)) {
                    epochSecond = j2;
                } else {
                    while (j2 - epochSecond > 1) {
                        long j3 = j2 + epochSecond;
                        long j4 = j3 / 2;
                        if (j3 - (j4 * 2) != 0 && (((j3 ^ 2) >> 63) | 1) < 0) {
                            j4--;
                        }
                        if (this.timeZone.getOffset(j4 * 1000) == offset) {
                            epochSecond = j4;
                        } else {
                            j2 = j4;
                        }
                    }
                    if (this.timeZone.getOffset(epochSecond * 1000) == offset) {
                        epochSecond = j2;
                    }
                    ZoneOffset zoneOffsetLJ = LJ(offset);
                    offset = this.timeZone.getOffset(epochSecond * 1000);
                    ZoneOffset zoneOffsetLJ2 = LJ(offset);
                    if (LIZJ(epochSecond, zoneOffsetLJ2) == i) {
                        zoneOffsetTransitionArr2 = (ZoneOffsetTransition[]) Arrays.copyOf(zoneOffsetTransitionArr2, zoneOffsetTransitionArr2.length + 1);
                        zoneOffsetTransitionArr2[zoneOffsetTransitionArr2.length - 1] = new ZoneOffsetTransition(epochSecond, zoneOffsetLJ, zoneOffsetLJ2);
                    }
                }
            }
            if (1916 <= i && i < 2100) {
                ((ConcurrentHashMap) this.a).putIfAbsent(numValueOf, zoneOffsetTransitionArr2);
            }
            return zoneOffsetTransitionArr2;
        }
        ZoneOffsetTransitionRule[] zoneOffsetTransitionRuleArr = this.lastRules;
        ZoneOffsetTransition[] zoneOffsetTransitionArr3 = new ZoneOffsetTransition[zoneOffsetTransitionRuleArr.length];
        for (int i2 = 0; i2 < zoneOffsetTransitionRuleArr.length; i2++) {
            zoneOffsetTransitionArr3[i2] = zoneOffsetTransitionRuleArr[i2].createTransition(i);
        }
        if (i < 2100) {
            ((ConcurrentHashMap) this.a).putIfAbsent(numValueOf, zoneOffsetTransitionArr3);
        }
        return zoneOffsetTransitionArr3;
    }

    public final Object LIZLLL(LocalDateTime localDateTime) {
        Object objLIZ = null;
        int i = 0;
        if (this.timeZone != null) {
            ZoneOffsetTransition[] zoneOffsetTransitionArrLIZIZ = LIZIZ(localDateTime.getYear());
            if (zoneOffsetTransitionArrLIZIZ.length == 0) {
                return LJ(this.timeZone.getOffset(localDateTime.toEpochSecond(this.standardOffsets[0]) * 1000));
            }
            int length = zoneOffsetTransitionArrLIZIZ.length;
            while (i < length) {
                ZoneOffsetTransition zoneOffsetTransition = zoneOffsetTransitionArrLIZIZ[i];
                objLIZ = LIZ(localDateTime, zoneOffsetTransition);
                if (!(objLIZ instanceof ZoneOffsetTransition) && !objLIZ.equals(zoneOffsetTransition.getOffsetBefore())) {
                    i++;
                } else {
                    return objLIZ;
                }
            }
            return objLIZ;
        }
        if (this.savingsInstantTransitions.length == 0) {
            return this.standardOffsets[0];
        }
        if (this.lastRules.length > 0) {
            if (localDateTime.isAfter(this.savingsLocalTransitions[r1.length - 1])) {
                ZoneOffsetTransition[] zoneOffsetTransitionArrLIZIZ2 = LIZIZ(localDateTime.getYear());
                int length2 = zoneOffsetTransitionArrLIZIZ2.length;
                while (i < length2) {
                    ZoneOffsetTransition zoneOffsetTransition2 = zoneOffsetTransitionArrLIZIZ2[i];
                    objLIZ = LIZ(localDateTime, zoneOffsetTransition2);
                    if (!(objLIZ instanceof ZoneOffsetTransition) && !objLIZ.equals(zoneOffsetTransition2.getOffsetBefore())) {
                        i++;
                    } else {
                        return objLIZ;
                    }
                }
                return objLIZ;
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.savingsLocalTransitions, localDateTime);
        if (iBinarySearch == -1) {
            return this.wallOffsets[0];
        }
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 2;
        } else {
            Object[] objArr = this.savingsLocalTransitions;
            if (iBinarySearch < objArr.length - 1) {
                int i2 = iBinarySearch + 1;
                if (objArr[iBinarySearch].equals(objArr[i2])) {
                    iBinarySearch = i2;
                }
            }
        }
        if ((iBinarySearch & 1) == 0) {
            LocalDateTime[] localDateTimeArr = this.savingsLocalTransitions;
            LocalDateTime localDateTime2 = localDateTimeArr[iBinarySearch];
            LocalDateTime localDateTime3 = localDateTimeArr[iBinarySearch + 1];
            ZoneOffset[] zoneOffsetArr = this.wallOffsets;
            int i3 = iBinarySearch / 2;
            ZoneOffset zoneOffset = zoneOffsetArr[i3];
            ZoneOffset zoneOffset2 = zoneOffsetArr[i3 + 1];
            if (zoneOffset2.getTotalSeconds() > zoneOffset.getTotalSeconds()) {
                return new ZoneOffsetTransition(localDateTime2, zoneOffset, zoneOffset2);
            }
            return new ZoneOffsetTransition(localDateTime3, zoneOffset, zoneOffset2);
        }
        return this.wallOffsets[(iBinarySearch / 2) + 1];
    }

    public ZoneOffsetTransition nextTransition(Instant instant) {
        if (this.timeZone != null) {
            long epochSecond = instant.getEpochSecond();
            int iLIZJ = LIZJ(epochSecond, getOffset(instant));
            for (ZoneOffsetTransition zoneOffsetTransition : LIZIZ(iLIZJ)) {
                if (epochSecond < zoneOffsetTransition.toEpochSecond()) {
                    return zoneOffsetTransition;
                }
            }
            if (iLIZJ < 999999999) {
                for (ZoneOffsetTransition zoneOffsetTransition2 : LIZIZ(iLIZJ + 1)) {
                    if (epochSecond < zoneOffsetTransition2.toEpochSecond()) {
                        return zoneOffsetTransition2;
                    }
                }
            }
            int offset = this.timeZone.getOffset((1 + epochSecond) * 1000);
            long jMillis = (Clock.systemUTC().millis() / 1000) + 31968000;
            for (long j = 31104000 + epochSecond; j <= jMillis; j += 7776000) {
                int offset2 = this.timeZone.getOffset(j * 1000);
                if (offset != offset2) {
                    int iLIZJ2 = LIZJ(j, LJ(offset2));
                    for (ZoneOffsetTransition zoneOffsetTransition3 : LIZIZ(iLIZJ2 - 1)) {
                        if (epochSecond < zoneOffsetTransition3.toEpochSecond()) {
                            return zoneOffsetTransition3;
                        }
                    }
                    return LIZIZ(iLIZJ2)[0];
                }
            }
            return null;
        }
        if (this.savingsInstantTransitions.length == 0) {
            return null;
        }
        long epochSecond2 = instant.getEpochSecond();
        long[] jArr = this.savingsInstantTransitions;
        if (epochSecond2 >= jArr[jArr.length - 1]) {
            if (this.lastRules.length == 0) {
                return null;
            }
            int iLIZJ3 = LIZJ(epochSecond2, this.wallOffsets[r1.length - 1]);
            for (ZoneOffsetTransition zoneOffsetTransition4 : LIZIZ(iLIZJ3)) {
                if (epochSecond2 < zoneOffsetTransition4.toEpochSecond()) {
                    return zoneOffsetTransition4;
                }
            }
            if (iLIZJ3 >= 999999999) {
                return null;
            }
            return LIZIZ(iLIZJ3 + 1)[0];
        }
        int iBinarySearch = Arrays.binarySearch(jArr, epochSecond2);
        int i = iBinarySearch < 0 ? (-iBinarySearch) - 1 : iBinarySearch + 1;
        long j2 = this.savingsInstantTransitions[i];
        ZoneOffset[] zoneOffsetArr = this.wallOffsets;
        return new ZoneOffsetTransition(j2, zoneOffsetArr[i], zoneOffsetArr[i + 1]);
    }

    public ZoneOffsetTransition previousTransition(Instant instant) {
        if (this.timeZone != null) {
            long epochSecond = instant.getEpochSecond();
            if (instant.getNano() > 0 && epochSecond < Long.MAX_VALUE) {
                epochSecond++;
            }
            int iLIZJ = LIZJ(epochSecond, getOffset(instant));
            ZoneOffsetTransition[] zoneOffsetTransitionArrLIZIZ = LIZIZ(iLIZJ);
            for (int length = zoneOffsetTransitionArrLIZIZ.length - 1; length >= 0; length--) {
                if (epochSecond > zoneOffsetTransitionArrLIZIZ[length].toEpochSecond()) {
                    return zoneOffsetTransitionArrLIZIZ[length];
                }
            }
            if (iLIZJ > 1800) {
                ZoneOffsetTransition[] zoneOffsetTransitionArrLIZIZ2 = LIZIZ(iLIZJ - 1);
                for (int length2 = zoneOffsetTransitionArrLIZIZ2.length - 1; length2 >= 0; length2--) {
                    if (epochSecond > zoneOffsetTransitionArrLIZIZ2[length2].toEpochSecond()) {
                        return zoneOffsetTransitionArrLIZIZ2[length2];
                    }
                }
                int offset = this.timeZone.getOffset((epochSecond - 1) * 1000);
                long epochDay = LocalDate.of(1800, 1, 1).toEpochDay() * 86400;
                for (long jMin = Math.min(epochSecond - 31104000, (Clock.systemUTC().millis() / 1000) + 31968000); epochDay <= jMin; jMin -= 7776000) {
                    int offset2 = this.timeZone.getOffset(jMin * 1000);
                    if (offset != offset2) {
                        int iLIZJ2 = LIZJ(jMin, LJ(offset2));
                        ZoneOffsetTransition[] zoneOffsetTransitionArrLIZIZ3 = LIZIZ(iLIZJ2 + 1);
                        for (int length3 = zoneOffsetTransitionArrLIZIZ3.length - 1; length3 >= 0; length3--) {
                            if (epochSecond > zoneOffsetTransitionArrLIZIZ3[length3].toEpochSecond()) {
                                return zoneOffsetTransitionArrLIZIZ3[length3];
                            }
                        }
                        ZoneOffsetTransition[] zoneOffsetTransitionArrLIZIZ4 = LIZIZ(iLIZJ2);
                        return zoneOffsetTransitionArrLIZIZ4[zoneOffsetTransitionArrLIZIZ4.length - 1];
                    }
                }
            }
            return null;
        }
        if (this.savingsInstantTransitions.length == 0) {
            return null;
        }
        long epochSecond2 = instant.getEpochSecond();
        if (instant.getNano() > 0 && epochSecond2 < Long.MAX_VALUE) {
            epochSecond2++;
        }
        long[] jArr = this.savingsInstantTransitions;
        long j = jArr[jArr.length - 1];
        if (this.lastRules.length > 0 && epochSecond2 > j) {
            ZoneOffset[] zoneOffsetArr = this.wallOffsets;
            ZoneOffset zoneOffset = zoneOffsetArr[zoneOffsetArr.length - 1];
            int iLIZJ3 = LIZJ(epochSecond2, zoneOffset);
            ZoneOffsetTransition[] zoneOffsetTransitionArrLIZIZ5 = LIZIZ(iLIZJ3);
            for (int length4 = zoneOffsetTransitionArrLIZIZ5.length - 1; length4 >= 0; length4--) {
                if (epochSecond2 > zoneOffsetTransitionArrLIZIZ5[length4].toEpochSecond()) {
                    return zoneOffsetTransitionArrLIZIZ5[length4];
                }
            }
            int i = iLIZJ3 - 1;
            if (i > LIZJ(j, zoneOffset)) {
                ZoneOffsetTransition[] zoneOffsetTransitionArrLIZIZ6 = LIZIZ(i);
                return zoneOffsetTransitionArrLIZIZ6[zoneOffsetTransitionArrLIZIZ6.length - 1];
            }
        }
        int iBinarySearch = Arrays.binarySearch(this.savingsInstantTransitions, epochSecond2);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        if (iBinarySearch <= 0) {
            return null;
        }
        int i2 = iBinarySearch - 1;
        long j2 = this.savingsInstantTransitions[i2];
        ZoneOffset[] zoneOffsetArr2 = this.wallOffsets;
        return new ZoneOffsetTransition(j2, zoneOffsetArr2[i2], zoneOffsetArr2[iBinarySearch]);
    }

    public boolean isValidOffset(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return getValidOffsets(localDateTime).contains(zoneOffset);
    }

    public static Object LIZ(LocalDateTime localDateTime, ZoneOffsetTransition zoneOffsetTransition) {
        LocalDateTime dateTimeBefore = zoneOffsetTransition.getDateTimeBefore();
        if (zoneOffsetTransition.isGap()) {
            if (localDateTime.isBefore(dateTimeBefore)) {
                return zoneOffsetTransition.getOffsetBefore();
            }
            if (localDateTime.isBefore(zoneOffsetTransition.getDateTimeAfter())) {
                return zoneOffsetTransition;
            }
            return zoneOffsetTransition.getOffsetAfter();
        }
        if (!localDateTime.isBefore(dateTimeBefore)) {
            return zoneOffsetTransition.getOffsetAfter();
        }
        if (localDateTime.isBefore(zoneOffsetTransition.getDateTimeAfter())) {
            return zoneOffsetTransition.getOffsetBefore();
        }
        return zoneOffsetTransition;
    }

    public static int LIZJ(long j, ZoneOffset zoneOffset) {
        long totalSeconds = j + zoneOffset.getTotalSeconds();
        long j2 = 86400;
        long j3 = totalSeconds / j2;
        if (totalSeconds - (j2 * j3) != 0 && (((totalSeconds ^ j2) >> 63) | 1) < 0) {
            j3--;
        }
        return LocalDate.ofEpochDay(j3).getYear();
    }

    public static ZoneRules of(ZoneOffset zoneOffset, ZoneOffset zoneOffset2, List<ZoneOffsetTransition> list, List<ZoneOffsetTransition> list2, List<ZoneOffsetTransitionRule> list3) {
        Objects.requireNonNull(zoneOffset, "baseStandardOffset");
        Objects.requireNonNull(zoneOffset2, "baseWallOffset");
        Objects.requireNonNull(list, "standardOffsetTransitionList");
        Objects.requireNonNull(list2, "transitionList");
        Objects.requireNonNull(list3, "lastRules");
        return new ZoneRules(zoneOffset, zoneOffset2, list, list2, list3);
    }

    public ZoneRules(long[] jArr, ZoneOffset[] zoneOffsetArr, long[] jArr2, ZoneOffset[] zoneOffsetArr2, ZoneOffsetTransitionRule[] zoneOffsetTransitionRuleArr) {
        this.standardTransitions = jArr;
        this.standardOffsets = zoneOffsetArr;
        this.savingsInstantTransitions = jArr2;
        this.wallOffsets = zoneOffsetArr2;
        this.lastRules = zoneOffsetTransitionRuleArr;
        if (jArr2.length == 0) {
            this.savingsLocalTransitions = EMPTY_LDT_ARRAY;
        } else {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < jArr2.length) {
                int i2 = i + 1;
                ZoneOffsetTransition zoneOffsetTransition = new ZoneOffsetTransition(jArr2[i], zoneOffsetArr2[i], zoneOffsetArr2[i2]);
                if (zoneOffsetTransition.isGap()) {
                    arrayList.add(zoneOffsetTransition.getDateTimeBefore());
                    arrayList.add(zoneOffsetTransition.getDateTimeAfter());
                } else {
                    arrayList.add(zoneOffsetTransition.getDateTimeAfter());
                    arrayList.add(zoneOffsetTransition.getDateTimeBefore());
                }
                i = i2;
            }
            this.savingsLocalTransitions = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        }
        this.timeZone = null;
    }

    public ZoneRules(ZoneOffset zoneOffset, ZoneOffset zoneOffset2, List<ZoneOffsetTransition> list, List<ZoneOffsetTransition> list2, List<ZoneOffsetTransitionRule> list3) {
        this.standardTransitions = new long[list.size()];
        ZoneOffset[] zoneOffsetArr = new ZoneOffset[list.size() + 1];
        this.standardOffsets = zoneOffsetArr;
        zoneOffsetArr[0] = zoneOffset;
        int i = 0;
        while (i < list.size()) {
            this.standardTransitions[i] = list.get(i).toEpochSecond();
            int i2 = i + 1;
            this.standardOffsets[i2] = list.get(i).getOffsetAfter();
            i = i2;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(zoneOffset2);
        for (ZoneOffsetTransition zoneOffsetTransition : list2) {
            if (zoneOffsetTransition.isGap()) {
                arrayList.add(zoneOffsetTransition.getDateTimeBefore());
                arrayList.add(zoneOffsetTransition.getDateTimeAfter());
            } else {
                arrayList.add(zoneOffsetTransition.getDateTimeAfter());
                arrayList.add(zoneOffsetTransition.getDateTimeBefore());
            }
            arrayList2.add(zoneOffsetTransition.getOffsetAfter());
        }
        this.savingsLocalTransitions = (LocalDateTime[]) arrayList.toArray(new LocalDateTime[arrayList.size()]);
        this.wallOffsets = (ZoneOffset[]) arrayList2.toArray(new ZoneOffset[arrayList2.size()]);
        this.savingsInstantTransitions = new long[list2.size()];
        for (int i3 = 0; i3 < list2.size(); i3++) {
            this.savingsInstantTransitions[i3] = list2.get(i3).toEpochSecond();
        }
        if (list3.size() <= 16) {
            this.lastRules = (ZoneOffsetTransitionRule[]) list3.toArray(new ZoneOffsetTransitionRule[list3.size()]);
            this.timeZone = null;
            return;
        }
        throw new IllegalArgumentException("Too many transition rules");
    }
}
