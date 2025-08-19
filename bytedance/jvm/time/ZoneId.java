package bytedance.jvm.time;

import X.AbstractC21736419vL;
import X.C2374971HrI;
import X.C2375101HrV;
import X.InterfaceC2375081HrT;
import bytedance.jvm.time.format.DateTimeFormatterBuilder;
import bytedance.jvm.time.format.TextStyle;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import bytedance.jvm.time.temporal.ValueRange;
import bytedance.jvm.time.zone.ZoneRules;
import bytedance.jvm.time.zone.ZoneRulesException;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes49.dex */
public abstract class ZoneId implements Serializable {
    public static final Map<String, String> SHORT_IDS;
    public static final long serialVersionUID = 8352817235686L;

    public abstract String getId();

    public abstract ZoneRules getRules();

    public abstract void write(DataOutput dataOutput);

    public static Set<String> getAvailableZoneIds() {
        return new HashSet(AbstractC21736419vL.LIZJ);
    }

    private Object writeReplace() {
        return new Ser((byte) 7, this);
    }

    public String toString() {
        return getId();
    }

    public static ZoneId systemDefault() {
        return of(TimeZone.getDefault().getID(), SHORT_IDS);
    }

    public int hashCode() {
        return getId().hashCode();
    }

    public ZoneId() {
        if (getClass() != ZoneOffset.class && getClass() != ZoneRegion.class) {
            throw new AssertionError("Invalid subclass");
        }
    }

    public ZoneId normalized() {
        try {
            ZoneRules rules = getRules();
            if (rules.isFixedOffset()) {
                return rules.getOffset(Instant.EPOCH);
            }
        } catch (ZoneRulesException unused) {
        }
        return this;
    }

    static {
        int i = 0;
        Map.Entry[] entryArr = {new AbstractMap.SimpleImmutableEntry("ACT", "Australia/Darwin"), new AbstractMap.SimpleImmutableEntry("AET", "Australia/Sydney"), new AbstractMap.SimpleImmutableEntry("AGT", "America/Argentina/Buenos_Aires"), new AbstractMap.SimpleImmutableEntry("ART", "Africa/Cairo"), new AbstractMap.SimpleImmutableEntry("AST", "America/Anchorage"), new AbstractMap.SimpleImmutableEntry("BET", "America/Sao_Paulo"), new AbstractMap.SimpleImmutableEntry("BST", "Asia/Dhaka"), new AbstractMap.SimpleImmutableEntry("CAT", "Africa/Harare"), new AbstractMap.SimpleImmutableEntry("CNT", "America/St_Johns"), new AbstractMap.SimpleImmutableEntry("CST", "America/Chicago"), new AbstractMap.SimpleImmutableEntry("CTT", "Asia/Shanghai"), new AbstractMap.SimpleImmutableEntry("EAT", "Africa/Addis_Ababa"), new AbstractMap.SimpleImmutableEntry("ECT", "Europe/Paris"), new AbstractMap.SimpleImmutableEntry("IET", "America/Indiana/Indianapolis"), new AbstractMap.SimpleImmutableEntry("IST", "Asia/Kolkata"), new AbstractMap.SimpleImmutableEntry("JST", "Asia/Tokyo"), new AbstractMap.SimpleImmutableEntry("MIT", "Pacific/Apia"), new AbstractMap.SimpleImmutableEntry("NET", "Asia/Yerevan"), new AbstractMap.SimpleImmutableEntry("NST", "Pacific/Auckland"), new AbstractMap.SimpleImmutableEntry("PLT", "Asia/Karachi"), new AbstractMap.SimpleImmutableEntry("PNT", "America/Phoenix"), new AbstractMap.SimpleImmutableEntry("PRT", "America/Puerto_Rico"), new AbstractMap.SimpleImmutableEntry("PST", "America/Los_Angeles"), new AbstractMap.SimpleImmutableEntry("SST", "Pacific/Guadalcanal"), new AbstractMap.SimpleImmutableEntry("VST", "Asia/Ho_Chi_Minh"), new AbstractMap.SimpleImmutableEntry("EST", "-05:00"), new AbstractMap.SimpleImmutableEntry("MST", "-07:00"), new AbstractMap.SimpleImmutableEntry("HST", "-10:00")};
        HashMap map = new HashMap(28);
        do {
            Map.Entry entry = entryArr[i];
            Object key = entry.getKey();
            Objects.requireNonNull(key);
            Object value = entry.getValue();
            Objects.requireNonNull(value);
            if (map.put(key, value) == null) {
                i++;
            } else {
                throw new IllegalArgumentException("duplicate key: " + key);
            }
        } while (i < 28);
        SHORT_IDS = Collections.unmodifiableMap(map);
    }

