package X;

import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18vc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21483318vc implements IJsBridgeMethod {
    public final InterfaceC21483218vb LIZ;

    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final String getName() {
        return "initRewardAdLivePendant";
    }

    public C21483318vc(InterfaceC21483218vb paramsFactory) {
        Intrinsics.checkNotNullParameter(paramsFactory, "paramsFactory");
        this.LIZ = paramsFactory;
    }

    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final void handle(JSONObject jSONObject, IJsBridge jsBridge) {
        String strOptString;
        boolean z;
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        if (jSONObject != null) {
            strOptString = jSONObject.optString("roomId");
        } else {
            strOptString = null;
        }
        C21483418vd c21483418vdCreate = this.LIZ.create(strOptString);
        String str = c21483418vdCreate.LIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            JSONObject jSONObject2 = new JSONObject();
            ExtensionsKt.safePut(jSONObject2, "code", 1);
            JSONObject jSONObject3 = new JSONObject();
            ExtensionsKt.safePut(jSONObject3, "isSuccess", Boolean.valueOf(c21483418vdCreate.LIZ));
            ExtensionsKt.safePut(jSONObject3, "inspireTime", c21483418vdCreate.LIZJ);
            ExtensionsKt.safePut(jSONObject3, "watchedTime", c21483418vdCreate.LIZLLL);
            ExtensionsKt.safePut(jSONObject3, "remainTime", c21483418vdCreate.LJ);
            ExtensionsKt.safePut(jSONObject3, "componentUrl", c21483418vdCreate.LIZIZ);
            ExtensionsKt.safePut(jSONObject2, "data", jSONObject3);
            jsBridge.invokeJsCallback(jSONObject2);
            return;
        }
        JSONObject jSONObject4 = new JSONObject();
        ExtensionsKt.safePut(jSONObject4, "code", 0);
        jsBridge.invokeJsCallback(jSONObject4);
    }
}
