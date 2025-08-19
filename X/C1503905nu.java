package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1503905nu extends C616730O0u {
    public final DuxTextView h;
    public final DuxTextView i;
    public final View j;
    public final View k;

    @Override // X.C616730O0u
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d44e8;
    }

    public final void setInvalid(boolean z) {
        if (z) {
            View view = this.j;
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
            View view2 = this.k;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
                return;
            }
            return;
        }
        View view3 = this.j;
        if (view3 != null) {
            ViewExtensionsKt.makeGone(view3);
        }
        View view4 = this.k;
        if (view4 == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(view4);
    }

    public final void setListener(View.OnClickListener onClickListener) {
        if (onClickListener == null) {
            DuxTextView duxTextView = this.h;
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = this.h;
        if (duxTextView2 != null) {
            ViewExtensionsKt.LJIIIIZZ(duxTextView2);
        }
        DuxTextView duxTextView3 = this.h;
        if (duxTextView3 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, onClickListener);
    }

    @Override // X.C616730O0u, X.AbstractC2287641EZj, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ui.v.WatchLaterInvalidVideoFooter", "com_ss_android_ugc_aweme_watchlater_ui_view_WatchLaterInvalidVideoFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1503905nu(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l6h);
        this.h = duxTextView;
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l6i);
        this.i = duxTextView2;
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.l6g);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r_o_res_0x7f0a78e2);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1t__res_0x7f0ab4f3);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1t__res_0x7f0ab4f4);
        if (duxTextView2 != null) {
            C1501105nS.LIZJ(duxTextView2, 12.0f, 1.15f, 2);
        }
        if (duxTextView != null) {
            C1501105nS.LIZJ(duxTextView, 12.0f, 1.15f, 2);
        }
        if (textView != null) {
            C1501105nS.LIZJ(textView, 14.0f, 0.0f, 6);
        }
        if (textView2 != null) {
            C1501105nS.LIZJ(textView2, 14.0f, 0.0f, 6);
        }
    }

    public final void LJIJ(int i, boolean z) {
        if (z) {
            DuxTextView duxTextView = this.i;
            if (duxTextView != null) {
                duxTextView.setText(getContext().getResources().getString(R.string.__res_0x7f11b84c, Integer.valueOf(i)));
                return;
            }
            return;
        }
        DuxTextView duxTextView2 = this.i;
        if (duxTextView2 == null) {
            return;
        }
        duxTextView2.setText(getContext().getResources().getString(R.string.__res_0x7f11b84b, Integer.valueOf(i)));
    }
}
