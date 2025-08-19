package X;

import Y.ACListenerS40S0100000_2;
import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendant;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fQz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131220fQz {
    public static final /* synthetic */ int LJFF = 0;
    public final Activity LIZ;
    public final C961890b1s LIZIZ;
    public C10XR LIZJ;
    public View LIZLLL;
    public Runnable LJ;

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideGuide: activity=");
        sb.append(this.LIZ);
        C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
        ViewGroup viewGroup = (ViewGroup) this.LIZ.findViewById(R.id.content);
        Runnable runnable = this.LJ;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(viewGroup, runnable);
        }
        this.LJ = null;
        C10XR c10xr = this.LIZJ;
        if (c10xr != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c10xr);
        }
        this.LIZJ = null;
        View view = this.LIZLLL;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        this.LIZLLL = null;
        IPendant iPendant = C1131050fQi.LIZ().g;
        if (iPendant != null) {
            iPendant.startPendantCount();
        }
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGuide: activity=");
        sb.append(this.LIZ);
        sb.append(" params=");
        sb.append(this.LIZIZ);
        C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
        View viewFindViewById = this.LIZ.findViewById(com.ss.android.ugc.aweme.R.id.sli);
        C1668590tPi c1668590tPi = new C1668590tPi(this.LIZ);
        c1668590tPi.LJIIIIZZ = true;
        c1668590tPi.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, com.ss.android.ugc.aweme.R.color.__res_0x7f0601d2);
        String str = this.LIZIZ.LIZJ;
        if (str == null) {
            str = "";
        }
        c1668590tPi.LJIIJ = str;
        c1668590tPi.LJ = false;
        c1668590tPi.LJIIZILJ = true;
        c1668590tPi.LJIJI = true;
        c1668590tPi.LJII = 0L;
        c1668590tPi.LIZIZ = (-UIUtils.dip2Px(this.LIZ, 24.0f)) + (viewFindViewById.getMeasuredWidth() / 2);
        C10XR c10xr = new C10XR(c1668590tPi);
        this.LIZJ = c10xr;
        int iLJ = c10xr.LJ() - viewFindViewById.getMeasuredWidth();
        C10XR c10xr2 = this.LIZJ;
        if (c10xr2 != null) {
            c10xr2.LJIIL(viewFindViewById, 48, iLJ, -iLJ);
        }
        ViewGroup viewGroup = (ViewGroup) this.LIZ.findViewById(R.id.content);
        FrameLayout frameLayout = new FrameLayout(this.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, com.ss.android.ugc.aweme.R.color.__res_0x7f0619fb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 3640));
        this.LIZLLL = frameLayout;
        viewGroup.addView(frameLayout, viewGroup.getChildCount() - 1);
        Runnable runnable = new Runnable() { // from class: X.0fQp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        };
        this.LJ = runnable;
        TimonTransmit.android_view_View_postDelayed(viewGroup, runnable, this.LIZIZ.LIZIZ);
        IPendant iPendant = C1131050fQi.LIZ().g;
        if (iPendant != null) {
            iPendant.stopPendantCount();
        }
        Keva keva = C1131060fQj.LIZ;
        C1131060fQj.LIZ.storeLong("last_time_shown_guide_page", System.currentTimeMillis());
    }

    public C1131220fQz(Activity activity, C961890b1s params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = activity;
        this.LIZIZ = params;
    }
}
