package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963050b3k implements InterfaceC1370120leJ {
    public static final Map<Integer, String> LJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Integer.valueOf(R.string.__res_0x7f1107d1), C963970b5E.LIZ(R.string.__res_0x7f1107d1)), TuplesKt.to(Integer.valueOf(R.string.__res_0x7f1107c1), C963970b5E.LIZ(R.string.__res_0x7f1107c2)), TuplesKt.to(Integer.valueOf(R.string.__res_0x7f1107c7), C963970b5E.LIZ(R.string.__res_0x7f1107c8)), TuplesKt.to(Integer.valueOf(R.string.__res_0x7f1107c3), C963970b5E.LIZ(R.string.__res_0x7f1107c4)), TuplesKt.to(Integer.valueOf(R.string.__res_0x7f1107bf), C963970b5E.LIZ(R.string.__res_0x7f1107c0)), TuplesKt.to(Integer.valueOf(R.string.__res_0x7f1107c5), C963970b5E.LIZ(R.string.__res_0x7f1107c6)));
    public float LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963050b3k) {
            return CheckNpe.checkEqual(((C963050b3k) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageAdjustRatioConfig$Ratio:%s,%s,%s", LJ());
    }

    @Override // X.InterfaceC1370120leJ
    public final int LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1370120leJ
    public final String getDesc() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1370120leJ
    public final float getRatio() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1370120leJ
    public final String LIZJ() {
        String str = LJ.get(Integer.valueOf(this.LIZLLL));
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1370120leJ
    public final void LIZLLL(float f) {
        this.LIZ = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0065 A[PHI: r1
      0x0065: PHI (r1v2 float) = (r1v1 float), (r1v3 float) binds: [B:16:0x005c, B:18:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1370120leJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C963050b3k LIZIZ(float r4) {
        /*
            r3 = this;
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.property.ImageAdjustSizeConfig.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.0awZ r0 = (X.C958600awZ) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r1.getValue()
            X.0awZ r0 = (X.C958600awZ) r0
            float r0 = r0.LIZJ()
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L35
            java.lang.Object r0 = r1.getValue()
            X.0awZ r0 = (X.C958600awZ) r0
            float r4 = r0.LIZJ()
        L26:
            java.lang.String r2 = r3.LIZIZ
            int r1 = r3.LIZJ
            java.lang.String r0 = "desc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.0b3k r0 = new X.0b3k
            r0.<init>(r4, r2, r1)
            return r0
        L35:
            java.lang.Object r0 = r1.getValue()
            X.0awZ r0 = (X.C958600awZ) r0
            float r0 = r0.LIZIZ()
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L26
            java.lang.Object r0 = r1.getValue()
            X.0awZ r0 = (X.C958600awZ) r0
            float r4 = r0.LIZIZ()
            goto L26
        L4e:
            r0 = 1059361353(0x3f249249, float:0.64285713)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L58
            r4 = 1058013184(0x3f100000, float:0.5625)
            goto L26
        L58:
            r1 = 1061158912(0x3f400000, float:0.75)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L65
            r1 = 1071877689(0x3fe38e39, float:1.7777778)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L26
        L65:
            r4 = r1
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C963050b3k.LIZIZ(float):X.0b3k");
    }

    public C963050b3k(float f, String desc, int i) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LIZ = f;
        this.LIZIZ = desc;
        this.LIZJ = i;
        this.LIZLLL = -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C963050b3k(float f, int i, int i2) throws Resources.NotFoundException {
        String string = C765500Tth.LIZIZ().getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this(f, string, i2);
        this.LIZLLL = i;
    }
}
