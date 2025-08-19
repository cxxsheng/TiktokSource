package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingFont;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingSpeed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07SV, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07SV {
    public final C1908007Sp LIZ;
    public final float LIZIZ;
    public final ReplayBarrageSettingFont LIZJ;
    public final float LIZLLL;
    public final ReplayBarrageSettingSpeed LJ;
    public int[] LJFF;
    public boolean LJI;

    public static int LIZ(float f) {
        return (int) ((f * C1621630sBy.LJIJJ()) - 0.5f);
    }

    public final void LIZIZ(int i, boolean z, boolean z2) {
        int[] iArr;
        if (z2) {
            this.LJFF = new int[]{1, 3};
            return;
        }
        if (z) {
            this.LJFF = new int[]{0, 2};
            return;
        }
        if (i / this.LIZ.LIZ < 4) {
            iArr = new int[]{0, 2};
        } else {
            iArr = new int[]{1, 3};
        }
        this.LJFF = iArr;
    }

    public C07SV(float f, ReplayBarrageSettingFont barrageFont, float f2, ReplayBarrageSettingSpeed barrageSpeed) {
        C1908007Sp c1908007Sp;
        Intrinsics.checkNotNullParameter(barrageFont, "barrageFont");
        Intrinsics.checkNotNullParameter(barrageSpeed, "barrageSpeed");
        this.LJFF = new int[0];
        switch (C076W.LIZ[barrageFont.ordinal()]) {
            case 1:
                int iLIZ = LIZ(42.0f);
                LIZ(34.0f);
                LIZ(34.0f);
                LIZ(28.0f);
                LIZ(20.0f);
                LIZ(24.0f);
                LIZ(16.0f);
                LIZ(14.0f);
                int iLIZ2 = LIZ(28.0f);
                int iLIZ3 = LIZ(28.0f);
                int iLIZ4 = LIZ(34.0f);
                int iLIZ5 = LIZ(28.0f);
                LIZ(12.0f);
                int iLIZ6 = LIZ(28.0f);
                int iLIZ7 = LIZ(34.0f);
                LIZ(60.0f);
                LIZ(24.0f);
                c1908007Sp = new C1908007Sp(iLIZ, iLIZ2, iLIZ3, iLIZ4, iLIZ5, iLIZ6, iLIZ7);
                break;
            case 2:
                int iLIZ8 = LIZ(38.0f);
                LIZ(32.0f);
                LIZ(30.0f);
                LIZ(24.0f);
                LIZ(20.0f);
                LIZ(24.0f);
                LIZ(14.0f);
                LIZ(12.0f);
                int iLIZ9 = LIZ(24.0f);
                int iLIZ10 = LIZ(24.0f);
                LIZ(10.0f);
                int iLIZ11 = LIZ(30.0f);
                int iLIZ12 = LIZ(24.0f);
                int iLIZ13 = LIZ(24.0f);
                int iLIZ14 = LIZ(32.0f);
                LIZ(50.0f);
                LIZ(20.0f);
                c1908007Sp = new C1908007Sp(iLIZ8, iLIZ9, iLIZ10, iLIZ11, iLIZ12, iLIZ13, iLIZ14);
                break;
            case 3:
                int iLIZ15 = LIZ(32.0f);
                LIZ(28.0f);
                LIZ(24.0f);
                LIZ(18.0f);
                LIZ(16.0f);
                LIZ(18.0f);
                LIZ(12.0f);
                LIZ(10.0f);
                int iLIZ16 = LIZ(18.0f);
                int iLIZ17 = LIZ(18.0f);
                int iLIZ18 = LIZ(24.0f);
                int iLIZ19 = LIZ(20.0f);
                LIZ(10.0f);
                int iLIZ20 = LIZ(18.0f);
                int iLIZ21 = LIZ(24.0f);
                LIZ(44.0f);
                LIZ(18.0f);
                c1908007Sp = new C1908007Sp(iLIZ15, iLIZ16, iLIZ17, iLIZ18, iLIZ19, iLIZ20, iLIZ21);
                break;
            case 4:
                int iLIZ22 = LIZ(24.0f);
                LIZ(24.0f);
                LIZ(18.0f);
                LIZ(15.0f);
                LIZ(12.0f);
                LIZ(14.0f);
                LIZ(10.0f);
                LIZ(8.0f);
                int iLIZ23 = LIZ(15.0f);
                int iLIZ24 = LIZ(15.0f);
                int iLIZ25 = LIZ(18.0f);
                int iLIZ26 = LIZ(17.0f);
                LIZ(8.0f);
                int iLIZ27 = LIZ(15.0f);
                int iLIZ28 = LIZ(21.0f);
                LIZ(39.0f);
                LIZ(16.0f);
                c1908007Sp = new C1908007Sp(iLIZ22, iLIZ23, iLIZ24, iLIZ25, iLIZ26, iLIZ27, iLIZ28);
                break;
            case 5:
                int iLIZ29 = LIZ(22.0f);
                LIZ(22.0f);
                LIZ(20.0f);
                LIZ(16.0f);
                LIZ(12.0f);
                LIZ(16.0f);
                LIZ(12.0f);
                LIZ(10.0f);
                int iLIZ30 = LIZ(16.0f);
                int iLIZ31 = LIZ(16.0f);
                int iLIZ32 = LIZ(20.0f);
                int iLIZ33 = LIZ(20.0f);
                LIZ(10.0f);
                int iLIZ34 = LIZ(16.0f);
                int iLIZ35 = LIZ(22.0f);
                LIZ(44.0f);
                LIZ(18.0f);
                c1908007Sp = new C1908007Sp(iLIZ29, iLIZ30, iLIZ31, iLIZ32, iLIZ33, iLIZ34, iLIZ35);
                break;
            case 6:
                int iLIZ36 = LIZ(24.0f);
                LIZ(24.0f);
                LIZ(15.0f);
                LIZ(12.0f);
                LIZ(12.0f);
                LIZ(18.0f);
                LIZ(10.0f);
                LIZ(8.0f);
                int iLIZ37 = LIZ(11.0f);
                int iLIZ38 = LIZ(11.0f);
                int iLIZ39 = LIZ(15.0f);
                int iLIZ40 = LIZ(17.0f);
                LIZ(8.0f);
                int iLIZ41 = LIZ(15.0f);
                int iLIZ42 = LIZ(21.0f);
                LIZ(39.0f);
                LIZ(16.0f);
                c1908007Sp = new C1908007Sp(iLIZ36, iLIZ37, iLIZ38, iLIZ39, iLIZ40, iLIZ41, iLIZ42);
                break;
            case 7:
                int iLIZ43 = LIZ(32.0f);
                LIZ(26.0f);
                LIZ(21.0f);
                LIZ(15.0f);
                LIZ(12.0f);
                LIZ(18.0f);
                LIZ(12.0f);
                LIZ(10.0f);
                int iLIZ44 = LIZ(15.0f);
                int iLIZ45 = LIZ(15.0f);
                int iLIZ46 = LIZ(21.0f);
                LIZ(10.0f);
                int iLIZ47 = LIZ(18.0f);
                int iLIZ48 = LIZ(18.0f);
                int iLIZ49 = LIZ(24.0f);
                LIZ(44.0f);
                LIZ(18.0f);
                c1908007Sp = new C1908007Sp(iLIZ43, iLIZ44, iLIZ45, iLIZ46, iLIZ47, iLIZ48, iLIZ49);
                break;
            case 8:
                int iLIZ50 = LIZ(36.0f);
                LIZ(30.0f);
                LIZ(28.0f);
                LIZ(18.0f);
                LIZ(16.0f);
                LIZ(22.0f);
                LIZ(14.0f);
                LIZ(12.0f);
                int iLIZ51 = LIZ(20.0f);
                int iLIZ52 = LIZ(20.0f);
                int iLIZ53 = LIZ(28.0f);
                LIZ(10.0f);
                int iLIZ54 = LIZ(28.0f);
                int iLIZ55 = LIZ(24.0f);
                int iLIZ56 = LIZ(32.0f);
                LIZ(50.0f);
                LIZ(20.0f);
                c1908007Sp = new C1908007Sp(iLIZ50, iLIZ51, iLIZ52, iLIZ53, iLIZ54, iLIZ55, iLIZ56);
                break;
            case 9:
                int iLIZ57 = LIZ(42.0f);
                LIZ(34.0f);
                LIZ(34.0f);
                LIZ(28.0f);
                LIZ(20.0f);
                LIZ(24.0f);
                LIZ(16.0f);
                LIZ(14.0f);
                int iLIZ58 = LIZ(28.0f);
                int iLIZ59 = LIZ(28.0f);
                int iLIZ60 = LIZ(34.0f);
                int iLIZ61 = LIZ(28.0f);
                LIZ(12.0f);
                int iLIZ62 = LIZ(28.0f);
                int iLIZ63 = LIZ(34.0f);
                LIZ(60.0f);
                LIZ(24.0f);
                c1908007Sp = new C1908007Sp(iLIZ57, iLIZ58, iLIZ59, iLIZ60, iLIZ61, iLIZ62, iLIZ63);
                break;
            default:
                int iLIZ64 = LIZ(32.0f);
                LIZ(28.0f);
                LIZ(24.0f);
                LIZ(18.0f);
                LIZ(16.0f);
                LIZ(18.0f);
                LIZ(12.0f);
                LIZ(10.0f);
                int iLIZ65 = LIZ(18.0f);
                int iLIZ66 = LIZ(18.0f);
                int iLIZ67 = LIZ(24.0f);
                int iLIZ68 = LIZ(20.0f);
                LIZ(10.0f);
                int iLIZ69 = LIZ(18.0f);
                int iLIZ70 = LIZ(24.0f);
                LIZ(44.0f);
                LIZ(18.0f);
                c1908007Sp = new C1908007Sp(iLIZ64, iLIZ65, iLIZ66, iLIZ67, iLIZ68, iLIZ69, iLIZ70);
                break;
        }
        this.LIZ = c1908007Sp;
        this.LIZIZ = f;
        this.LIZJ = barrageFont;
        this.LIZLLL = f2;
        this.LJ = barrageSpeed;
    }
}
