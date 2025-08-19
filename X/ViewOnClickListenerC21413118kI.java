package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.command.BaseLayerCommand;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.event.CommonLayerEvent;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import com.ss.android.videoshop.layer.toolbar.ToolbarLayer;
import com.ss.android.videoshop.layer.widget.SSSeekBar;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import defpackage.v2;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* renamed from: X.18kI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewOnClickListenerC21413118kI extends RelativeLayout implements View.OnClickListener, InterfaceC21413418kL {
    public View a;
    public View b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TextView h;
    public ImageView i;
    public ImageView j;
    public ImageView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public SSSeekBar f4475m;
    public SSSeekBar n;
    public LinearLayout o;
    public ImageView p;
    public TextView q;
    public float r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f4476t;
    public boolean u;
    public C437870GzW v;
    public InterfaceC836710WlG w;
    public Animator x;
    public Animator y;

    private Animator getDismissAnimator() {
        if (this.y == null) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f).setDuration(160L);
            this.y = duration;
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0X15
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    UIUtils.setViewVisibility(this.a, 8);
                }
            });
        }
        return this.y;
    }

    private Animator getShowAnimator() {
        if (this.x == null) {
            this.x = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f).setDuration(160L);
        }
        return this.x;
    }

    public final void LIZLLL() {
        Object obj;
        String str;
        Resolution resolution;
        TextView textView = this.h;
        if (textView != null && (obj = this.w) != null) {
            VideoStateInquirer videoStateInquirer = ((BaseVideoLayer) obj).getVideoStateInquirer();
            if (videoStateInquirer != null && (resolution = videoStateInquirer.getResolution()) != null) {
                int i = C0IP8.LIZ[resolution.ordinal()];
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            str = "标清";
                        } else {
                            str = "蓝光";
                        }
                    } else {
                        str = "超清";
                    }
                } else {
                    str = "高清";
                }
            } else {
                str = "";
            }
            textView.setText(str);
        }
    }

    public final void LJ() {
        int i;
        VideoStateInquirer videoStateInquirer;
        Object obj = this.w;
        boolean z = false;
        if (obj != null && (videoStateInquirer = ((BaseVideoLayer) obj).getVideoStateInquirer()) != null && videoStateInquirer.isPlaying()) {
            z = true;
        }
        ImageView imageView = this.i;
        int i2 = R.drawable.__res_0x7f084b67;
        if (imageView != null) {
            if (z) {
                i = R.drawable.__res_0x7f084b67;
            } else {
                i = R.drawable.__res_0x7f084be2;
            }
            imageView.setImageResource(i);
        }
        ImageView imageView2 = this.l;
        if (imageView2 != null) {
            if (!z) {
                i2 = R.drawable.__res_0x7f084be2;
            }
            imageView2.setImageResource(i2);
        }
    }

    public final void LJFF() {
        PlaybackParams playbackParams;
        int speed;
        Object obj = this.w;
        if (obj != null) {
            VideoStateInquirer videoStateInquirer = ((BaseVideoLayer) obj).getVideoStateInquirer();
            if (videoStateInquirer != null && (playbackParams = videoStateInquirer.getPlaybackParams()) != null && (speed = (int) (playbackParams.getSpeed() * 100.0f)) != -1) {
                this.g.setText(C637270OsM.LIZ(speed));
            } else {
                this.g.setText(R.string.__res_0x7f116749);
            }
        }
    }

    public final void LIZJ() {
        if (this.u) {
            int i = this.f4476t;
            if (i >= 100) {
                this.p.setImageResource(R.drawable.__res_0x7f0831e3);
                return;
            }
            if (i >= 80) {
                this.p.setImageResource(R.drawable.__res_0x7f0831ec);
                return;
            }
            if (i >= 60) {
                this.p.setImageResource(R.drawable.__res_0x7f0831ea);
                return;
            }
            if (i >= 40) {
                this.p.setImageResource(R.drawable.__res_0x7f0831e8);
                return;
            } else if (i >= 10) {
                this.p.setImageResource(R.drawable.__res_0x7f0831e6);
                return;
            } else {
                this.p.setImageResource(R.drawable.__res_0x7f0831e4);
                return;
            }
        }
        int i2 = this.f4476t;
        if (i2 >= 100) {
            this.p.setImageResource(R.drawable.__res_0x7f0831e2);
            return;
        }
        if (i2 >= 80) {
            this.p.setImageResource(R.drawable.__res_0x7f0831eb);
            return;
        }
        if (i2 >= 60) {
            this.p.setImageResource(R.drawable.__res_0x7f0831e9);
            return;
        }
        if (i2 >= 40) {
            this.p.setImageResource(R.drawable.__res_0x7f0831e7);
        } else if (i2 >= 10) {
            this.p.setImageResource(R.drawable.__res_0x7f0831e5);
        } else {
            this.p.setImageResource(R.drawable.__res_0x7f0831e1);
        }
    }

    @Override // X.InterfaceC21413418kL
    public void setCallback(InterfaceC836710WlG interfaceC836710WlG) {
        this.w = interfaceC836710WlG;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC21413118kI.class.getName());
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
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.to.ToolbarLayout", "com_ss_android_videoshop_layer_toolbar_ToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(boolean z) {
        Bundle bundle;
        if (z) {
            LJ();
            Object obj = this.w;
            if (obj != null) {
                PlayEntity playEntity = ((BaseVideoLayer) obj).getPlayEntity();
                String string = "";
                if (playEntity != null && (bundle = playEntity.getBundle()) != null) {
                    string = bundle.getString("video_title", "");
                }
                if (!TextUtils.isEmpty(string) && !string.equals(this.c.getText().toString())) {
                    this.c.setText(string);
                }
            }
            LIZLLL();
            LJFF();
        }
        if (this.v == null) {
            C437870GzW c437870GzW = new C437870GzW();
            this.v = c437870GzW;
            c437870GzW.LIZ = new WeakReference<>(this);
            Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(getContext(), this.v, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver != null && intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getExtras() != null) {
                int i = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getExtras().getInt("level");
                int i2 = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getExtras().getInt("scale");
                Bundle extras = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getExtras();
                boolean z2 = true;
                int i3 = extras.getInt("status", 1);
                if (i2 > 0) {
                    this.f4476t = (i * 100) / i2;
                    if (i3 != 2) {
                        z2 = false;
                    }
                    this.u = z2;
                    LIZJ();
                }
            }
        }
        if (z) {
            UIUtils.setViewVisibility(this, 0);
            getShowAnimator().start();
        } else {
            if (getVisibility() != 0) {
                return;
            }
            getDismissAnimator().start();
        }
    }

    public ViewOnClickListenerC21413118kI(Context context) {
        super(context);
        this.f4476t = 100;
        C21413218kJ c21413218kJ = new C21413218kJ(this);
        RelativeLayout.inflate(getContext(), R.layout.__res_0x7f0d370b, this);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fg5);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e8i);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.skm);
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.job);
        this.f4475m = (SSSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tay);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.khe);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, this);
        this.f4475m.setOnSSSeekBarChangeListener(c21413218kJ);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.joa);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jol);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ysb);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dtl);
        final TextView textView = this.g;
        final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 15.0f);
        if (textView != null) {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0Lws
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(textView, rect);
                    int i = rect.top;
                    int i2 = iDip2Px;
                    rect.top = i - i2;
                    rect.bottom += i2;
                    rect.left -= i2;
                    rect.right += i2;
                    TouchDelegate touchDelegate = new TouchDelegate(rect, textView);
                    if (View.class.isInstance(textView.getParent())) {
                        ((View) textView.getParent()).setTouchDelegate(touchDelegate);
                    }
                }
            });
        }
        final TextView textView2 = this.h;
        final int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 15.0f);
        if (textView2 != null) {
            TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.0Lws
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(textView2, rect);
                    int i = rect.top;
                    int i2 = iDip2Px2;
                    rect.top = i - i2;
                    rect.bottom += i2;
                    rect.left -= i2;
                    rect.right += i2;
                    TouchDelegate touchDelegate = new TouchDelegate(rect, textView2);
                    if (View.class.isInstance(textView2.getParent())) {
                        ((View) textView2.getParent()).setTouchDelegate(touchDelegate);
                    }
                }
            });
        }
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asb);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.joi);
        this.n = (SSSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jok);
        this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bq4);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bq3);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4ef_res_0x7f0ac55c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, this);
        this.n.setOnSSSeekBarChangeListener(c21413218kJ);
        setVisibility(8);
    }

    public static void LIZ(ViewOnClickListenerC21413118kI viewOnClickListenerC21413118kI, View view) {
        BaseVideoLayer baseVideoLayer;
        VideoStateInquirer videoStateInquirer;
        InterfaceC836710WlG interfaceC836710WlG;
        BaseVideoLayer baseVideoLayer2;
        VideoStateInquirer videoStateInquirer2;
        BaseVideoLayer baseVideoLayer3;
        VideoStateInquirer videoStateInquirer3;
        viewOnClickListenerC21413118kI.getClass();
        if (view.getId() != R.id.skm && view.getId() != R.id.joi) {
            if (view.getId() == R.id.job) {
                Object obj = viewOnClickListenerC21413118kI.w;
                if (obj != null && (videoStateInquirer3 = (baseVideoLayer3 = (BaseVideoLayer) obj).getVideoStateInquirer()) != null && videoStateInquirer3.isHalfScreen()) {
                    baseVideoLayer3.execCommand(new BaseLayerCommand(103));
                }
            } else if (view.getId() == R.id.asb) {
                Object obj2 = viewOnClickListenerC21413118kI.w;
                if (obj2 != null && (videoStateInquirer2 = (baseVideoLayer2 = (BaseVideoLayer) obj2).getVideoStateInquirer()) != null && videoStateInquirer2.isFullScreen()) {
                    baseVideoLayer2.execCommand(new BaseLayerCommand(104));
                }
            } else if (view.getId() == R.id.dtl) {
                InterfaceC836710WlG interfaceC836710WlG2 = viewOnClickListenerC21413118kI.w;
                if (interfaceC836710WlG2 != null) {
                    ToolbarLayer toolbarLayer = (ToolbarLayer) interfaceC836710WlG2;
                    toolbarLayer.LJFF(false);
                    toolbarLayer.notifyEvent(new CommonLayerEvent(1002));
                }
            } else if (view.getId() == R.id.ysb && (interfaceC836710WlG = viewOnClickListenerC21413118kI.w) != null) {
                ToolbarLayer toolbarLayer2 = (ToolbarLayer) interfaceC836710WlG;
                toolbarLayer2.LJFF(false);
                toolbarLayer2.notifyEvent(new CommonLayerEvent(1003));
            }
        } else {
            Object obj3 = viewOnClickListenerC21413118kI.w;
            if (obj3 != null && (videoStateInquirer = (baseVideoLayer = (BaseVideoLayer) obj3).getVideoStateInquirer()) != null) {
                if (videoStateInquirer.isPaused()) {
                    baseVideoLayer.execCommand(new BaseLayerCommand(207));
                } else {
                    baseVideoLayer.execCommand(new BaseLayerCommand(208));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC21413118kI.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.to.ToolbarLayout", "com_ss_android_videoshop_layer_toolbar_ToolbarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
