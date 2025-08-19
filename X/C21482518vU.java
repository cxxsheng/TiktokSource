package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18vU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21482518vU implements IJsBridgeMethod {
    public final InterfaceC21483918vi LIZ;
    public final Integer LIZIZ;
    public boolean LIZJ;

    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final String getName() {
        return "notifyRewardAdLivePendantProgress";
    }

    public C21482518vU(InterfaceC21483918vi interfaceC21483918vi, Integer num) {
        this.LIZ = interfaceC21483918vi;
        this.LIZIZ = num;
    }

    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final void handle(JSONObject jSONObject, IJsBridge jsBridge) {
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyLiveRewardedAdStatus: ");
        sb.append(jSONObject);
        StringBuilderCache.release(sb);
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("roomId");
            long jOptLong = jSONObject.optLong("watchedTime");
            long jOptLong2 = jSONObject.optLong("inspireTime");
            if (jOptLong > 0 && jOptLong2 > 0) {
                InterfaceC21483918vi interfaceC21483918vi = this.LIZ;
                if (interfaceC21483918vi != null) {
                    interfaceC21483918vi.LIZ(jOptLong, jOptLong2, strOptString);
                }
                JSONObject jSONObject2 = new JSONObject();
                ExtensionsKt.safePut(jSONObject2, "code", 1);
                jsBridge.invokeJsCallback(jSONObject2);
                if (jOptLong >= jOptLong2 && !this.LIZJ) {
                    this.LIZJ = true;
                    JSONObject jSONObject3 = new JSONObject();
                    ExtensionsKt.safePut(jSONObject3, "status", 2);
                    Integer num = this.LIZIZ;
                    if (num == null || num.intValue() <= 0) {
                        num = null;
                    }
                    ExtensionsKt.safePut(jSONObject3, "rewardNum", num);
                    jsBridge.sendJsEvent("onRewardAdLivePendantStatusUpdate", jSONObject3);
                    return;
                }
                return;
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        ExtensionsKt.safePut(jSONObject4, "code", 0);
        jsBridge.invokeJsCallback(jSONObject4);
    }
}
