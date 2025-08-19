package com.bytedance.android.live.liveinteract.revenue.linkroomfight.dialog;

import X.C0C58;
import X.C0XNL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C308540BwP;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS3S0110100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CrossRoomLinkmicOperationDialog extends BaseLiveDialog implements View.OnClickListener {
    public CompositeDisposable compositeDisposable;
    public final LinkUserInfoCenterV2 infoCenter;
    public final boolean isLinkRoomFight;
    public String requestPage;
    public final ILinkPlayerInfoBridge userInfo;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_liveinteract_revenue_linkroomfight_dialog_CrossRoomLinkmicOperationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.compositeDisposable;
    }

    public final LinkUserInfoCenterV2 getInfoCenter() {
        return this.infoCenter;
    }

    public final ILinkPlayerInfoBridge getUserInfo() {
        return this.userInfo;
    }

    public final boolean isLinkRoomFight() {
        return this.isLinkRoomFight;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    private final void initViews() {
        String nickName;
        String strLJJIII;
        IRoomLinkerContentBridge value;
        TextView textView = (TextView) findViewById(R.id.hint);
        boolean z = true;
        Object[] objArr = new Object[1];
        IBaseUser user = this.userInfo.getUser();
        if (user == null || (nickName = user.getNickName()) == null) {
            nickName = "";
        }
        objArr[0] = nickName;
        textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119ba3, objArr));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.hint), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._48__res_0x7f0aca3a), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.xv__res_0x7f0a9bfc), this);
        Map.Entry<Long, ? extends IRoomLinkerContentBridge> entry = C0C58.LJIIL().LJIILL;
        if (entry == null || (value = entry.getValue()) == null || value.getRoomLinkSilenceStatus() != 1) {
            z = false;
        }
        TextView textView2 = (TextView) findViewById(R.id.xv__res_0x7f0a9bfc);
        if (!z) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ba1);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119ba4);
        }
        textView2.setText(strLJJIII);
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.compositeDisposable = compositeDisposable;
    }

    public final CrossRoomLinkmicOperationDialog setParams(String requestPage) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.requestPage = requestPage;
        return this;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39f8, (ViewGroup) null));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        initViews();
    }

    public void com_bytedance_android_live_liveinteract_revenue_linkroomfight_dialog_CrossRoomLinkmicOperationDialog__onClick$___twin___(View v) {
        Long lValueOf;
        String str;
        Single singleUnSilenceLinkRoom;
        IRoom value;
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        if (id == R.id._48__res_0x7f0aca3a) {
            RxBus rxBusLIZJ = RxBus.LIZJ();
            UserProfileEvent userProfileEvent = new UserProfileEvent(this.userInfo.getUser());
            userProfileEvent.setClickUserPosition("linked_audience_multiaudience");
            userProfileEvent.setReportSource("audience_audio");
            userProfileEvent.setReportType("data_card_linked_audience_mutiaudience");
            rxBusLIZJ.LIZ(userProfileEvent);
            if (this.isLinkRoomFight) {
                C308540BwP.LIZLLL(this.userInfo, "profile");
            }
            dismiss();
            return;
        }
        if (id == R.id.xv__res_0x7f0a9bfc) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getRoomId());
            } else {
                lValueOf = null;
            }
            long linkRoomId = this.userInfo.getLinkRoomId();
            boolean z = true;
            if (this.userInfo.getRoomLinkSilenceStatus() != 1) {
                z = false;
            }
            if (lValueOf != null) {
                if (!z) {
                    singleUnSilenceLinkRoom = ((LinkApi) LiveClient.get().getService(LinkApi.class)).silenceLinkRoom(lValueOf.longValue(), linkRoomId, 2);
                } else {
                    singleUnSilenceLinkRoom = ((LinkApi) LiveClient.get().getService(LinkApi.class)).unSilenceLinkRoom(lValueOf.longValue(), linkRoomId, 1);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                singleUnSilenceLinkRoom.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S0110100_6(this, z, jCurrentTimeMillis, 2), 162), new AConsumerS94S0100000_6((Function1) new ALambdaS3S0110100_6(this, z, jCurrentTimeMillis, 3), 162));
            }
            dismiss();
            if (!this.isLinkRoomFight) {
                return;
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.userInfo;
            if (z) {
                str = "unmute";
            } else {
                str = "mute";
            }
            C308540BwP.LIZLLL(iLinkPlayerInfoBridge, str);
            return;
        }
        if (id != R.id.b5b) {
            return;
        }
        dismiss();
    }

    public static void com_bytedance_android_live_liveinteract_revenue_linkroomfight_dialog_CrossRoomLinkmicOperationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(CrossRoomLinkmicOperationDialog crossRoomLinkmicOperationDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_liveinteract_revenue_linkroomfight_dialog_CrossRoomLinkmicOperationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(crossRoomLinkmicOperationDialog, view);
        } else {
            OperateMonitor.onClick(view, crossRoomLinkmicOperationDialog.getClass().getName());
            com_bytedance_android_live_liveinteract_revenue_linkroomfight_dialog_CrossRoomLinkmicOperationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(crossRoomLinkmicOperationDialog, view);
        }
    }

    public static void com_bytedance_android_live_liveinteract_revenue_linkroomfight_dialog_CrossRoomLinkmicOperationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(CrossRoomLinkmicOperationDialog crossRoomLinkmicOperationDialog, View view) {
        String simpleName;
        crossRoomLinkmicOperationDialog.com_bytedance_android_live_liveinteract_revenue_linkroomfight_dialog_CrossRoomLinkmicOperationDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(crossRoomLinkmicOperationDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.lin47.di.CrossRoomLinkmicOperationDialog", "com_bytedance_android_live_liveinteract_revenue_linkroomfight_dialog_CrossRoomLinkmicOperationDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossRoomLinkmicOperationDialog(Context mContext, ILinkPlayerInfoBridge userInfo, boolean z) {
        super(mContext, true);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.userInfo = userInfo;
        this.isLinkRoomFight = z;
        this.requestPage = "";
        this.compositeDisposable = new CompositeDisposable();
        this.infoCenter = (LinkUserInfoCenterV2) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
    }
}
