package com.bytedance.android.live.revlink.impl.multianchor.ui;

import X.C0XNL;
import X.InterfaceC1828630xZq;
import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RoundedLabelTitle extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public Map<Integer, View> a;
    public final Map<PlayMode, View> b;
    public PlayMode c;
    public InterfaceC1828630xZq d;

    public final PlayMode getCurrentPlayMode() {
        return this.c;
    }

    public final InterfaceC1828630xZq getOnTapPlayModeListener() {
        return this.d;
    }

    public final PlayMode getPlayMode() {
        return this.c;
    }

    public final void setOnTapPlayModeListener(InterfaceC1828630xZq interfaceC1828630xZq) {
        this.d = interfaceC1828630xZq;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.mul1.ui.RoundedLabelTitle", "com_bytedance_android_live_revlink_impl_multianchor_ui_RoundedLabelTitle_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(PlayMode playMode) {
        boolean z;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        if (this.c == playMode) {
            return;
        }
        this.c = playMode;
        TextView textView = (TextView) LIZ(R.id.s_q_res_0x7f0a7eeb);
        boolean z2 = true;
        if (playMode == PlayMode.PERSONAL_PK) {
            z = true;
        } else {
            z = false;
        }
        textView.setSelected(z);
        TextView textView2 = (TextView) LIZ(R.id.z2f);
        if (playMode != PlayMode.TEAM_PK) {
            z2 = false;
        }
        textView2.setSelected(z2);
        View view = (View) ((HashMap) this.b).get(playMode);
        if (view != null) {
            view.bringToFront();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedLabelTitle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        HashMap map = new HashMap();
        this.b = map;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3fa8, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.s_q_res_0x7f0a7eeb), new ACListenerS73S0100000_36(this, 75));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.z2f), new ACListenerS73S0100000_36(this, 76));
        map.put(PlayMode.PERSONAL_PK, LIZ(R.id.s_q_res_0x7f0a7eeb));
        map.put(PlayMode.TEAM_PK, LIZ(R.id.z2f));
    }
}