    public static ZoneId of(String str) {
        return of(str, true);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneId) {
            return getId().equals(((ZoneId) obj).getId());
        }
        return false;
    }

    public static ZoneId from(InterfaceC2375081HrT interfaceC2375081HrT) {
        ZoneId zoneId = (ZoneId) interfaceC2375081HrT.query(C2375101HrV.LJ);
        if (zoneId != null) {
            return zoneId;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unable to obtain ZoneId from TemporalAccessor: ");
        sb.append(interfaceC2375081HrT);
        sb.append(" of type ");
        sb.append(interfaceC2375081HrT.getClass().getName());
        throw new DateTimeException(StringBuilderCache.release(sb));
    }

    public static ZoneId of(String str, Map<String, String> map) {
        Objects.requireNonNull(str, "zoneId");
        Objects.requireNonNull(map, "aliasMap");
        String str2 = map.get(str);
        if (str2 != null) {
            str = str2;
        }
        return of(str);
    }

    public String getDisplayName(final TextStyle textStyle, Locale locale) {
        DateTimeFormatterBuilder dateTimeFormatterBuilder = new DateTimeFormatterBuilder();
        dateTimeFormatterBuilder.LIZIZ(new C2374971HrI(textStyle) { // from class: X.1HrM
            public static final Map<String, SoftReference<Map<Locale, String[]>>> i = new ConcurrentHashMap();
            public final TextStyle e;
            public final boolean f;
            public final Map<Locale, Map.Entry<Integer, SoftReference<C2374981HrJ>>> g;
            public final Map<Locale, Map.Entry<Integer, SoftReference<C2374981HrJ>>> h;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                C2375091HrU c2375091HrU = C2375101HrV.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ZoneText(");
                sb.append(textStyle);
                sb.append(")");
                super(c2375091HrU, StringBuilderCache.release(sb));
                this.g = new HashMap();
                this.h = new HashMap();
                Objects.requireNonNull(textStyle, "textStyle");
                this.e = textStyle;
                this.f = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x0086 A[PHI: r1
              0x0086: PHI (r1v5 java.lang.Object) = (r1v4 java.lang.Object), (r1v11 java.lang.Object) binds: [B:24:0x006e, B:28:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C2374971HrI
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C2374981HrJ LIZ(X.C2374881Hr9 r16) {
                /*
                    Method dump skipped, instructions count: 243
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2375011HrM.LIZ(X.1Hr9):X.1HrJ");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00fd  */
            /* JADX WARN: Type inference failed for: r7v0 */
            /* JADX WARN: Type inference failed for: r7v1 */
            /* JADX WARN: Type inference failed for: r7v5 */
            /* JADX WARN: Type inference failed for: r7v6 */
            @Override // X.C2374971HrI, X.InterfaceC2374831Hr4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean format(X.C2375041HrP r14, java.lang.StringBuilder r15) {
                /*
                    Method dump skipped, instructions count: 256
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2375011HrM.format(X.1HrP, java.lang.StringBuilder):boolean");
            }
        });
        return dateTimeFormatterBuilder.LJIILJJIL(locale).LIZ(new InterfaceC2375081HrT() { // from class: X.1Hrd
            @Override // X.InterfaceC2375081HrT
            public final /* synthetic */ int get(InterfaceC2375211Hrg interfaceC2375211Hrg) {
                return C2375201Hrf.LIZ(this, interfaceC2375211Hrg);
            }

            @Override // X.InterfaceC2375081HrT
            public final boolean isSupported(InterfaceC2375211Hrg interfaceC2375211Hrg) {
                return false;
            }

            @Override // X.InterfaceC2375081HrT
            public final /* synthetic */ ValueRange range(InterfaceC2375211Hrg interfaceC2375211Hrg) {
                return C2375201Hrf.LIZJ(this, interfaceC2375211Hrg);
            }

            @Override // X.InterfaceC2375081HrT
            public final <R> R query(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
                if (interfaceC2374941HrF == C2375101HrV.LIZ) {
                    return (R) this.a;
                }
                return (R) C2375201Hrf.LIZIZ(this, interfaceC2374941HrF);
            }

            @Override // X.InterfaceC2375081HrT
            public final long getLong(InterfaceC2375211Hrg interfaceC2375211Hrg) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unsupported field: ");
                sb.append(interfaceC2375211Hrg);
                throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
            }
        });
    }

    public static ZoneId of(String str, boolean z) {
        Objects.requireNonNull(str, "zoneId");
        if (str.length() > 1 && !str.startsWith("+") && !str.startsWith(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
            if (!str.startsWith("UTC") && !str.startsWith("GMT")) {
                if (str.startsWith("UT")) {
                    return LIZIZ(2, str, z);
                }
                return ZoneRegion.ofId(str, z);
            }
            return LIZIZ(3, str, z);
        }
        return ZoneOffset.of(str);
    }

    public static ZoneId ofOffset(String str, ZoneOffset zoneOffset) {
        Objects.requireNonNull(str, "prefix");
        Objects.requireNonNull(zoneOffset, "offset");
        if (str.isEmpty()) {
            return zoneOffset;
        }
        if (!str.equals("GMT") && !str.equals("UTC") && !str.equals("UT")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prefix should be GMT, UTC or UT, is: ");
            sb.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        if (zoneOffset.getTotalSeconds() != 0) {
            str = str.concat(zoneOffset.getId());
        }
        return new ZoneRegion(str, zoneOffset.getRules());
    }

    public static ZoneId LIZIZ(int i, String str, boolean z) {
        String strSubstring = str.substring(0, i);
        if (str.length() == i) {
            return ofOffset(strSubstring, ZoneOffset.UTC);
        }
        if (str.charAt(i) != '+' && str.charAt(i) != '-') {
            return ZoneRegion.ofId(str, z);
        }
        try {
            ZoneOffset zoneOffsetOf = ZoneOffset.of(str.substring(i));
            if (zoneOffsetOf == ZoneOffset.UTC) {
                return ofOffset(strSubstring, zoneOffsetOf);
            }
            return ofOffset(strSubstring, zoneOffsetOf);
        } catch (DateTimeException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid ID for offset-based ZoneId: ");
            sb.append(str);
            throw new DateTimeException(StringBuilderCache.release(sb), e);
        }
    }
}
