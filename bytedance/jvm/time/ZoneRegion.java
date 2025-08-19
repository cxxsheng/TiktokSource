package bytedance.jvm.time;

import X.AbstractC21736419vL;
import bytedance.jvm.time.zone.ZoneRules;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* loaded from: classes49.dex */
public final class ZoneRegion extends ZoneId {
    public static final long serialVersionUID = 8386373296231747096L;
    public final transient ZoneRules a;
    public final String id;

    @Override // bytedance.jvm.time.ZoneId
    public String getId() {
        return this.id;
    }

    private Object writeReplace() {
        return new Ser((byte) 7, this);
    }

    @Override // bytedance.jvm.time.ZoneId
    public ZoneRules getRules() {
        ZoneRules zoneRules = this.a;
        if (zoneRules == null) {
            return AbstractC21736419vL.LIZ(this.id, false);
        }
        return zoneRules;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // bytedance.jvm.time.ZoneId
    public void write(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(7);
        writeExternal(dataOutput);
    }

    public void writeExternal(DataOutput dataOutput) {
        dataOutput.writeUTF(this.id);
    }

    public static ZoneId readExternal(DataInput dataInput) {
        return ZoneId.of(dataInput.readUTF(), false);
    }

    public ZoneRegion(String str, ZoneRules zoneRules) {
        this.id = str;
        this.a = zoneRules;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0065, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0066, code lost:
    
        if (r6 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0068, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x006f, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static bytedance.jvm.time.ZoneRegion ofId(java.lang.String r5, boolean r6) {
        /*
            java.lang.String r0 = "zoneId"
            java.util.Objects.requireNonNull(r5, r0)
            int r4 = r5.length()
            r0 = 2
            java.lang.String r2 = "Invalid ID for region-based ZoneId, invalid format: "
            if (r4 < r0) goto L84
            r3 = 0
        L10:
            char r1 = r5.charAt(r3)
            r0 = 97
            if (r1 < r0) goto L22
            r0 = 122(0x7a, float:1.71E-43)
            if (r1 > r0) goto L3d
        L1c:
            int r3 = r3 + 1
            if (r3 < r4) goto L10
            r0 = 1
            goto L60
        L22:
            r0 = 65
            if (r1 < r0) goto L2b
            r0 = 90
            if (r1 > r0) goto L3d
            goto L1c
        L2b:
            r0 = 47
            if (r1 != r0) goto L32
            if (r3 == 0) goto L70
            goto L1c
        L32:
            r0 = 48
            if (r1 < r0) goto L44
            r0 = 57
            if (r1 > r0) goto L3d
            if (r3 == 0) goto L70
            goto L1c
        L3d:
            r0 = 126(0x7e, float:1.77E-43)
            if (r1 != r0) goto L44
            if (r3 == 0) goto L70
            goto L1c
        L44:
            r0 = 46
            if (r1 != r0) goto L4b
            if (r3 == 0) goto L70
            goto L1c
        L4b:
            r0 = 95
            if (r1 != r0) goto L52
            if (r3 == 0) goto L70
            goto L1c
        L52:
            r0 = 43
            if (r1 != r0) goto L59
            if (r3 == 0) goto L70
            goto L1c
        L59:
            r0 = 45
            if (r1 != r0) goto L70
            if (r3 == 0) goto L70
            goto L1c
        L60:
            bytedance.jvm.time.zone.ZoneRules r1 = X.AbstractC21736419vL.LIZ(r5, r0)     // Catch: bytedance.jvm.time.zone.ZoneRulesException -> L65
            goto L69
        L65:
            r0 = move-exception
            if (r6 != 0) goto L6f
            r1 = 0
        L69:
            bytedance.jvm.time.ZoneRegion r0 = new bytedance.jvm.time.ZoneRegion
            r0.<init>(r5, r1)
            return r0
        L6f:
            throw r0
        L70:
            bytedance.jvm.time.DateTimeException r1 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        L84:
            bytedance.jvm.time.DateTimeException r1 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: bytedance.jvm.time.ZoneRegion.ofId(java.lang.String, boolean):bytedance.jvm.time.ZoneRegion");
    }
}
