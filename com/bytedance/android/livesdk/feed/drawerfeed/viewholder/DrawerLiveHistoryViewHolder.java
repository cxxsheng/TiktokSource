package com.bytedance.android.livesdk.feed.drawerfeed.viewholder;

import X.C0XNL;
import X.C2359291HGy;
import X.InterfaceC1485280oe3;
import X.InterfaceC2283991ELi;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.feed.drawerfeed.api.LiveHistoryApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DrawerLiveHistoryViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC2283991ELi a;
    public final View b;
    public final View c;
    public final View d;
    public final HSImageView e;
    public final HSImageView f;
    public final TextView g;
    public final TextView h;
    public FeedItem i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerLiveHistoryViewHolder(View itemView, final Function1<? super FeedItem, Unit> deleteAction, InterfaceC2283991ELi interfaceC2283991ELi) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(deleteAction, "deleteAction");
        this.a = interfaceC2283991ELi;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pbf);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sas);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bk_);
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pbj);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sat);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_delete);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.viewholder.DrawerLiveHistoryViewHolder.2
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
                    Room room;
                    String currentUserIdStr;
                    String uidStr;
                    ScheduledLiveItem scheduledLiveItem;
                    Room room2;
                    String idStr;
                    ScheduledLiveItem scheduledLiveItem2;
                    InterfaceC1485280oe3 interfaceC1485280oe3User;
                    ScheduledLiveItem scheduledLiveItem3;
                    InterfaceC1485280oe3 interfaceC1485280oe3User2;
                    String uidStr2;
                    ScheduledLiveItem scheduledLiveItem4;
                    deleteAction.invoke(this.i);
                    IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                    String str = "0";
                    if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null) {
                        DrawerLiveHistoryViewHolder drawerLiveHistoryViewHolder = this;
                        LiveHistoryApi liveHistoryApi = (LiveHistoryApi) LiveClient.get().getService(LiveHistoryApi.class);
                        String currentUserIdStr2 = interfaceC1485280oe3User2.getCurrentUserIdStr();
                        Intrinsics.checkNotNullExpressionValue(currentUserIdStr2, "getCurrentUserIdStr(...)");
                        ArrayList arrayList = new ArrayList();
                        FeedItem feedItem = drawerLiveHistoryViewHolder.i;
                        if (feedItem == null || (scheduledLiveItem4 = feedItem.scheduledLive) == null || (uidStr2 = scheduledLiveItem4.getUidStr()) == null) {
                            uidStr2 = "0";
                        }
                        arrayList.add(uidStr2);
                        liveHistoryApi.deleteStoryRequest(currentUserIdStr2, arrayList).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(213), 333), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(214), 333));
                    }
                    DrawerLiveHistoryViewHolder drawerLiveHistoryViewHolder2 = this;
                    drawerLiveHistoryViewHolder2.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    FeedItem feedItem2 = drawerLiveHistoryViewHolder2.i;
                    String simpleName = null;
                    if (feedItem2 != null && (scheduledLiveItem3 = feedItem2.scheduledLive) != null) {
                        room = scheduledLiveItem3.room;
                    } else {
                        room = null;
                    }
                    if (room != null) {
                        str = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("history_is_on_live", str);
                    linkedHashMap.put("enter_from_merge", "drawer_hot");
                    linkedHashMap.put("enter_method", "live_history_card");
                    IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
                    String str2 = "";
                    if (iUserService2 == null || (interfaceC1485280oe3User = iUserService2.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                        currentUserIdStr = "";
                    }
                    linkedHashMap.put("user_id", currentUserIdStr);
                    FeedItem feedItem3 = drawerLiveHistoryViewHolder2.i;
                    if (feedItem3 == null || (scheduledLiveItem2 = feedItem3.scheduledLive) == null || (uidStr = scheduledLiveItem2.getUidStr()) == null) {
                        uidStr = "";
                    }
                    linkedHashMap.put("anchor_id", uidStr);
                    FeedItem feedItem4 = drawerLiveHistoryViewHolder2.i;
                    if (feedItem4 != null && (scheduledLiveItem = feedItem4.scheduledLive) != null && (room2 = scheduledLiveItem.room) != null && (idStr = room2.getIdStr()) != null) {
                        str2 = idStr;
                    }
                    linkedHashMap.put("room_id", str2);
                    C2359291HGy.LIZLLL().sendLog("livesdk_history_delete", linkedHashMap, new Object[0]);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.f.dra5.vie.DrawerLiveHistoryViewHolder$2", "com_bytedance_android_livesdk_feed_drawerfeed_viewholder_DrawerLiveHistoryViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS43S0100000_6(this, ReportExperiment.MASK_REPORT));
    }
}
