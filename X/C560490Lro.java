package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.ExtentionsKt;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560490Lro {
    public static C560470Lrm LIZ(ViewGroup parent, MediaChooseViewModel2 vm, FragmentManager fragmentManager) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityLJIJI = IMExtKt.LJIJI(context);
        if (!ExtentionsKt.LJFF() || activityLJIJI == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ExtentionsKt.LIZJ(activityLJIJI, R.layout.__res_0x7f0d192f, "Album_Item_Image_Nita_View")) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d192f, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C560470Lrm c560470Lrm = new C560470Lrm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, vm);
        c560470Lrm.q = fragmentManager;
        return c560470Lrm;
    }
}
