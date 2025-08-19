package com.bytedance.android.live.liveinteract.voicechat.dialog;

import X.C0XNL;
import X.C12M5;
import X.C1637570sbg;
import X.C304610Bq4;
import X.C309430Bxq;
import X.C945080aal;
import Y.AConsumerS173S0000000_2;
import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;

/* loaded from: classes23.dex */
public class LinkInRoomGuestCancelApplyDialog extends BaseLiveDialog implements View.OnClickListener {
    public CompositeDisposable compositeDisposable;
    public TextView mCancel;
    public TextView mCancelApply;
    public DataCenter mDataCenter;
    public View mLayoutWaitingRank;
    public IRoom mRoom;
    public TextView mTvWaitingRank;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestCancelApplyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
    }

    private void onCancelApply() {
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(9));
        }
        dismiss();
    }

    private void initViews() {
        this.mCancelApply = (TextView) findViewById(R.id.c1t);
        this.mCancel = (TextView) findViewById(R.id.b5b);
        this.mLayoutWaitingRank = findViewById(R.id.n_g_res_0x7f0a5f84);
        this.mTvWaitingRank = (TextView) findViewById(R.id._3ks_res_0x7f0ac00f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancelApply, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancel, this);
    }

    private void getWaitingRankState() {
        IRoom iRoom = this.mRoom;
        if (iRoom == null) {
            return;
        }
        long id = iRoom.getId();
        int iLJ = C309430Bxq.LJ();
        if (iLJ == 0) {
            iLJ = 5;
        }
        Single<C12M5<IGetUserWaitingRankResult>> userWaitingRankPosition = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).getUserWaitingRankPosition(id, id, iLJ, 0);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(userWaitingRankPosition.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2(this, 15), new AConsumerS173S0000000_2(2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getWaitingRankState$0(C12M5 c12m5) {
        updateWaitingRankInfo((IGetUserWaitingRankResult) c12m5.LIZJ);
    }

    private void updateWaitingRankInfo(IGetUserWaitingRankResult iGetUserWaitingRankResult) {
        this.mLayoutWaitingRank.setVisibility(0);
        this.mTvWaitingRank.setText(iGetUserWaitingRankResult.getPrompt());
    }

    public void com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestCancelApplyDialog__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id.c1t) {
            onCancelApply();
        } else {
            if (id != R.id.b5b) {
                return;
            }
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39b5, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        initViews();
        getWaitingRankState();
    }

    public static void com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestCancelApplyDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LinkInRoomGuestCancelApplyDialog linkInRoomGuestCancelApplyDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestCancelApplyDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(linkInRoomGuestCancelApplyDialog, view);
        } else {
            OperateMonitor.onClick(view, linkInRoomGuestCancelApplyDialog.getClass().getName());
            com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestCancelApplyDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(linkInRoomGuestCancelApplyDialog, view);
        }
    }

    public static void com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestCancelApplyDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LinkInRoomGuestCancelApplyDialog linkInRoomGuestCancelApplyDialog, View view) {
        String simpleName;
        linkInRoomGuestCancelApplyDialog.com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestCancelApplyDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(linkInRoomGuestCancelApplyDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.di.LinkInRoomGuestCancelApplyDialog", "com_bytedance_android_live_liveinteract_voicechat_dialog_LinkInRoomGuestCancelApplyDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public LinkInRoomGuestCancelApplyDialog(Context context, DataCenter dataCenter, IRoom iRoom) {
        super(context, true);
        this.compositeDisposable = new CompositeDisposable();
        this.mDataCenter = dataCenter;
        this.mRoom = iRoom;
    }
}
