package com.bytedance.android.livesdk.asr;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS116S0100000_29;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.asr.aio.ASRManagerService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class GiftASRDebugDialog extends DialogFragment {
    public final String TAG;
    public final ASRManagerService asrService;
    public View closeContainer;
    public CompositeDisposable compositeDisposable;
    public TextView contentArea;
    public ButtonStatus currentStatus;
    public TextView recordButton;
    public View rootView;

    public final ASRManagerService getAsrService() {
        return this.asrService;
    }

    private final void setUpASRAction() {
        updateRecordButtonText();
        TextView textView = this.recordButton;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.asr.GiftASRDebugDialog.setUpASRAction.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    GiftASRDebugDialog giftASRDebugDialog = GiftASRDebugDialog.this;
                    ButtonStatus buttonStatus = giftASRDebugDialog.currentStatus;
                    ButtonStatus buttonStatus2 = ButtonStatus.Recognizing;
                    if (buttonStatus == buttonStatus2) {
                        giftASRDebugDialog.getAsrService().stopASREngine();
                        GiftASRDebugDialog giftASRDebugDialog2 = GiftASRDebugDialog.this;
                        giftASRDebugDialog2.currentStatus = ButtonStatus.StartRecognize;
                        giftASRDebugDialog2.updateRecordButtonText();
                    } else {
                        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"家人们", "关注"});
                        GiftASRDebugDialog giftASRDebugDialog3 = GiftASRDebugDialog.this;
                        giftASRDebugDialog3.currentStatus = buttonStatus2;
                        giftASRDebugDialog3.updateRecordButtonText();
                        GiftASRDebugDialog.this.compositeDisposable.add(GiftASRDebugDialog.this.getAsrService().startASREngine(listListOf).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(GiftASRDebugDialog.this, 28), 4)));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.asr.GiftASRDebugDialog$setUpASRAction$1", "com_bytedance_android_livesdk_asr_GiftASRDebugDialog$setUpASRAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        this.asrService.stopASREngine();
        this.compositeDisposable.dispose();
        super.dismiss();
    }

    public final void updateRecordButtonText() {
        TextView textView = this.recordButton;
        if (textView != null) {
            textView.setText(this.currentStatus.getButtonText());
        }
    }

    public GiftASRDebugDialog(ASRManagerService asrService) {
        Intrinsics.checkNotNullParameter(asrService, "asrService");
        this.asrService = asrService;
        this.TAG = "GiftASREventTracker";
        this.currentStatus = ButtonStatus.StartRecognize;
        this.compositeDisposable = new CompositeDisposable();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.rootView;
        TextView textView2 = null;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dxd);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.closeContainer = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.rootView;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.vny);
        } else {
            textView = null;
        }
        this.recordButton = textView;
        View view4 = this.rootView;
        if (view4 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.e3l);
        }
        this.contentArea = textView2;
        View view5 = this.closeContainer;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS40S0100000_2(this, 531));
        }
        setUpASRAction();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c20, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
