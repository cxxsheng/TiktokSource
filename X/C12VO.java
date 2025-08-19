package X;

import com.ss.android.ad.applinksdk.model.BizLineType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12VO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12VO {
    public final C12VK LIZ = new C12VK();

    public final C12VK LIZ() {
        String str;
        String str2;
        C12VK c12vk = this.LIZ;
        C12VM c12vm = c12vk.LJIIJJI;
        if (c12vm != null) {
            Intrinsics.checkNotNull(c12vm);
            String str3 = c12vm.LIZLLL;
            if (str3 == null || str3.length() == 0) {
                C12W7.LIZ("WechatLinkModel not valid");
            }
            C12VM c12vm2 = this.LIZ.LJIIJJI;
            Intrinsics.checkNotNull(c12vm2);
            String str4 = c12vm2.LJII;
            if (str4 == null || str4.length() == 0) {
                C12VM c12vm3 = this.LIZ.LJIIJJI;
                Intrinsics.checkNotNull(c12vm3);
                c12vm3.LJII = this.LIZ.LJ;
            }
            return this.LIZ;
        }
        if (c12vk.LIZIZ <= 0 || (str = c12vk.LJ) == null || str.length() == 0 || (str2 = this.LIZ.LJFF) == null || str2.length() == 0) {
            C12W7.LIZ("AdAppLinkModel not valid");
        }
        String str5 = this.LIZ.LJII;
        if (str5 == null || str5.length() == 0) {
            C12VK c12vk2 = this.LIZ;
            C12W1.LIZ.getClass();
            c12vk2.LJII = C12W1.LJIILIIL;
        }
        return this.LIZ;
    }

    public final void LIZIZ(BizLineType bizLineType) {
        Intrinsics.checkNotNullParameter(bizLineType, "bizLineType");
        C12VK c12vk = this.LIZ;
        c12vk.getClass();
        c12vk.LJIIZILJ = bizLineType;
    }

    public final void LIZJ(int i) {
        this.LIZ.LJIILLIIL = Integer.valueOf(i);
    }

    public final void LIZLLL(String certID) {
        Intrinsics.checkNotNullParameter(certID, "certID");
        C12VK c12vk = this.LIZ;
        c12vk.getClass();
        c12vk.LJIJ = certID;
    }

    public final void LJ(String certParamJson) {
        Intrinsics.checkNotNullParameter(certParamJson, "certParamJson");
        C12VK c12vk = this.LIZ;
        c12vk.getClass();
        c12vk.LJIJI = certParamJson;
    }

    public final void LJFF(String logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.LIZ.LJ = logExtra;
    }

    public final void LJI(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.LIZ.LJI = packageName;
    }
}
