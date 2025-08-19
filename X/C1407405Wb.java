package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Wb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1407405Wb extends C1407305Wa implements InterfaceC1627960sMB {
    public View f;

    @Override // X.InterfaceC1627960sMB
    public View getContentView() {
        return this.f;
    }

    @Override // X.InterfaceC1627960sMB
    public final View LIZ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d432b, getContentContainer(), false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407405Wb(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C1407305Wa, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ind1.sho11.fra1.CustomIconTemplate", "com_bytedance_android_livesdk_chatroom_indicator_shortterm_framework_CustomIconTemplate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1627960sMB
    public void setContentView(View view) {
        ViewGroup viewGroup;
        if (!Intrinsics.areEqual(view, this.f)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getContentContainer(), view);
            if (view != null) {
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                getContentContainer().addView(view);
            }
            this.f = view;
        }
    }
}
