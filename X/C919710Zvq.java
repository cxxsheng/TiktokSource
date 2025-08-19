package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomIMInfo;
import com.bytedance.android.livesdkapi.distribution.LiveExternalScene;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919710Zvq extends AbstractC919760Zvv {
    public final AbstractC904960ZVj b;

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "FetchRoomInfoForPreloadTask";
    }

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(this.b.LJIIL));
        return linkedHashMap;
    }

    public C919710Zvq(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.b = session;
    }

    @Override // X.AbstractC919760Zvv
    public final void LIZ(Map<String, ? extends Object> extra) {
        LiveExternalScene liveExternalSceneNc;
        String scene;
        BaseRoomFetcher baseRoomFetcher;
        LiveExternalScene liveExternalSceneNc2;
        String scene2;
        BaseRoomFetcher baseRoomFetcher2;
        Intrinsics.checkNotNullParameter(extra, "extra");
        AbstractC904960ZVj abstractC904960ZVj = this.b;
        if (abstractC904960ZVj.LJJIII == null && abstractC904960ZVj.LJJZ == null && abstractC904960ZVj.LJJIIJ == null) {
            final String str = abstractC904960ZVj.LJJIIZI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prefetch room info, roomId: ");
            sb.append(this.b.LJIIL);
            C284470Ayg.LJI(StringBuilderCache.release(sb));
            BaseRoomFetcher.FetchListener fetchListener = new BaseRoomFetcher.FetchListener() { // from class: X.0Zvr
                @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                public final void LIZ(IRoom roomInterface) {
                    InterfaceC1162304Zu interfaceC1162304Zu;
                    RoomIMInfo roomIMInfo;
                    Intrinsics.checkNotNullParameter(roomInterface, "roomInterface");
                    Room room = (Room) ModelXCastToKt.toModel(roomInterface);
                    if (room == null) {
                        C284470Ayg.LJI("prefetch room info failed, modelX convert failed");
                        return;
                    }
                    if (this.LIZ.b.LJJZ == null) {
                        room.setIsPrefetch(true);
                        Room roomLIZIZ = ((LiveRoomCacheManager) C919960ZwF.LIZ()).LIZIZ(room.getRoomId());
                        if (roomLIZIZ != null && (roomIMInfo = roomLIZIZ.getRoomIMInfo()) != null && !room.hasValidImInfo()) {
                            room.setRoomIMInfo(roomIMInfo);
                        }
                        this.LIZ.b.LJIILIIL(room);
                        if (C787200Unb.LIZ() && new SettingKey<Boolean>() { // from class: X.081J
                            {
                                Boolean bool = Boolean.FALSE;
                            }
                        }.getValue().booleanValue()) {
                            MiddlewareRoomContext.y8.getClass();
                            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
                            if (middlewareRoomContextLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) middlewareRoomContextLIZ.h8.LIZ(middlewareRoomContextLIZ, MiddlewareRoomContext.z8[288])) != null) {
                                interfaceC1162304Zu.setValue(room);
                            }
                        }
                        if (!room.hasMicRoomField()) {
                            ((LiveRoomCacheManager) C919960ZwF.LIZ()).LJ(room);
                        }
                        C919790Zvy.LIZ.logRoomTask(this.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("fetch", "success")), str);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("prefetch room info success, roomId: ");
                        sb2.append(room.getId());
                        C284470Ayg.LJI(StringBuilderCache.release(sb2));
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                public final void onFetchFailed(int i, String str2, String str3) {
                    String str4;
                    C919790Zvy c919790Zvy = C919790Zvy.LIZ;
                    C919710Zvq c919710Zvq = this.LIZ;
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("error_return_status", "fetch failed");
                    pairArr[1] = TuplesKt.to("error_code", Integer.valueOf(i));
                    String str5 = "";
                    if (str2 == null) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    pairArr[2] = TuplesKt.to("error_msg", str4);
                    if (str3 != null) {
                        str5 = str3;
                    }
                    pairArr[3] = TuplesKt.to("log_id", str5);
                    c919790Zvy.logRoomTask(c919710Zvq, MapsKt__MapsKt.mapOf(pairArr), str);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchRoomStateForPreload, fetch fail:errorCode=");
                    sb2.append(i);
                    sb2.append(",errMsg=");
                    sb2.append(str2);
                    sb2.append(", logID=");
                    sb2.append(str3);
                    ALogger.e("FetchRoomForPreloadTask", StringBuilderCache.release(sb2));
                }
            };
            BaseRoomFetcher baseRoomFetcherNewRoomFetcher$default = null;
            if (LiveSplitEnterRoomUtils.LIZ.enableSplitReplaceForInner()) {
                AbstractC904960ZVj abstractC904960ZVj2 = this.b;
                IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                if (iRoomModuleService != null) {
                    baseRoomFetcherNewRoomFetcher$default = IRoomModuleService.DefaultImpls.newRoomFetcher$default(iRoomModuleService, 1, fetchListener, this.b.LJIIL, null, 8, null);
                }
                abstractC904960ZVj2.LJJIIJ = baseRoomFetcherNewRoomFetcher$default;
                C078C c078c = this.b.LJJIIJZLJL;
                if (c078c != null && (liveExternalSceneNc2 = c078c.nc()) != null && (scene2 = liveExternalSceneNc2.getScene()) != null && (baseRoomFetcher2 = this.b.LJJIII) != null) {
                    baseRoomFetcher2.LIZLLL = scene2;
                }
                BaseRoomFetcher baseRoomFetcher3 = abstractC904960ZVj2.LJJIIJ;
                if (baseRoomFetcher3 != null) {
                    baseRoomFetcher3.start();
                    return;
                }
                return;
            }
            AbstractC904960ZVj abstractC904960ZVj3 = this.b;
            IRoomModuleService iRoomModuleService2 = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService2 != null) {
                baseRoomFetcherNewRoomFetcher$default = IRoomModuleService.DefaultImpls.newRoomFetcher$default(iRoomModuleService2, 2, fetchListener, this.b.LJIIL, null, 8, null);
            }
            abstractC904960ZVj3.LJJIII = baseRoomFetcherNewRoomFetcher$default;
            C078C c078c2 = this.b.LJJIIJZLJL;
            if (c078c2 != null && (liveExternalSceneNc = c078c2.nc()) != null && (scene = liveExternalSceneNc.getScene()) != null && (baseRoomFetcher = this.b.LJJIII) != null) {
                baseRoomFetcher.LIZLLL = scene;
            }
            BaseRoomFetcher baseRoomFetcher4 = this.b.LJJIII;
            if (baseRoomFetcher4 == null) {
                return;
            }
            baseRoomFetcher4.start();
        }
    }
}
