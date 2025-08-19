package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.commonui.ENABLE_PREVIEW_RECOMMEND_DRAW;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.end.vs.EndContainerWidgetForVs;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.vs.model.VSRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IOfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06p8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1766306p8 {
    public final InterfaceC1766506pA LIZ;
    public DataCenter LIZIZ;
    public Bundle LIZJ;
    public Context LIZLLL;
    public Function0<Boolean> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.075o] */
    public C1766306p8(EndContainerWidgetForVs hybridContainer) {
        Intrinsics.checkNotNullParameter(hybridContainer, "hybridContainer");
        this.LIZ = hybridContainer;
        hybridContainer.Ig(new BaseStatelessMethod<C18482075p, Object>() { // from class: X.075o
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(C18482075p c18482075p, CallContext p1) {
                Object objValueOf;
                String idStr;
                boolean z;
                IOfficialChannelInfo officialChannelInfo;
                IBaseUser channelUser;
                String idString;
                Integer value;
                String str;
                String str2;
                C18482075p param = c18482075p;
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(p1, "p1");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("vsOpenLiveRoom-");
                IRoom iRoom = param.LIZ;
                String str3 = "null";
                if (iRoom == null) {
                    objValueOf = "null";
                } else {
                    objValueOf = Long.valueOf(iRoom.getId());
                }
                sb.append(objValueOf);
                sb.append('-');
                IRoom iRoom2 = param.LIZ;
                if (iRoom2 != null) {
                    idStr = iRoom2.getIdStr();
                } else {
                    idStr = null;
                }
                sb.append(idStr);
                ALogger.i("EndPageHybridHelper", StringBuilderCache.release(sb));
                try {
                    IRoom iRoom3 = param.LIZ;
                    String idStr2 = iRoom3.getIdStr();
                    Intrinsics.checkNotNullExpressionValue(idStr2, "<get-idStr>(...)");
                    iRoom3.setId(Long.parseLong(idStr2));
                    IRoom iRoom4 = param.LIZIZ;
                    String idStr3 = iRoom4.getIdStr();
                    Intrinsics.checkNotNullExpressionValue(idStr3, "<get-idStr>(...)");
                    iRoom4.setId(Long.parseLong(idStr3));
                    Episode episode = param.LIZLLL;
                    if (episode != null && (str2 = episode.idStr) != null && str2.length() > 0) {
                        Episode episode2 = param.LIZLLL;
                        String idStr4 = episode2.idStr;
                        Intrinsics.checkNotNullExpressionValue(idStr4, "idStr");
                        episode2.setId(Long.parseLong(idStr4));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("vsOpenEpisode-");
                        String str4 = param.LIZLLL.idStr;
                        if (str4 != null) {
                            str3 = str4;
                        }
                        sb2.append(str3);
                        ALogger.i("EndPageHybridHelper", StringBuilderCache.release(sb2));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.vs.EndPageHybridHelper$registerJSBFunc$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.i("EndPageHybridHelper", "format error!");
                }
                Function0<Boolean> function0 = this.a.LJ;
                if (function0 != null && function0.invoke().booleanValue()) {
                    return null;
                }
                C1766306p8 c1766306p8 = this.a;
                Episode episode3 = param.LIZLLL;
                IRoom iRoom5 = param.LIZ;
                IRoom iRoom6 = param.LIZIZ;
                boolean z2 = param.LIZJ;
                c1766306p8.getClass();
                if (iRoom5 == null) {
                    return null;
                }
                if (episode3 != null && (str = episode3.idStr) != null && str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ToastUtil.centerToast("该节目暂时无法播放");
                    ALogger.e("EndPageHybridHelper", "go to vs video room");
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putString("enter_from", "live_end");
                    bundle.putString("log_pb", iRoom5.getLog_pb());
                    bundle.putString("request_id", iRoom5.getRequestId());
                    bundle.putString("enter_from_merge", "live_end");
                    bundle.putString("live.intent.extra.LOG_PB", iRoom5.getLog_pb());
                    bundle.putString("live.intent.extra.REQUEST_ID", iRoom5.getRequestId());
                    bundle.putString("enter_method", "live_cover");
                    AnonymousClass0701.LIZLLL().LJJI(bundle, c1766306p8.LIZIZ);
                    String strLIZ = C1766306p8.LIZ("enter_from_merge", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
                    String strLIZ2 = C1766306p8.LIZ("enter_method", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
                    Bundle bundleLIZ = C1706606fV.LIZ().LIZ(c1766306p8.LIZJ);
                    String str5 = "";
                    if (Intrinsics.areEqual("homepage_hot", strLIZ) && (((Intrinsics.areEqual("live_cell", strLIZ2) && (value = ENABLE_PREVIEW_RECOMMEND_DRAW.INSTANCE.getValue()) != null && value.intValue() == 1) || Intrinsics.areEqual("video_head", strLIZ2)) && bundleLIZ != null)) {
                        bundle.putBoolean("live.intent.extra.CURRENT_ROOM_IS_DRAW", bundleLIZ.getBoolean("live.intent.extra.PRE_ROOM_IS_DRAW", false));
                        bundle.putInt("live.intent.extra.CURRENT_ROOM_DRAW_TYPE", bundleLIZ.getInt("live.intent.extra.PRE_ROOM_DRAW_TYPE", -1));
                        bundle.putString("live.intent.extra.CURRENT_ROOM_INNER_URL", bundleLIZ.getString("live.intent.extra.PRE_ROOM_INNER_URL", ""));
                    }
                    if (Intrinsics.areEqual("live_merge", strLIZ)) {
                        bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "live_merge");
                    } else if (Intrinsics.areEqual("homepage_hot", strLIZ) && Intrinsics.areEqual("video_head", strLIZ2)) {
                        bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "feed_video_head");
                    } else if (Intrinsics.areEqual("homepage_hot", strLIZ) && Intrinsics.areEqual("live_cell", strLIZ2)) {
                        bundle.putString("live.intent.extra.LIVE_END_FIRST_REQUEST_PAGE", "feed_live_cell");
                    }
                    if (z2 && iRoom6 != null) {
                        String idStr5 = iRoom6.getIdStr();
                        idStr5.toString();
                        String anchorId = iRoom6.getAnchorId();
                        if (anchorId == null) {
                            anchorId = "";
                        }
                        if (C1706606fV.LIZ().isMicRoom(iRoom6)) {
                            IRoom iRoom7 = (IRoom) iRoom6.castToOrNull(VSRoom.class);
                            if (iRoom7 != null && (officialChannelInfo = iRoom7.getOfficialChannelInfo()) != null && (channelUser = officialChannelInfo.getChannelUser()) != null && (idString = channelUser.getIdString()) != null) {
                                str5 = idString;
                            }
                            anchorId = str5;
                        }
                        bundle.putString("live.intent.extra.LIVE_END_IS_INSERTED", ProfileManager.VERSION);
                        bundle.putString("live.intent.extra.LIVE_END_ROOM_ID", idStr5);
                        bundle.putString("live.intent.extra.LIVE_END_ANCHOR_ID", anchorId);
                    } else {
                        bundle.putString("live.intent.extra.LIVE_END_IS_INSERTED", "0");
                    }
                    bundle.putString("live.intent.extra.LIVE_END_IS_AUTO_PLAY", ProfileManager.VERSION);
                    bundle.putString("live.intent.extra.LIVE_END_ORDER", ProfileManager.VERSION);
                    C1724606iP.LIZ().LIZLLL(c1766306p8.LIZLLL, iRoom5, bundle);
                }
                C1706606fV.LIZ().LJFF("live_end");
                DataCenter dataCenter = c1766306p8.LIZIZ;
                if (dataCenter == null) {
                    return null;
                }
                Object obj = dataCenter.get("is_embedded_live_room");
                if (obj == null) {
                    obj = Boolean.FALSE;
                }
                if (!((Boolean) obj).booleanValue()) {
                    return null;
                }
                AnonymousClass0701.LJFF().LJIIIIZZ();
                return null;
            }
        });
    }

    public static String LIZ(String str, ILiveLogFilter iLiveLogFilter) {
        String str2;
        if (iLiveLogFilter == null || (str2 = iLiveLogFilter.getMap().get(str)) == null) {
            return "";
        }
        return str2;
    }
}
