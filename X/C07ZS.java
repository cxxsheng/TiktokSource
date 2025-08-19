package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.widget.InterceptLinearLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ZS, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07ZS implements C07ZB<C07ZW> {
    public final View LIZ;
    public final Context LIZIZ;
    public final C07ZE<C07ZL> LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public LinearLayout LJFF;

    @Override // X.C07ZB
    public final void destroy() {
        C07ZU.LIZJ("IndicatorVH destroy");
    }

    @Override // X.C07ZB
    public final void init() {
        InterceptLinearLayout interceptLinearLayout;
        C07ZU.LIZJ("IndicatorVH inited!");
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.oop);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.v_u);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.yrz);
        if ((linearLayout instanceof InterceptLinearLayout) && (interceptLinearLayout = (InterceptLinearLayout) linearLayout) != null) {
            interceptLinearLayout.setIntercept(true);
        }
        this.LJFF = linearLayout;
        TextView textView = this.LIZLLL;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(this, 451));
        }
        TextView textView2 = this.LJ;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS41S0100000_3(this, 452));
        }
    }

    public C07ZS(View rootView, Context context, C07ZE<C07ZL> actionController) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actionController, "actionController");
        this.LIZ = rootView;
        this.LIZIZ = context;
        this.LIZJ = actionController;
    }
}
