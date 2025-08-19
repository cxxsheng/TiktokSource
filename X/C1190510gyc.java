package X;

import Y.AContinuationS674S0100000_26;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0gyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190510gyc {
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0grs] */
    public static void LIZ(byte[] bArr, Map map, final HashMap map2) {
        String str;
        String str2;
        String str3;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C1194840h5b c1194840h5b = new C1194840h5b();
        if (bArr != null) {
            c1194840h5b.LJJJJLL(new TypedByteArray("image/jpeg", bArr, "image"));
        }
        Object obj = map.get("count");
        if (obj == null) {
            obj = 6;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        c1194840h5b.LJIILL(((Integer) obj).intValue());
        Object obj2 = map.get("cursor");
        if (obj2 == null) {
            obj2 = 0;
        }
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
        c1194840h5b.LJJIZ(((Integer) obj2).intValue());
        Object obj3 = map.get("enter_from");
        String str4 = null;
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        c1194840h5b.LJIJ(str);
        Object obj4 = map.get("enter_from_second");
        if (!(obj4 instanceof String)) {
            obj4 = null;
        }
        c1194840h5b.LJIILIIL.setValue(c1194840h5b, C1194840h5b.LJJIZ[10], obj4);
        Object obj5 = map.get("need_chunk");
        if (obj5 == null) {
            obj5 = 0;
        }
        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
        c1194840h5b.LJJJLIIL(((Integer) obj5).intValue());
        Object obj6 = map.get("search_source");
        if (obj6 instanceof String) {
            str2 = (String) obj6;
        } else {
            str2 = null;
        }
        c1194840h5b.LJJIJIIJI(str2);
        Object obj7 = map.get("search_channel");
        if (obj7 instanceof String) {
            str3 = (String) obj7;
        } else {
            str3 = null;
        }
        c1194840h5b.LJJIIZ(str3);
        if (map.containsKey(Scene.SCENE_SERVICE)) {
            Object obj8 = map.get(Scene.SCENE_SERVICE);
            if (obj8 == null) {
                obj8 = "";
            }
            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.String");
            if (Intrinsics.areEqual(obj8, "live_screen_shot_share_dialog")) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("ecom_search_recommend", ProfileManager.VERSION);
                    c1194840h5b.LJJJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ut.vis9", "rea1re", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } else {
            Object obj9 = map.get(MiPushMessage.KEY_EXTRA);
            if (obj9 instanceof String) {
                str4 = (String) obj9;
            }
            c1194840h5b.LJJJJLI(str4);
        }
        ChunkDataObserver<C1194880h5f> chunkDataObserver = new ChunkDataObserver<C1194880h5f>(new ChunkDataObserver<C1194880h5f>() { // from class: X.0grs
            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onComplete() {
                if (!booleanRef.element) {
                    map2.clear();
                }
            }

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onFailed(Throwable th) {
                booleanRef.element = true;
                map2.clear();
            }

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onNext(C1194880h5f c1194880h5f) {
                CopyOnWriteArrayList<BusinessDataItem> businessData;
                C1194880h5f c1194880h5f2 = c1194880h5f;
                if (c1194880h5f2 != null && (businessData = c1194880h5f2.getBusinessData()) != null) {
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    HashMap<String, Object> map3 = map2;
                    HashMap map4 = new HashMap();
                    map4.put("business_data", GsonProtectorUtils.toJson(GsonUtil.getGson(), businessData));
                    JsonObject businessConfigJson = c1194880h5f2.getBusinessConfigJson();
                    if (businessConfigJson != null) {
                        map4.put("business_config", businessConfigJson.toString());
                    }
                    booleanRef2.element = true;
                    map3.putAll(map4);
                }
            }
        }) { // from class: X.0gyd
            public final ChunkDataObserver<C1194880h5f> LIZ;

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onComplete() {
                this.LIZ.onComplete();
            }

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onFailed(Throwable th) {
                this.LIZ.onFailed(th);
            }

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onNext(C1194880h5f c1194880h5f) {
                this.LIZ.onNext(c1194880h5f);
            }

            {
                Intrinsics.checkNotNullParameter(vm, "vm");
                this.LIZ = vm;
            }
        };
        new C1194850h5c();
        C1194850h5c.LIZ(c1194840h5b).continueWithTask(new AContinuationS674S0100000_26(chunkDataObserver, 16)).waitForCompletion();
    }
}
