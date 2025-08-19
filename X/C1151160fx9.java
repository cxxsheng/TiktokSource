package X;

import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.ug.sdk.luckycat.impl.storage.ContainerLocalStorage;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import org.json.JSONObject;

/* renamed from: X.0fx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151160fx9 extends AbstractC1151130fx6 {
    public final String a = "luckycatSetStorageItem";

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
        String strOptString2 = XCollectionsKt.optString(xReadableMap, "data", "");
        double dAsDouble = -1;
        int i = C1151070fx0.LIZ;
        if (xReadableMap.hasKey("expire_time")) {
            XDynamic xDynamic = xReadableMap.get("expire_time");
            if (xDynamic.getType() == XReadableType.Int) {
                dAsDouble = xDynamic.asInt();
            } else if (xDynamic.getType() == XReadableType.Number) {
                dAsDouble = xDynamic.asDouble();
            }
        }
        ContainerLocalStorage.LIZ().LIZLLL((long) dAsDouble, strOptString2, strOptString);
        c1151110fx4.LIZ(1, new JSONObject(), "");
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.LJJJJJL(strOptString, strOptString2);
        }
    }
}
