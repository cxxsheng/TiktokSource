package X;

import bytedance.jvm.time.DateTimeException;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HrP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375041HrP {
    public final InterfaceC2375081HrT LIZ;
    public final C2374961HrH LIZIZ;
    public int LIZJ;

    public final String toString() {
        return this.LIZ.toString();
    }

    public final Long LIZ(InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (this.LIZJ > 0 && !this.LIZ.isSupported(interfaceC2375211Hrg)) {
            return null;
        }
        return Long.valueOf(this.LIZ.getLong(interfaceC2375211Hrg));
    }

    public final <R> R LIZIZ(InterfaceC2374941HrF<R> interfaceC2374941HrF) {
        R r = (R) this.LIZ.query(interfaceC2374941HrF);
        if (r == null && this.LIZJ == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unable to extract ");
            sb.append(interfaceC2374941HrF);
            sb.append(" from temporal ");
            sb.append(this.LIZ);
            throw new DateTimeException(StringBuilderCache.release(sb));
        }
        return r;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2375041HrP(final X.InterfaceC2375081HrT r10, X.C2374961HrH r11) {
        /*
            r9 = this;
            r9.<init>()
            X.1Hrn r6 = r11.LJFF
            bytedance.jvm.time.ZoneId r3 = r11.LJI
            if (r6 != 0) goto L10
            if (r3 != 0) goto L10
        Lb:
            r9.LIZ = r10
            r9.LIZIZ = r11
            return
        L10:
            X.1HrQ r0 = X.C2375101HrV.LIZIZ
            java.lang.Object r2 = r10.query(r0)
            X.1Hrn r2 = (X.InterfaceC2375281Hrn) r2
            X.1HrZ r0 = X.C2375101HrV.LIZ
            java.lang.Object r8 = r10.query(r0)
            bytedance.jvm.time.ZoneId r8 = (bytedance.jvm.time.ZoneId) r8
            boolean r0 = java.util.Objects.equals(r6, r2)
            r7 = 0
            if (r0 == 0) goto L28
            r6 = r7
        L28:
            boolean r0 = java.util.Objects.equals(r3, r8)
            if (r0 == 0) goto L2f
            r3 = r7
        L2f:
            if (r6 != 0) goto L51
            if (r3 == 0) goto Lb
            r5 = r2
        L34:
            if (r3 == 0) goto L96
            bytedance.jvm.time.temporal.ChronoField r0 = bytedance.jvm.time.temporal.ChronoField.INSTANT_SECONDS
            boolean r0 = r10.isSupported(r0)
            if (r0 == 0) goto L53
            bytedance.jvm.time.chrono.IsoChronology r1 = bytedance.jvm.time.chrono.IsoChronology.INSTANCE
            if (r5 != 0) goto L48
            java.lang.String r0 = "defaultObj"
            java.util.Objects.requireNonNull(r1, r0)
            r5 = r1
        L48:
            bytedance.jvm.time.Instant r0 = bytedance.jvm.time.Instant.from(r10)
            X.1Hri r10 = r5.zonedDateTime(r0, r3)
            goto Lb
        L51:
            r5 = r6
            goto L34
        L53:
            bytedance.jvm.time.ZoneId r0 = r3.normalized()
            boolean r0 = r0 instanceof bytedance.jvm.time.ZoneOffset
            if (r0 == 0) goto L95
            bytedance.jvm.time.temporal.ChronoField r1 = bytedance.jvm.time.temporal.ChronoField.OFFSET_SECONDS
            boolean r0 = r10.isSupported(r1)
            if (r0 == 0) goto L95
            int r4 = r10.get(r1)
            bytedance.jvm.time.zone.ZoneRules r1 = r3.getRules()
            bytedance.jvm.time.Instant r0 = bytedance.jvm.time.Instant.EPOCH
            bytedance.jvm.time.ZoneOffset r0 = r1.getOffset(r0)
            int r0 = r0.getTotalSeconds()
            if (r4 == r0) goto L95
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Unable to apply override zone '"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = "' because the temporal object being formatted has a different offset but does not represent an instant: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L95:
            r8 = r3
        L96:
            if (r6 == 0) goto La4
            bytedance.jvm.time.temporal.ChronoField r0 = bytedance.jvm.time.temporal.ChronoField.EPOCH_DAY
            boolean r0 = r10.isSupported(r0)
            if (r0 == 0) goto Lac
            X.1Hrh r7 = r5.date(r10)
        La4:
            X.1HrS r0 = new X.1HrS
            r0.<init>()
            r10 = r0
            goto Lb
        Lac:
            bytedance.jvm.time.chrono.IsoChronology r0 = bytedance.jvm.time.chrono.IsoChronology.INSTANCE
            if (r6 != r0) goto Lb2
            if (r2 == 0) goto La4
        Lb2:
            bytedance.jvm.time.temporal.ChronoField[] r4 = bytedance.jvm.time.temporal.ChronoField.values()
            int r3 = r4.length
            r2 = 0
        Lb8:
            if (r2 >= r3) goto La4
            r1 = r4[r2]
            boolean r0 = r1.isDateBased()
            if (r0 == 0) goto Le6
            boolean r0 = r10.isSupported(r1)
            if (r0 == 0) goto Le6
            bytedance.jvm.time.DateTimeException r2 = new bytedance.jvm.time.DateTimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Unable to apply override chronology '"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = "' because the temporal object being formatted contains date fields but does not represent a whole date: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        Le6:
            int r2 = r2 + 1
            goto Lb8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375041HrP.<init>(X.1HrT, X.1HrH):void");
    }
}
