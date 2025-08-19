package X;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.scene.Scene;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06oC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1760506oC extends BaseStatefulMethod<JSONObject, Object> {
    public static final WeakHashMap<Context, Pair<String, String>> a = new WeakHashMap<>();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        boolean z;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("room_id");
        if (strOptString != null && strOptString.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            finishWithFailure();
            ALogger.e("DetainmentMethod", "id should`nt be null ");
        }
        int iOptInt = params.optInt("action");
        String strOptString2 = params.optString(Scene.SCENE_SERVICE);
        if (strOptString2 == null || strOptString2.length() == 0) {
            finishWithFailure();
            ALogger.e("DetainmentMethod", "scene should`nt be null");
        }
        if (iOptInt != 0) {
            if (iOptInt == 1) {
                a.remove(context.getContext());
            }
        } else {
            a.put(context.getContext(), new Pair<>(strOptString, strOptString2));
        }
        finishWithSuccess();
    }
}
