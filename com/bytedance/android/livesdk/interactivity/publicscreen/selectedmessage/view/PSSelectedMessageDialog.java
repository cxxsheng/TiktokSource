package com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view;

import X.C0XNL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C21248617yr;
import X.C274780Aj3;
import X.C941030aUE;
import X.C945080aal;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IPSFeaturedSettingMessage;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.PSSelectedMessageApi;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.SelectedMsgABHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PSSelectedMessageInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PSSelectedMessageDialog extends AppCompatDialog {
    public TextView cancelView;
    public final CompositeDisposable cd;
    public TextView closeView;
    public final DataCenter dataCenter;
    public final boolean isPublicScreenHelperMode;
    public TextView optionEntryView;

    public final CompositeDisposable getCd() {
        return this.cd;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    private final void changeViewIfNeed() {
        if (!this.isPublicScreenHelperMode) {
            return;
        }
        TextView textView = this.optionEntryView;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11aee6);
        }
        TextView textView2 = this.closeView;
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f1193b1);
        }
    }

    public final String getMode() {
        PSSelectedMessageInfo pSSelectedMessageInfo = DataCenterExtensionsKt.room(this.dataCenter).getPSSelectedMessageInfo();
        if (pSSelectedMessageInfo != null && pSSelectedMessageInfo.mode == 1) {
            return "ai";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    private final void setItemsClickListener() {
        TextView textView = this.optionEntryView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(this, 199));
        }
        TextView textView2 = this.closeView;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view.PSSelectedMessageDialog.setItemsClickListener.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    String strLJJIII;
                    Observable<C941030aUE<Object>> observableSendShowStatusChange;
                    Disposable disposableSubscribe;
                    IMessageManager iMessageManager = (IMessageManager) PSSelectedMessageDialog.this.getDataCenter().get("data_message_manager");
                    if (iMessageManager != null) {
                        FlexModel flexModel = (FlexModel) C21248617yr.LIZLLL(IPSFeaturedSettingMessage.class);
                        PSSelectedMessageDialog pSSelectedMessageDialog = PSSelectedMessageDialog.this;
                        IPSFeaturedSettingMessage iPSFeaturedSettingMessage = (IPSFeaturedSettingMessage) flexModel;
                        iPSFeaturedSettingMessage.setStatus(2L);
                        iPSFeaturedSettingMessage.setSource("CloseEntry");
                        if (!pSSelectedMessageDialog.isPublicScreenHelperMode) {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aee3);
                        } else {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aee4);
                        }
                        iPSFeaturedSettingMessage.setToast(strLJJIII);
                        iMessageManager.insertMessage(iPSFeaturedSettingMessage, true);
                        PSSelectedMessageApi.LIZ.getClass();
                        PSSelectedMessageApi pSSelectedMessageApi = (PSSelectedMessageApi) LiveClient.get().getService(PSSelectedMessageApi.class);
                        if (pSSelectedMessageApi != null && (observableSendShowStatusChange = pSSelectedMessageApi.sendShowStatusChange(DataCenterMiddlewareExKt.middlewareRoom(PSSelectedMessageDialog.this.getDataCenter()).getRoomId(), "only_switch", 2L)) != null) {
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            Observable<R> observableCompose = observableSendShowStatusChange.compose(new C945080aal());
                            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(496), 522), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(497), 522))) != null) {
                                RxUtilKt.LIZIZ(disposableSubscribe, PSSelectedMessageDialog.this.getCd());
                            }
                        }
                        MiddlewareLiveLogger.inst().sendLog("livesdk_selected_message_layer_click", MapsKt__MapsKt.mapOf(TuplesKt.to("click_type", "close"), TuplesKt.to("selected_mode_type", PSSelectedMessageDialog.this.getMode())), IRoom.class, C274780Aj3.class);
                        PSSelectedMessageDialog.this.dismiss();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.sel32.v.PSSelectedMessageDialog$setItemsClickListener$2", "com_bytedance_android_livesdk_interactivity_publicscreen_selectedmessage_view_PSSelectedMessageDialog$setItemsClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        TextView textView3 = this.cancelView;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 769));
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        setContentView(R.layout.__res_0x7f0d3ec1);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -2);
        }
        this.optionEntryView = (TextView) findViewById(R.id.rmh);
        this.closeView = (TextView) findViewById(R.id.dyf);
        this.cancelView = (TextView) findViewById(R.id.b5b);
        setItemsClickListener();
        changeViewIfNeed();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PSSelectedMessageDialog(Context context, DataCenter dataCenter, CompositeDisposable cd) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(cd, "cd");
        if (SelectedMsgABHelper.LIZIZ().LJIIIZ) {
            i = R.style.__res_0x7f120bb8;
        } else {
            i = R.style.__res_0x7f120bb7;
        }
        super(context, i);
        this.dataCenter = dataCenter;
        this.cd = cd;
        this.isPublicScreenHelperMode = SelectedMsgABHelper.LIZJ(DataCenterExtensionsKt.room(dataCenter));
    }
}
