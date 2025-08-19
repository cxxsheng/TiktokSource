package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Hka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C454090Hka {
    public Long LIZ;
    public long LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.valueOf(this.LIZ));
        sb.append("|");
        sb.append(String.valueOf(this.LIZIZ));
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C454090Hka) && obj != null) {
            return this.LIZ.equals(((C454090Hka) obj).LIZ);
        }
        return super.equals(obj);
    }

    public final void LIZ(String str) {
        String[] strArrSplit;
        if (str != null && (strArrSplit = str.split("\\|")) != null && strArrSplit.length == 2) {
            this.LIZ = Long.valueOf(strArrSplit[0]);
            this.LIZIZ = Long.valueOf(strArrSplit[1]).longValue();
        }
    }
}
