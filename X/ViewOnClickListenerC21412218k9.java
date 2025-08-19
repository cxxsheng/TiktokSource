package X;

import Y.ACListenerS81S0100000_44;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.videoshop.event.CommonLayerEvent;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import defpackage.v2;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.18k9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewOnClickListenerC21412218k9 extends RelativeLayout implements View.OnClickListener, InterfaceC21412418kB {
    public RecyclerView a;
    public LinearLayout b;
    public Animator c;
    public Animator d;
    public InterfaceC21412518kC e;
    public final ACListenerS81S0100000_44 f;

    public final void LIZIZ() {
        if (getVisibility() == 0) {
            getDismissAnimator().start();
        }
    }

    private Animator getDismissAnimator() {
        if (this.d == null) {
            this.d = new AnimatorSet();
            ((AnimatorSet) this.d).playTogether(ObjectAnimator.ofFloat(this.b, "alpha", 1.0f, 0.0f).setDuration(160L), ObjectAnimator.ofFloat(this.b, "translationX", 0.0f, r2.getLayoutParams().width).setDuration(320L));
            TimonTransmit.android_animation_Animator_addListener(this.d, new AnimatorListenerAdapter() { // from class: X.18kA
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    UIUtils.setViewVisibility(this.a, 8);
                }
            });
        }
        return this.d;
    }

    private Animator getShowAnimator() {
        if (this.c == null) {
            this.c = new AnimatorSet();
            ((AnimatorSet) this.c).playTogether(ObjectAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f).setDuration(160L), ObjectAnimator.ofFloat(this.b, "translationX", r2.getLayoutParams().width, 0.0f).setDuration(320L));
        }
        return this.c;
    }

    @Override // X.InterfaceC21412418kB
    public void setCallback(InterfaceC21412518kC interfaceC21412518kC) {
        this.e = interfaceC21412518kC;
    }

    public final void LIZJ(List<Integer> list) {
        setVisibility(0);
        getShowAnimator().start();
        C21412718kE c21412718kE = new C21412718kE(this);
        c21412718kE.a = list;
        c21412718kE.notifyDataSetChanged();
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.setAdapter(c21412718kE);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC21412218k9.class.getName());
            LIZ(this, view);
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
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.playspeed.PlaySpeedLayerView", "com_ss_android_videoshop_layer_playspeed_PlaySpeedLayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ViewOnClickListenerC21412218k9(Context context) {
        super(context);
        this.f = new ACListenerS81S0100000_44(this, 35);
        RelativeLayout.inflate(getContext(), R.layout.__res_0x7f0d0675, this);
        this.a = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.so0);
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lal);
        this.a.setLayoutManager(new LinearLayoutManager(getContext()));
        setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
    }

    public static void LIZ(ViewOnClickListenerC21412218k9 viewOnClickListenerC21412218k9, View view) {
        String simpleName;
        if (view == viewOnClickListenerC21412218k9) {
            viewOnClickListenerC21412218k9.LIZIZ();
            Object obj = viewOnClickListenerC21412218k9.e;
            if (obj != null) {
                ((BaseVideoLayer) obj).getHost().notifyEvent(new CommonLayerEvent(304));
            }
        } else {
            viewOnClickListenerC21412218k9.getClass();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC21412218k9.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.playspeed.PlaySpeedLayerView", "com_ss_android_videoshop_layer_playspeed_PlaySpeedLayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
