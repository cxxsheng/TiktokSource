package com.bytedance.android.live.feature.api;

import X.InterfaceC911040Zhr;
import X.InterfaceC912590ZkM;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.impl.FeatureService")
/* loaded from: classes52.dex */
public interface IFeatureService extends IService {
    boolean featureServiceHaveInit();

    InterfaceC912590ZkM getFeatureManager();

    IFeedFeatureManager getFeedFeatureManager();

    InterfaceC911040Zhr getLivePortraitCenterService();

    String getRealtimeSequenceJson(int i, JSONObject jSONObject);

    String getSkipSequenceJson();

    WeakReference<IRoom> getWeakRoom();

    void handleRoom(IRoom iRoom);

    void init(boolean z, Function0<? extends ILiveLogger> function0);

    void onDetailModelStartRoom(Bundle bundle, long j);

    void onDetailModelStopRoom(Bundle bundle, long j);

    void onLivePlayActivityCreate(Bundle bundle, long j);

    void onLivePlayActivityDestroy(Bundle bundle, long j);

    void onLiveRoomFragmentCreate(Bundle bundle);

    void onLiveRoomFragmentDestroy();

    void onPreviewVHNotShow();

    void onPreviewVHShow(IRoom iRoom);

    void saveUnreadRoomFeature(IRoom iRoom, int i);

    void setByteLinkListener(Object obj);

    void setFeatureImListener(Object obj);

    void unifyHandleRoom(IRoom iRoom);

    public static final class DefaultImpls {
        public static /* synthetic */ String getRealtimeSequenceJson$default(IFeatureService iFeatureService, int i, JSONObject jSONObject, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 1) != 0) {
                    i = 1;
                }
                if ((i2 & 2) != 0) {
                    jSONObject = null;
                }
                return iFeatureService.getRealtimeSequenceJson(i, jSONObject);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRealtimeSequenceJson");
        }
    }
}
