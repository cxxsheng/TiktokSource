package X;

import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08iO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2234108iO {
    public static RelativeLayout LIZ(AwemeSplashMask splashMask) {
        Intrinsics.checkNotNullParameter(splashMask, "splashMask");
        RelativeLayout relativeLayout = new RelativeLayout(splashMask.getContext());
        relativeLayout.setId(R.id.iw5);
        SceneContextHookUtil.setViewInvokePoint(relativeLayout, "com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashClickAreaUtil.addClickAreaRoot()");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) C085A.LIZIZ(116));
        layoutParams.addRule(12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, layoutParams);
        splashMask.addView(relativeLayout);
        return relativeLayout;
    }
}
