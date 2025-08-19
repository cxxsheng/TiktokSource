package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPT, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPT {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final C0ZPX LJ;
    public final C0ZPU LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZPT)) {
            return false;
        }
        C0ZPT c0zpt = (C0ZPT) obj;
        return this.LIZ == c0zpt.LIZ && this.LIZIZ == c0zpt.LIZIZ && this.LIZJ == c0zpt.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0zpt.LIZLLL) && Intrinsics.areEqual(this.LJ, c0zpt.LJ) && Intrinsics.areEqual(this.LJFF, c0zpt.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        C0ZPU c0zpu = this.LJFF;
        return iHashCode + (c0zpu == null ? 0 : c0zpu.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferParam(parentW=");
        sb.append(this.LIZ);
        sb.append(", parentH=");
        sb.append(this.LIZIZ);
        sb.append(", isFullScreen=");
        sb.append(this.LIZJ);
        sb.append(", sei=");
        sb.append(this.LIZLLL);
        sb.append(", statusBarOption=");
        sb.append(this.LJ);
        sb.append(", components=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Float LIZ() throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = r8.LIZLLL
            org.json.JSONArray r0 = X.C0ZPR.LIZIZ(r0)
            r3 = 0
            if (r0 != 0) goto La
            return r3
        La:
            double r6 = X.C0ZPR.LJFF(r0)
            double r4 = X.C0ZPR.LIZJ(r0)
            r1 = 0
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 <= 0) goto Ldd
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto Ldd
            java.lang.String r0 = r8.LIZLLL
            X.0ZLo r2 = X.C0ZPR.LIZ(r0)
            if (r2 == 0) goto L58
            int r0 = r2.LIZJ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r2.LIZLLL
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r1, r0)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            if (r1 == 0) goto L58
            if (r2 == 0) goto L58
            double r0 = (double) r1
            double r0 = r0 * r6
            float r3 = (float) r0
            double r1 = (double) r2
            double r1 = r1 * r4
            float r0 = (float) r1
            float r3 = r3 / r0
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            return r0
        L58:
            java.lang.String r1 = r8.LIZLLL
            java.lang.String r0 = "sei"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            org.json.JSONObject r2 = X.C0ZPR.LJI(r1)
            if (r2 == 0) goto Lad
            java.lang.String r1 = "app_data"
            boolean r0 = r2.has(r1)
            if (r0 == 0) goto Lad
            java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r2, r1)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = "\\\\"
            r1.<init>(r0)
            java.lang.String r0 = ""
            java.lang.String r0 = r1.replace(r2, r0)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            org.json.JSONObject r2 = new org.json.JSONObject
            java.lang.String r0 = "canvas"
            java.lang.String r0 = r1.optString(r0)
            r2.<init>(r0)
            java.lang.String r0 = "width"
            int r0 = r2.optInt(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "height"
            int r0 = r2.optInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r1, r0)
            if (r2 != 0) goto Lba
        Lad:
            r0 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r1, r0)
        Lba:
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            if (r1 == 0) goto Ldd
            if (r2 == 0) goto Ldd
            double r0 = (double) r1
            double r0 = r0 * r6
            float r3 = (float) r0
            double r1 = (double) r2
            double r1 = r1 * r4
            float r0 = (float) r1
            float r3 = r3 / r0
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
        Ldd:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZPT.LIZ():java.lang.Float");
    }

    public C0ZPT(int i, int i2, String sei, C0ZPX statusBarOption, C0ZPU c0zpu) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(statusBarOption, "statusBarOption");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = true;
        this.LIZLLL = sei;
        this.LJ = statusBarOption;
        this.LJFF = c0zpu;
    }
}
