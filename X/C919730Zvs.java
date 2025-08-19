package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.LiveExternalScene;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zvs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919730Zvs extends AbstractC919760Zvv {
    public final AbstractC904960ZVj b;

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "InnerPreloadRoomTask";
    }

    public C919730Zvs(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.b = session;
    }

    @Override // X.AbstractC919760Zvv
    public final void LIZ(Map<String, ? extends Object> extra) {
        Boolean bool;
        LiveExternalScene liveExternalSceneNc;
        String scene;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Object obj = extra.get("isFast");
        BaseRoomFetcher baseRoomFetcherNewRoomFetcher$default = null;
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue()) {
            AbstractC904960ZVj abstractC904960ZVj = this.b;
            if (abstractC904960ZVj.LJJZ == null) {
                MutableLiveData<Room> mutableLiveData = abstractC904960ZVj.LJJIJLIJ;
                if (mutableLiveData != null && mutableLiveData.getValue() != null) {
                    return;
                }
                IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                if (iRoomModuleService != null) {
                    baseRoomFetcherNewRoomFetcher$default = IRoomModuleService.DefaultImpls.newRoomFetcher$default(iRoomModuleService, 1, new BaseRoomFetcher.FetchListener() { // from class: X.0Zvt
                        @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                        public final void LIZ(IRoom room) {
                            LiveData liveData;
                            Intrinsics.checkNotNullParameter(room, "room");
                            AbstractC904960ZVj abstractC904960ZVj2 = this.LIZ.b;
                            if (abstractC904960ZVj2 != null && (liveData = abstractC904960ZVj2.LJJIJLIJ) != null) {
                                liveData.setValue(ModelXCastToKt.toModel(room));
                            }
                        }

                        @Override // com.bytedance.android.livesdk.chatroom.detail.BaseRoomFetcher.FetchListener
                        public final void onFetchFailed(int i, String str, String str2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("InnerPreloadRoomTask, fetch fail:errorCode=");
                            sb.append(i);
                            sb.append(",errMsg=");
                            sb.append(str);
                            sb.append(", logID=");
                            sb.append(str2);
                            ALogger.i("InnerPreloadRoomTask", StringBuilderCache.release(sb));
                        }
                    }, this.b.LJIIL, null, 8, null);
                }
                C078C c078c = this.b.LJJIIJZLJL;
                if (c078c != null && (liveExternalSceneNc = c078c.nc()) != null && (scene = liveExternalSceneNc.getScene()) != null) {
                    if (baseRoomFetcherNewRoomFetcher$default == null) {
                        return;
                    } else {
                        baseRoomFetcherNewRoomFetcher$default.LIZLLL = scene;
                    }
                } else if (baseRoomFetcherNewRoomFetcher$default == null) {
                    return;
                }
                baseRoomFetcherNewRoomFetcher$default.start();
                return;
            }
            return;
        }
        InterfaceC919800Zvz taskGraphV2 = getTaskGraphV2();
        if (taskGraphV2 == null) {
            return;
        }
        taskGraphV2.LIZ(C919710Zvq.class, MapsKt__MapsKt.emptyMap());
    }
}
