package X;

import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zgt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC910440Zgt implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;

    public RunnableC910440Zgt(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        InterfaceC912590ZkM featureManager;
        long roomId;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (this.a.length() == 0) {
            this.a.put("predict_action", 2);
            JSONObject jSONObject = this.a;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                roomId = value.getRoomId();
            } else {
                roomId = -1;
            }
            jSONObject.put("room_id", roomId);
        }
        this.a.putOpt("user_params", FeatureUtils.LJ());
        this.a.putOpt("room_params", FeatureUtils.LIZLLL(null));
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            JSONObject jSONObject2 = this.a;
            jSONObject2.putOpt("drawer_preload_count", featureManager.getFeature("drawer_preload_count", 0));
            jSONObject2.putOpt("drawer_preload_time", featureManager.getFeature("drawer_preload_time", 0L));
            jSONObject2.putOpt("drawer_preload_count_app", featureManager.getFeature("drawer_preload_count_app", 0));
            jSONObject2.putOpt("drawer_preload_time_app", featureManager.getFeature("drawer_preload_time_app", 0L));
        }
        Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
        AlgorithmServiceRegistry.LIZ(new C910450Zgu(String.valueOf(System.currentTimeMillis()), this.a, C910420Zgr.a));
    }
}
