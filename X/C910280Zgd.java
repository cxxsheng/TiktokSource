package X;

import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.feature.api.IFeedFeatureManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910280Zgd implements InterfaceC911610Zim {
    public static final C910280Zgd a = new C910280Zgd();
    public static volatile ConcurrentHashMap<String, C910290Zge> b = new ConcurrentHashMap<>();
    public static final C908550Zdq c = C917970Zt2.LJIIIIZZ.getValue();

    public static void LJ() {
        for (Map.Entry<String, C910290Zge> entry : b.entrySet()) {
            boolean z = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestMap: ");
            sb.append(entry.getKey());
            sb.append(">>>");
            sb.append(entry.getValue());
            C911390ZiQ.LIZJ("LAI-PreviewWormholePredictManager", StringBuilderCache.release(sb));
        }
    }

    public final JSONObject LIZIZ() throws JSONException {
        boolean z;
        Object feature;
        IFeedFeatureManager feedFeatureManager;
        SettingKey<C908550Zdq> settingKey = C917970Zt2.LJIIIIZZ;
        ArrayList<String> arrayListLJ = settingKey.getValue().LJ();
        ArrayList<Object> arrayListLJFF = settingKey.getValue().LJFF();
        if (arrayListLJ != null && !arrayListLJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || arrayListLJFF == null || arrayListLJFF.isEmpty() || arrayListLJ.size() != arrayListLJFF.size()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < arrayListLJ.size(); i++) {
            String str = arrayListLJ.get(i);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            String str2 = str;
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (feedFeatureManager = iFeatureService.getFeedFeatureManager()) != null) {
                feature = feedFeatureManager.getFeature(str2, arrayListLJFF.get(i));
            } else {
                feature = null;
            }
            jSONObject.putOpt(str2, feature);
        }
        return jSONObject;
    }

    public final JSONObject LIZJ() throws JSONException {
        boolean z;
        JSONObject feature;
        IFeedFeatureManager feedFeatureManager;
        ArrayList<String> arrayListLJI = C917970Zt2.LJIIIIZZ.getValue().LJI();
        if (arrayListLJI != null && !arrayListLJI.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < arrayListLJI.size(); i++) {
            String str = arrayListLJI.get(i);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            String str2 = str;
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (feedFeatureManager = iFeatureService.getFeedFeatureManager()) != null) {
                feature = feedFeatureManager.getFeature(str2);
            } else {
                feature = null;
            }
            jSONObject.putOpt(str2, feature);
        }
        return jSONObject;
    }

    public final JSONObject LIZLLL(JSONObject jSONObject) throws JSONException {
        IFeedFeatureManager feedFeatureManager;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("awemeId", jSONObject.optString("cur_aweme_id")).putOpt("type", "cloud");
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (feedFeatureManager = iFeatureService.getFeedFeatureManager()) != null) {
            return feedFeatureManager.LIZ("feed_aweme", "aweme_features", jSONObject2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(JSONObject jSONObject) throws JSONException {
        WeakReference weakReference;
        Room room;
        synchronized (this) {
            jSONObject.putOpt("live_ai_preview_wormhole_ab_params", C599802Fl.LIZIZ(C917970Zt2.LJIIIIZZ.getValue().LIZLLL()));
            Object objOpt = jSONObject.opt("weak_room");
            JSONObject jSONObjectLIZLLL = null;
            if ((objOpt instanceof WeakReference) && (weakReference = (WeakReference) objOpt) != null && (room = (Room) weakReference.get()) != null) {
                jSONObject.remove("weak_room");
                jSONObjectLIZLLL = FeatureUtils.LIZLLL(room);
            }
            jSONObject.putOpt("room_params", jSONObjectLIZLLL);
            jSONObject.putOpt("user_params", FeatureUtils.LJ());
            jSONObject.putOpt("aweme_feature_center", LIZIZ());
            jSONObject.putOpt("aweme_group_feature_center", LIZJ());
            jSONObject.putOpt("aweme_cloud_score", LIZLLL(jSONObject));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        jSONObject.putOpt("start_predict_timestamp", Long.valueOf(jCurrentTimeMillis));
        AbstractC911030Zhq abstractC911030Zhq = new AbstractC911030Zhq(String.valueOf(jCurrentTimeMillis), jSONObject, this) { // from class: X.0Zge
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(token, this, "client_predict_preview_wormhole", jSONObject);
                Intrinsics.checkNotNullParameter(token, "token");
                Intrinsics.checkNotNullParameter(jSONObject, "params");
                Intrinsics.checkNotNullParameter(this, "callback");
            }
        };
        String strOptString = jSONObject.optString("enter_from_merge");
        if (strOptString == null) {
            strOptString = "";
        }
        b.put(strOptString, abstractC911030Zhq);
        LJ();
        AlgorithmServiceRegistry.LIZ(abstractC911030Zhq);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    @Override // X.InterfaceC911610Zim
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.ai.api.InferResponse r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C910280Zgd.LIZ(com.bytedance.android.live.ai.api.InferResponse):void");
    }
}
