package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.150c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204915150c extends FrameLayout implements InterfaceC1733950v78 {
    public InterfaceC204916150d a;
    public final Function2<Integer, Integer, Unit> b;
    public View c;
    public String d;
    public String e;
    public boolean f;

    @Override // X.InterfaceC1733950v78
    public View getView() {
        return this;
    }

    public final View getHybridView() {
        return this.c;
    }

    public final boolean getStatePaused() {
        return this.f;
    }

    public final String getToLoadFallbackUrl() {
        return this.e;
    }

    public final String getToLoadUrl() {
        return this.d;
    }

    @Override // X.InterfaceC1733950v78
    public final void onPause() {
        InterfaceC204916150d interfaceC204916150d = this.a;
        if (interfaceC204916150d != null) {
            interfaceC204916150d.onPause();
        }
        this.f = true;
    }

    @Override // X.InterfaceC1733950v78
    public final void onResume() {
        InterfaceC204916150d interfaceC204916150d = this.a;
        if (interfaceC204916150d != null) {
            interfaceC204916150d.onResume();
        }
        this.f = false;
    }

    public final void setHybridView(View view) {
        this.c = view;
    }

    public final void setStatePaused(boolean z) {
        this.f = z;
    }

    public final void setToLoadFallbackUrl(String str) {
        this.e = str;
    }

    public final void setToLoadUrl(String str) {
        this.d = str;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.i.IMDynamicViewWrapperFrameLayout", "com_ss_android_ugc_aweme_live_livehostimpl_im_IMDynamicViewWrapperFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1733950v78
    public final void LIZ(String str, String str2) {
        if (str == null && str2 == null) {
            ((InterfaceC1420540mxd) C937420aOP.LIZIZ(InterfaceC1420540mxd.class)).w("TTLIVE_IM_INDUSTRY", "error load url null");
            return;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        InterfaceC204916150d interfaceC204916150d = this.a;
        if (interfaceC204916150d != null) {
            interfaceC204916150d.LIZ(str, str2);
        } else {
            this.d = str;
            this.e = str2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C204915150c(InterfaceC204916150d interfaceC204916150d, Context context, C0JZ9 c0jz9) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = interfaceC204916150d;
        this.b = c0jz9;
        if (interfaceC204916150d != null && this.c == null) {
            View view = interfaceC204916150d.getView();
            this.c = view;
            if (view != null) {
                this.a = interfaceC204916150d;
                addView(view);
            }
        }
        if (TiktokSkinHelper.isNightMode()) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F8");
        }
        setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }
}
