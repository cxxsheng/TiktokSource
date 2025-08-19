package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.076H, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C076H extends RecyclerView.Adapter<C076I> {
    public final List<IBannerInRoom> a;
    public final List<IBannerInRoom> b;
    public final C1614960s1D c;
    public final String d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        final C076I holder = (C076I) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final IBannerInRoom item = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0z__res_0x7f0aaf9c);
        ImageUtil.LJ(imageView, item.getImage(), 0);
        final C076H c076h = holder.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.076G
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C076G.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C076G c076g, View view) {
                Long lValueOf;
                String str;
                boolean zBooleanValue;
                List<String> trackingTypes;
                String strJoinToString$default;
                Boolean boolIsAnchor;
                InterfaceC1162204Zt<IRoom> room;
                IRoom value;
                String currentUserIdStr;
                IMiddlewareUserCenter iMiddlewareUserCenterUser;
                TransmitHandler transmitHandler;
                c076g.getClass();
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
                if (iBaseLiveActionHandler != null) {
                    iBaseLiveActionHandler.handle(holder.itemView.getContext(), item.getSchemaUrl());
                }
                C1614960s1D c1614960s1D = c076h.c;
                if (c1614960s1D != null) {
                    RunnableC1615080s1P runnableC1615080s1P = c1614960s1D.LIZLLL;
                    if (runnableC1615080s1P != null && (transmitHandler = c1614960s1D.LIZJ) != null) {
                        QmiHandler.removeCallbacks2(transmitHandler, runnableC1615080s1P);
                    }
                    c1614960s1D.LJFF = false;
                }
                IBannerInRoom iBannerInRoom = c076h.a.get(i);
                int i2 = i;
                String str2 = c076h.d;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String simpleName = null;
                if (iBannerInRoom != null) {
                    lValueOf = Long.valueOf(iBannerInRoom.getId());
                } else {
                    lValueOf = null;
                }
                linkedHashMap.put("banner_id", String.valueOf(lValueOf));
                linkedHashMap.put("request_page", "top");
                ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                String str3 = "";
                if (!filter.getMap().containsKey("event_page") || (str = filter.getMap().get("event_page")) == null) {
                    str = "";
                }
                linkedHashMap.put("event_page", str);
                InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, null);
                if (interfaceC1591810rPsLJFF != null && (room = interfaceC1591810rPsLJFF.getRoom()) != null && (value = room.getValue()) != null) {
                    linkedHashMap.put("anchor_id", value.getAnchorId());
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                        currentUserIdStr = "";
                    }
                    linkedHashMap.put("user_id", currentUserIdStr);
                    linkedHashMap.put("room_id", value.getIdStr());
                    linkedHashMap.put("room_type", C0C7G.LIZJ(value));
                    linkedHashMap.put("log_pb", value.getLog_pb());
                }
                linkedHashMap.put("banner_action", "auto");
                linkedHashMap.put("index", String.valueOf(i2));
                InterfaceC1591810rPs interfaceC1591810rPsLJFF2 = C1689206ch.LJFF(0L, null);
                if (interfaceC1591810rPsLJFF2 != null && (boolIsAnchor = interfaceC1591810rPsLJFF2.isAnchor()) != null) {
                    zBooleanValue = boolIsAnchor.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                linkedHashMap.put("is_anchor", String.valueOf(zBooleanValue));
                linkedHashMap.put("log_id", String.valueOf(str2));
                if (iBannerInRoom != null && (trackingTypes = iBannerInRoom.getTrackingTypes()) != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(trackingTypes, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                    str3 = strJoinToString$default;
                }
                linkedHashMap.put("tracking_type", str3);
                MiddlewareLiveLogger.inst().sendLog("livesdk_live_banner_click", linkedHashMap, new Object[0]);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("native click: url =");
                sb.append(item.getSchemaUrl());
                ALogger.i("tag_banner_TOP", StringBuilderCache.release(sb));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(c076g.toString());
                        sb2.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.act.ban.NativeTopRightComponent$NativeActivityTopRightAdapter$ViewHolder$bind$1", "com_bytedance_android_livesdk_chatroom_viewmodule_activity_banner_NativeTopRightComponent$NativeActivityTopRightAdapter$ViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c84, parent, false);
        ALogger.i("tag_banner_TOP", "native onCreateViewHolder");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C076I(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public C076H(List<IBannerInRoom> items, C1614960s1D c1614960s1D, String str) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = items;
        this.b = items;
        this.c = c1614960s1D;
        this.d = str;
    }
}
