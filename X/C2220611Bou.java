package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragContainer;
import com.bytedance.android.livesdk.chatroom.viewmodule.record.RecordDragParentView;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.live.IQuickRecordPopupWindow;
import com.bytedance.android.uicomponent.loading.CircularProgressView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.text.SimpleDateFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Bou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220611Bou extends PopupWindow implements IQuickRecordPopupWindow {
    public final Activity a;
    public final long b;
    public final String c;
    public final CircularProgressView d;
    public final TextView e;
    public final RecordDragParentView f;
    public final RecordDragContainer g;
    public final FrameLayout h;
    public long i;
    public long j;

    @Override // com.bytedance.android.livesdkapi.depend.live.IQuickRecordPopupWindow
    public final long getRecordTimes() {
        return this.i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IQuickRecordPopupWindow
    public final void setRecordTimes(long j) {
        this.i = j;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IQuickRecordPopupWindow
    public final void setDismissListener(final Function1<? super Long, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0545
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                C2220611Bou c2220611Bou = this.a;
                if (c2220611Bou.j <= 0) {
                    c2220611Bou.j = c2220611Bou.i;
                }
                action.invoke(Long.valueOf(c2220611Bou.j));
            }
        });
    }

    public C2220611Bou(Activity context, String ownerDisplayName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ownerDisplayName, "ownerDisplayName");
        this.a = context;
        this.b = 15L;
        this.c = ownerDisplayName;
        setContentView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4090, (ViewGroup) null));
        View contentView = getContentView();
        C071K.LIZJ.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(contentView, 1024);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._1cm_res_0x7f0ab22a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecordDragParentView recordDragParentView = (RecordDragParentView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = recordDragParentView;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4091, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1cn_res_0x7f0ab22b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        CircularProgressView circularProgressView = (CircularProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = circularProgressView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1co_res_0x7f0ab22c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1ha_res_0x7f0ab2e6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        RecordDragContainer recordDragContainer = (RecordDragContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.g = recordDragContainer;
        setAnimationStyle(R.style.__res_0x7f120c46);
        setWidth(-1);
        setHeight(-1);
        recordDragParentView.LJII(0, UtilityKotlinExtentionsKt.LJIIJ(12), 0);
        recordDragContainer.setDragParentView(recordDragParentView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(circularProgressView, new ACListenerS40S0100000_2(this, 622));
    }

    @Override // android.widget.PopupWindow, com.bytedance.android.livesdkapi.depend.live.IQuickRecordPopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, C2220611Bou.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        View quickRecordWatermark = ((IHostShare) ServiceManager.LJIIJ(IHostShare.class)).getQuickRecordWatermark(this.a, this.c);
        if (quickRecordWatermark != null) {
            this.h.addView(quickRecordWatermark);
        }
        this.d.setProgress(0.0f);
        TextView textView = this.e;
        SimpleDateFormat simpleDateFormat = C1911507Ty.LIZ;
        textView.setText(C1911507Ty.LIZIZ(this.b));
        this.f.LIZ(this.g);
        this.g.setX(i2 - C1621630sBy.LIZJ(52.0f));
        this.g.setY(C1621630sBy.LJIILLIIL() - C1621630sBy.LIZJ(50.0f));
        this.i = 0L;
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.1BeI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final long j;
                if (Looper.myLooper() == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                }
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "QuickRecordPopupWindow$showAtLocation$2_run_handler");
                final TransmitHandler transmitHandler2 = transmitHandler;
                final long j2 = (this.a.b + 1) * 1000;
                float score = DeviceScoreHelper.getScore(false);
                if (score > 0.0f && score < new SSettingKey<Float>() { // from class: X.07OJ
                    {
                        Float.valueOf(7.09f);
                    }
                }.getValue().floatValue()) {
                    j = 1000;
                } else {
                    j = 200;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final C2220611Bou c2220611Bou = this.a;
                transmitHandler2.postDelayed(new Runnable() { // from class: X.1Bk4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c2220611Bou.i = System.currentTimeMillis() - jCurrentTimeMillis;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("record time:");
                        sb.append(c2220611Bou.i);
                        ALogger.e("QuickRecordPopupWindow", StringBuilderCache.release(sb));
                        final C2220611Bou c2220611Bou2 = c2220611Bou;
                        long j3 = c2220611Bou2.i;
                        final long j4 = j2;
                        if (j3 <= j4) {
                            TextView textView2 = c2220611Bou2.e;
                            final long j5 = j;
                            TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.1Bk5
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    long jRound = Math.round(c2220611Bou2.i / j5) * j5;
                                    TextView textView3 = c2220611Bou2.e;
                                    if (textView3 != null) {
                                        textView3.setText(C1911507Ty.LIZIZ(jRound));
                                    }
                                    CircularProgressView circularProgressView = c2220611Bou2.d;
                                    if (circularProgressView != null) {
                                        circularProgressView.setProgress(r0.i / j4);
                                    }
                                }
                            });
                            long j6 = c2220611Bou.i;
                            long j7 = j;
                            long j8 = j6 % j7;
                            if (j8 <= j7 / 2) {
                                j8 = j7 - j8;
                            }
                            transmitHandler2.postDelayed(this, j8);
                            return;
                        }
                        Looper looperMyLooper = Looper.myLooper();
                        if (looperMyLooper != null) {
                            ThreadMethodProxy.quit(looperMyLooper);
                        }
                        View contentView = c2220611Bou.getContentView();
                        if (contentView == null) {
                            return;
                        }
                        final C2220611Bou c2220611Bou3 = c2220611Bou;
                        TimonTransmit.android_view_View_post(contentView, new Runnable() { // from class: X.1Bk6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c2220611Bou3);
                            }
                        });
                    }
                }, j);
                Looper.loop();
            }
        }));
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
