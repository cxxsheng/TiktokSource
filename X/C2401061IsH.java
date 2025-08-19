package X;

import android.os.Bundle;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlaySwitchOptConfig;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401061IsH {
    public static AmeBaseFragment LIZ() {
        if (C3104012d.LIZ) {
            C20633615hr c20633615hr = new C20633615hr();
            c20633615hr.setArguments(new Bundle());
            return c20633615hr;
        }
        C20634715i2 c20634715i2 = new C20634715i2();
        c20634715i2.setArguments(new Bundle());
        return c20634715i2;
    }

    public static String LIZIZ() {
        String strLIZJ;
        if (MomentService.INSTANCE.LJFF()) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            return brandService.getString("消息页展示{social_brand}", BrandService.LIZIZ);
        }
        BrandService brandService2 = BrandService.INSTANCE;
        brandService2.getClass();
        String string = brandService2.getString(R.string.__res_0x7f117b92, BrandService.LIZIZ);
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL == null || (strLIZJ = interfaceC1658650t9gLJIILIIL.LIZJ(string)) == null || strLIZJ.length() == 0) {
            return string;
        }
        return strLIZJ;
    }

    public static C1679050tga LIZJ() {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        String strLIZ5;
        C2401071IsI c2401071IsI = new C2401071IsI();
        if (BgPlaySwitchOptConfig.LIZ()) {
            strLIZ = C03BS.LIZ(R.string.__res_0x7f117b4a);
        } else if (BgAudioPlayOptConfig.LIZIZ()) {
            strLIZ = C03BS.LIZ(R.string.__res_0x7f117b45);
        } else {
            strLIZ = C03BS.LIZ(R.string.__res_0x7f117b4b);
        }
        c2401071IsI.LIZ = strLIZ;
        if (BgPlaySwitchOptConfig.LIZ() && BgPIPPlayOptConfig.LIZ()) {
            strLIZ2 = C03BS.LIZ(R.string.__res_0x7f117c99);
        } else if (BgPIPPlayOptConfig.LIZ()) {
            strLIZ2 = C03BS.LIZ(R.string.__res_0x7f117c91);
        } else {
            strLIZ2 = C03BS.LIZ(R.string.__res_0x7f117c9a);
        }
        c2401071IsI.LIZJ = strLIZ2;
        if (BgPIPPlayOptConfig.LIZ()) {
            strLIZ3 = C03BS.LIZ(R.string.__res_0x7f117c92);
        } else {
            strLIZ3 = C03BS.LIZ(R.string.__res_0x7f117c9b);
        }
        c2401071IsI.LIZLLL = strLIZ3;
        if (BgPIPPlayOptConfig.LIZ()) {
            strLIZ4 = C03BS.LIZ(R.string.__res_0x7f117cb0);
        } else {
            strLIZ4 = C03BS.LIZ(R.string.__res_0x7f117ca2);
        }
        c2401071IsI.LJ = strLIZ4;
        if (BgPIPPlayOptConfig.LIZ()) {
            strLIZ5 = C03BS.LIZ(R.string.__res_0x7f117ca9);
        } else {
            strLIZ5 = C03BS.LIZ(R.string.__res_0x7f117ca3);
        }
        c2401071IsI.LJFF = strLIZ5;
        c2401071IsI.LJII = "退出抖音时，开启小窗播放";
        c2401071IsI.LJIIIIZZ = "看视频时退出抖音生效";
        return c2401071IsI.LIZ();
    }

    public static void LIZLLL(CommonItemView itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        InterfaceC1658650t9g interfaceC1658650t9gLJIILIIL = C1ISK.LIZIZ.LJIILIIL();
        if (interfaceC1658650t9gLJIILIIL != null) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            itemView.setLeftText(interfaceC1658650t9gLJIILIIL.LIZJ(brandService.getString(R.string.__res_0x7f117b92, BrandService.LIZIZ)));
            itemView.setRightUIMode(1);
        }
        if (MomentService.INSTANCE.LJFF()) {
            BrandService brandService2 = BrandService.INSTANCE;
            brandService2.getClass();
            itemView.setLeftText(brandService2.getString("消息页展示{social_brand}", BrandService.LIZIZ));
            itemView.setRightUIMode(1);
        }
        itemView.setVisibility(0);
    }
}
