package com.bytedance.android.gamecp.business.playrank;

import X.AbstractC19782212Lh;
import X.AnonymousClass1208;
import X.C05DN;
import X.C0WPH;
import X.C0WPI;
import X.C0XNL;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS107S0100000_20;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PlayerRankSettingDyDialog extends BaseGamePromoteDialogV2 {
    public final C0WPI callback;
    public TextView contentTv;
    public int curStatus;
    public final String from;
    public boolean isSetting;
    public ImageView operationIv;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d1419;
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public Integer getBackgroundId() {
        return Integer.valueOf(R.drawable.__res_0x7f0858de);
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, C826900WPd.LIZIZ(364.0f), C826900WPd.LIZIZ(393.0f), -2};
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        if (!getMCompositeDisposable().isDisposed()) {
            getMCompositeDisposable().dispose();
        }
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() {
        String strLJIIJ;
        this.operationIv = (ImageView) findViewById(R.id.m_w_res_0x7f0a5975);
        this.contentTv = (TextView) findViewById(R.id.tv_content);
        if (Intrinsics.areEqual(this.from, "privacy_settings_prop")) {
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1198a9);
        } else {
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1198a8);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLJIIJ);
        String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f1198a4);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
        C0WPH.LIZ(spannableStringBuilder, strLJIIJ2, new C05DN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D"), new ALambdaS851S0100000_20(this, 18)));
        TextView textView = this.contentTv;
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        TextView textView2 = this.contentTv;
        if (textView2 != null) {
            textView2.setText(spannableStringBuilder);
        }
        statusChange(this.curStatus, true);
        ImageView imageView = this.operationIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.bytedance.android.gamecp.business.playrank.PlayerRankSettingDyDialog.initView.2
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
                    Observable<AbstractC19782212Lh<Object>> downloadPlayerRankStatus;
                    Observable<AbstractC19782212Lh<Object>> observableObserveOn;
                    Disposable disposableSubscribe;
                    PlayerRankSettingDyDialog playerRankSettingDyDialog = PlayerRankSettingDyDialog.this;
                    if (!playerRankSettingDyDialog.isSetting) {
                        if (!NetworkUtils.LJ(playerRankSettingDyDialog.getContext())) {
                            ToastUtil.LIZ(R.string.__res_0x7f11a314);
                        } else {
                            PlayerRankSettingDyDialog playerRankSettingDyDialog2 = PlayerRankSettingDyDialog.this;
                            int i = 1;
                            playerRankSettingDyDialog2.isSetting = true;
                            if (Intrinsics.areEqual(playerRankSettingDyDialog2.from, "privacy_settings_prop")) {
                                Lazy lazy = LiveBroadcastBaseClient.LIZ;
                                GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
                                if (PlayerRankSettingDyDialog.this.curStatus == 1) {
                                    i = 2;
                                }
                                downloadPlayerRankStatus = gamePromoteApi.setPropPlayerRankStatus(i, 0);
                            } else {
                                Lazy lazy2 = LiveBroadcastBaseClient.LIZ;
                                GamePromoteApi gamePromoteApi2 = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
                                if (PlayerRankSettingDyDialog.this.curStatus == 1) {
                                    i = 2;
                                }
                                downloadPlayerRankStatus = gamePromoteApi2.setDownloadPlayerRankStatus(i, 0);
                            }
                            if (downloadPlayerRankStatus != null && (observableObserveOn = downloadPlayerRankStatus.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(PlayerRankSettingDyDialog.this, 30), 6), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(PlayerRankSettingDyDialog.this, 31), 6))) != null) {
                                AnonymousClass1208.LIZ(disposableSubscribe, PlayerRankSettingDyDialog.this.getMCompositeDisposable());
                            }
                        }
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
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.playrank.PlayerRankSettingDyDialog$initView$2", "com_bytedance_android_gamecp_business_playrank_PlayerRankSettingDyDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewFindViewById = findViewById(R.id.iv_close);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 114));
        }
    }

    public final void statusChange(int i, boolean z) {
        if (!z) {
            this.curStatus = i;
            C0WPI c0wpi = this.callback;
            if (c0wpi != null) {
                c0wpi.onStatusChanged(i);
            }
        }
        if (this.curStatus == 2) {
            ImageView imageView = this.operationIv;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f08223c);
                return;
            }
            return;
        }
        ImageView imageView2 = this.operationIv;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f08223b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerRankSettingDyDialog(Context context, int i, String from, C0WPI c0wpi) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        this.curStatus = i;
        this.from = from;
        this.callback = c0wpi;
    }
}
