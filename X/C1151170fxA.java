package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.storage.ContainerLocalStorage;
import org.json.JSONObject;

/* renamed from: X.0fxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151170fxA extends AbstractC1151130fx6 {
    public final String a = "luckycatGetStorageItem";

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // X.AbstractC1151130fx6
    public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
        String strOptString = XCollectionsKt.optString(xReadableMap, "key", "");
        if (TextUtils.isEmpty(strOptString)) {
            c1151110fx4.LIZ(-1, new JSONObject(), "msg_is_null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("data", ContainerLocalStorage.LIZ().LIZIZ(strOptString));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.LuckyCatStorageXBridgeKt", "gsto2", "java/lang/Throwable", ProfileManager.VERSION);
        }
        c1151110fx4.LIZ(1, jSONObject, "");
    }
}
