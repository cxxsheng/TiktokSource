package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1285404tl extends LinearLayout {
    public final DuxCheckBox a;
    public final DuxTextView b;
    public InterfaceC675100QTh c;

    public final void setCheckBoxClickListener(InterfaceC675100QTh interfaceC675100QTh) {
        this.c = interfaceC675100QTh;
    }

    public final void setChecked(boolean z) {
        DuxCheckBox duxCheckBox = this.a;
        if (duxCheckBox != null) {
            duxCheckBox.setChecked(z);
        }
    }

    public final void setTexColor(int i) {
        DuxTextView duxTextView = this.b;
        if (duxTextView != null) {
            duxTextView.setTextColor(i);
        }
    }

    public final void setCheckBoxColorMode(boolean z) {
        DuxCheckBox duxCheckBox = this.a;
        if (duxCheckBox != null) {
            duxCheckBox.setAlwaysLight(!z);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.pri.CommentCheckBoxView", "com_ss_android_ugc_aweme_comment_keyboard_refactor_privacy_CommentCheckBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1285404tl(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d040c, this);
        setOrientation(0);
        setGravity(16);
        DuxCheckBox duxCheckBox = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_6_res_0x7f0a1ff4);
        this.a = duxCheckBox;
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_7_res_0x7f0a1ff5);
        View rootView = getRootView();
        if (rootView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS40S0100000_2(this, 1618));
        }
        if (duxCheckBox != null) {
            duxCheckBox.setOnCheckedChangeListener(this.c);
        }
    }
}
