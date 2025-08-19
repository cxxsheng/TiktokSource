package X;

import Y.ACListenerS31S0200000_18;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746330T9g {
    public static final /* synthetic */ int LJ = 0;
    public final Activity LIZ;
    public final boolean LIZIZ;
    public CommonItemView LIZJ;
    public final boolean LIZLLL;

    public static boolean LIZIZ() {
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (aVMusic != null && aVMusic.isPreventDownload()) {
            return true;
        }
        return false;
    }

    public C746330T9g(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = false;
        C2268221DjV.LIZ().LJIJJLI().getReactDuetSettingCurrent(2);
        this.LIZLLL = C0THE.LIZ();
    }

    public static void LIZ(C746330T9g c746330T9g, LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (c746330T9g.LIZLLL) {
            boolean z = false;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1f4c, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.common.views.CommonItemView");
            CommonItemView commonItemView = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            c746330T9g.LIZJ = commonItemView;
            if (commonItemView != null) {
                if (!LIZIZ()) {
                    C2317371Fga.LJIIL.getClass();
                    if (((Boolean) new C0TCY().LIZ()).booleanValue()) {
                        z = true;
                    }
                }
                commonItemView.setChecked(z);
            }
            parent.addView(c746330T9g.LIZJ, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(c746330T9g.LIZ, 52.0f)));
            CommonItemView commonItemView2 = c746330T9g.LIZJ;
            if (commonItemView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, new ACListenerS31S0200000_18(c746330T9g, parent, 4));
            }
        }
    }
}
