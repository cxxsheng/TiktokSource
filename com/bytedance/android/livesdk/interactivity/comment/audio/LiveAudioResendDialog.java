package com.bytedance.android.livesdk.interactivity.comment.audio;

import X.C0XNL;
import X.C1576430r14;
import X.C300170Biu;
import X.C300180Biv;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveAudioResendDialog extends AppCompatDialog implements View.OnClickListener {
    public final Lazy cancelView$delegate;
    public C1576430r14 commentPresenter;
    public final C300170Biu failureEvent;
    public final Lazy resendView$delegate;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_interactivity_comment_audio_LiveAudioResendDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final TextView getCancelView() {
        return (TextView) this.cancelView$delegate.getValue();
    }

    private final TextView getResendView() {
        return (TextView) this.resendView$delegate.getValue();
    }

    public void com_bytedance_android_livesdk_interactivity_comment_audio_LiveAudioResendDialog__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() == R.id._26f_res_0x7f0abd28) {
            C300170Biu c300170Biu = this.failureEvent;
            if (c300170Biu.LIZJ) {
                RxBus rxBusLIZJ = RxBus.LIZJ();
                C300170Biu c300170Biu2 = this.failureEvent;
                rxBusLIZJ.LIZ(new C300180Biv(c300170Biu2.LIZ, c300170Biu2.LIZIZ));
            } else {
                C1576430r14 c1576430r14 = this.commentPresenter;
                if (c1576430r14 != null) {
                    c1576430r14.LJJJJZ(c300170Biu.LIZIZ, c300170Biu.LIZ, true, false);
                }
            }
        }
        this.commentPresenter = null;
        dismiss();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3933, (ViewGroup) null));
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
        TextView resendView = getResendView();
        if (resendView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(resendView, this);
        }
        TextView cancelView = getCancelView();
        if (cancelView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cancelView, this);
        }
    }

    public static void com_bytedance_android_livesdk_interactivity_comment_audio_LiveAudioResendDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveAudioResendDialog liveAudioResendDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_interactivity_comment_audio_LiveAudioResendDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveAudioResendDialog, view);
        } else {
            OperateMonitor.onClick(view, liveAudioResendDialog.getClass().getName());
            com_bytedance_android_livesdk_interactivity_comment_audio_LiveAudioResendDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveAudioResendDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_interactivity_comment_audio_LiveAudioResendDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveAudioResendDialog liveAudioResendDialog, View view) {
        String simpleName;
        liveAudioResendDialog.com_bytedance_android_livesdk_interactivity_comment_audio_LiveAudioResendDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveAudioResendDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.au.LiveAudioResendDialog", "com_bytedance_android_livesdk_interactivity_comment_audio_LiveAudioResendDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAudioResendDialog(Context context, C300170Biu failureEvent, C1576430r14 c1576430r14) {
        super(context, R.style.__res_0x7f120bb7);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(failureEvent, "failureEvent");
        this.failureEvent = failureEvent;
        this.commentPresenter = c1576430r14;
        this.resendView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 204));
        this.cancelView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 203));
    }
}
