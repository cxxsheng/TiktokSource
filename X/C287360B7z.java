package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.Option;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287360B7z extends FrameLayout implements InterfaceC915550Zp8 {
    public final Option a;
    public final C0B83 b;
    public Map<Integer, View> c;

    public final C0B83 getListener() {
        return this.b;
    }

    public final Option getOption() {
        return this.a;
    }

    @Override // X.InterfaceC915550Zp8
    public final String LIZJ() {
        return this.a.toastText;
    }

    @Override // X.InterfaceC915550Zp8
    public Long getSubQuestionId() {
        return this.a.question;
    }

    @Override // X.InterfaceC915550Zp8
    public final void LIZ() {
        LIZLLL(R.id.j73).setBackgroundResource(R.drawable.__res_0x7f086964);
    }

    @Override // X.InterfaceC915550Zp8
    public final void LIZIZ() {
        LIZLLL(R.id.j73).setBackgroundResource(R.drawable.__res_0x7f086966);
    }

    @Override // X.InterfaceC915550Zp8
    public String getOptionKey() {
        String str = this.a.key;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final View LIZLLL(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.j73));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j73);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(R.id.j73), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.opt1.GradeOption", "com_bytedance_android_livesdk_feedback_view_option_GradeOption_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C287360B7z(Context context, Option option, C0B83 listener) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = option;
        this.b = listener;
        this.c = new LinkedHashMap();
        View.inflate(context, R.layout.__res_0x7f0d3e2f, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS43S0100000_6(this, 636));
    }
}
