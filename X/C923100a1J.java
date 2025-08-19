package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer;
import com.bytedance.android.livesdkapi.paramtransfer.produce.RoomParamsProduceManager;
import com.bytedance.android.livesdkapi.paramtransfer.utils.RoomParamTransferUtils;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONObject;

/* renamed from: X.0a1J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923100a1J {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AbstractC922670a0c abstractC922670a0c, final Object obj, String str, String str2) {
        RoomParamsProduceManager roomParamsProduceManager;
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_room_params_transfer", Boolean.TRUE)).booleanValue() && (roomParamsProduceManager = abstractC922670a0c.LJIIJ) != null) {
            roomParamsProduceManager.addRoomParamsProducers(CollectionsKt__CollectionsKt.mutableListOf(new BaseRoomParamsProducer(obj) { // from class: X.0a0C
                @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
                public final String LIZJ() {
                    return "feed_common_params";
                }

                @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
                public final Room LIZLLL() {
                    User user;
                    IRoom room;
                    Aweme aweme;
                    IRoom liveRoom;
                    Object obj2 = this.LIZ;
                    if (obj2 instanceof Room) {
                        if (!(obj2 instanceof Room)) {
                            return null;
                        }
                        return (Room) obj2;
                    }
                    if (obj2 instanceof Aweme) {
                        if (!(obj2 instanceof Aweme) || (aweme = (Aweme) obj2) == null || (liveRoom = aweme.getLiveRoom()) == null) {
                            return null;
                        }
                        return AwemeUtilsKt.toRoom(liveRoom);
                    }
                    if (!(obj2 instanceof User) || !(obj2 instanceof User) || (user = (User) obj2) == null || (room = user.getRoom()) == null) {
                        return null;
                    }
                    return AwemeUtilsKt.toRoom(room);
                }
            }, new C923110a1K(obj), new C922390a0A(obj), new C923120a1L(obj), new C923130a1M(obj), new C922380a09(obj), new C923080a1H(obj), new C923150a1O(obj), new C923140a1N(obj)));
            RoomParamTransferUtils roomParamTransferUtils = RoomParamTransferUtils.INSTANCE;
            JSONObject jSONObjectCreateJSONObject = roomParamTransferUtils.createJSONObject(str, "", null);
            if (jSONObjectCreateJSONObject != null) {
                roomParamsProduceManager.LIZ = jSONObjectCreateJSONObject;
                roomParamsProduceManager.LIZ();
            }
            JSONObject jSONObjectCreateJSONObject2 = roomParamTransferUtils.createJSONObject(str2, "", null);
            if (jSONObjectCreateJSONObject2 != null) {
                roomParamsProduceManager.LIZIZ = jSONObjectCreateJSONObject2;
                roomParamsProduceManager.LIZ();
            }
        }
    }
}
