package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.042M, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C042M extends FlowControlUIAlbumBottom {
    public final DmtTextView a;
    public final C042N b;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
    public DmtTextView getSureTextView() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
    public View getHintTextView() {
        View view = new View(getContext());
        view.setVisibility(8);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.flo.al.SocialFlowControlUIBottomView", "com_ss_android_ugc_aweme_social_camera_flow_album_SocialFlowControlUIBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.042N, android.view.View] */
    public C042M(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r3 = new DmtTextView(context) { // from class: X.042N
            @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.flo.al.SocialFlowControlUIBottomView$proxyView$1", "com_ss_android_ugc_aweme_social_camera_flow_album_SocialFlowControlUIBottomView$proxyView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
            public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
                super.setText(charSequence, bufferType);
                DmtTextView dmtTextView = this.a;
                if (dmtTextView != null) {
                    dmtTextView.setText(charSequence, bufferType);
                }
            }
        };
        this.b = r3;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d354b, (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zj3);
        addView(viewInflate, layoutParams);
        addView((View) r3, new FrameLayout.LayoutParams(0, 0));
        if (viewInflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 4634));
        }
    }
}
