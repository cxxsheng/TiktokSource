package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10N8, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10N8 {
    public static boolean LIZ(PostTabFragment2 fragment) {
        int childCount;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ViewGroup viewGroup = fragment.f4742m;
        if (viewGroup == null || (childCount = viewGroup.getChildCount()) < 1) {
            return false;
        }
        int i = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DmtStatusView)) {
                ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                if (viewGroup2.getChildCount() > 0) {
                    int childCount2 = viewGroup2.getChildCount();
                    for (int i2 = 0; i2 < childCount2; i2++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i2);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() == 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof TextView) && ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2).getText().equals(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112b53))) {
                            return true;
                        }
                    }
                }
            }
            i++;
        } while (i < childCount);
        return false;
    }
}
