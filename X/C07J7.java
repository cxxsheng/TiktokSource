package X;

import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.content.Context;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.utils.RxErrorConsumer;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.07J7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07J7 implements C078W {
    public Context a;
    public boolean b;
    public Room c;
    public View d;
    public LottieAnimationView e;
    public HSImageView f;
    public HSImageView g;
    public TextView h;
    public View i;
    public final C07J8 j;
    public final LifecycleOwner k;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.C078W
    public final void setAlpha(float f) {
        View view = this.d;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C07J7.class.getName());
            LIZ(this, view);
        }
    }

    public C07J7(C07J8 c07j8, LifecycleOwner lifecycleOwner) {
        this.j = c07j8;
        this.k = lifecycleOwner;
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        HSImageView hSImageView = this.f;
        if (hSImageView != null) {
            hSImageView.setRotation(0.0f);
            this.g.setVisibility(8);
            this.g.clearAnimation();
            this.f.setVisibility(8);
            this.f.clearAnimation();
            this.h.setVisibility(8);
            LottieAnimationView lottieAnimationView = this.e;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
                this.e.setImageResource(R.drawable.__res_0x7f08716f);
            }
        }
    }

    public static void LIZ(C07J7 c07j7, View view) {
        String simpleName;
        C07J8 c07j8 = c07j7.j;
        if (c07j8 != null) {
            c07j8.Jd();
        }
        C671160QEd c671160QEd = C671160QEd.LIZ;
        c671160QEd.getClass();
        int iIntValue = ((Number) C671160QEd.LJIIIIZZ.getValue(c671160QEd, C671160QEd.LIZIZ[6])).intValue();
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PK_TOOLBAR_RED_DOT_LOCAL_SETTING;
        Integer numValueOf = Integer.valueOf(iIntValue);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        UIUtils.setViewVisibility(c07j7.i, 8);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c07j7.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.w.ToolbarScreenBehavior", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_widget_ToolbarScreenBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        View view2;
        View view3;
        this.d = view;
        this.a = view.getContext();
        this.c = (Room) dataCenter.get("data_room");
        this.b = ((Boolean) dataCenter.get("data_is_anchor")).booleanValue();
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.na7);
        this.g = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.na6);
        this.e = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id.na1);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id._11e_res_0x7f0ab611);
        this.e.setImageResource(R.drawable.__res_0x7f08716f);
        Observable.just("fonts/pk_random.ttf").subscribeOn(Schedulers.io()).map(new AFunctionS439S0100000_3(this, 1)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 1), RxErrorConsumer.INSTANCE);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.d, R.id._4p__res_0x7f0ac739);
        AnimationUtils.loadAnimation(view.getContext(), R.anim.__res_0x7f0103f7).setInterpolator(new LinearInterpolator());
        C671160QEd c671160QEd = C671160QEd.LIZ;
        c671160QEd.getClass();
        if (((Number) C671160QEd.LJIIIIZZ.getValue(c671160QEd, C671160QEd.LIZIZ[6])).intValue() > LivePluginProperties.LIVE_PK_TOOLBAR_RED_DOT_LOCAL_SETTING.LIZ().intValue() && (view3 = this.i) != null) {
            UIUtils.setViewVisibility(view3, 0);
        }
        Room room = this.c;
        if (room != null && room.isPaidRoom() && (view2 = this.d) != null) {
            view2.setAlpha(0.34f);
        }
    }
}
