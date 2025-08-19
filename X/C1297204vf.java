package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1297204vf {
    @JvmStatic
    public static final void LIZ(FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id._020_res_0x7f0ab008);
        if (viewFindViewById == null) {
            View view = new View(activity);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, StatusBarUtils.getStatusBarHeight(activity));
            view.setId(R.id._020_res_0x7f0ab008);
            SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.utils.TopicStatusBarUtil.createStatusBarView()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            view.setBackgroundColor(i);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(view);
            View viewFindViewById2 = activity.findViewById(android.R.id.content);
            Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewFindViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, viewGroup.getChildCount() - 1);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setClipToPadding(true);
            return;
        }
        viewFindViewById.setBackgroundColor(i);
    }
}
