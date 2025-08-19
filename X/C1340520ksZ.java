package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageViewServiceImpl;
import com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ksZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340520ksZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Aweme aweme) {
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
        FrameLayout.LayoutParams layoutParams = null;
        if ((activityLIZIZ instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityLIZIZ) != null) {
            C1340550ksc.LIZ.getClass();
            String strLJFF = C1340550ksc.LJFF(aweme);
            if (strLJFF != null) {
                C1556240qUV c1556240qUV = new C1556240qUV(strLJFF, componentActivity, aweme);
                IAnchorLightWebPageViewService iAnchorLightWebPageViewServiceLIZ = AnchorLightWebPageViewServiceImpl.LIZ();
                C1556000qU7 c1556000qU7LJFF = iAnchorLightWebPageViewServiceLIZ.LJFF(componentActivity, c1556240qUV);
                if (C899050Z8q.LIZ) {
                    int iLIZJ = C886230Yiw.LIZJ(-1);
                    c1556000qU7LJFF.getView();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1556000qU7LJFF, R.id.orq);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.leftMargin = iLIZJ;
                        layoutParams.rightMargin = iLIZJ;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                }
                if (c1556000qU7LJFF.s) {
                    iAnchorLightWebPageViewServiceLIZ.LJ(componentActivity, c1556240qUV);
                    c1556000qU7LJFF.LIZLLL();
                }
                iAnchorLightWebPageViewServiceLIZ.show(componentActivity, "search");
            }
        }
    }
}
