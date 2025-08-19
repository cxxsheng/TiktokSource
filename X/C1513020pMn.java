package X;

import android.text.TextUtils;
import com.bytedance.ies.android.base.runtime.depend.IAdThirdTrackerDepend;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0pMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513020pMn extends AbstractC1513880pOB {
    public final String b = "sendThirdTrack";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(xReadableMap, "track_url_list", null);
        if (xReadableArrayOptArray != null && xReadableArrayOptArray.size() > 0) {
            String strOptString = XCollectionsKt.optString(xReadableMap, "track_label", "");
            String strOptString2 = XCollectionsKt.optString(xReadableMap, "creative_id", "");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                ArrayList arrayList = new ArrayList();
                int size = xReadableArrayOptArray.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(xReadableArrayOptArray.getString(i));
                }
                String strOptString3 = XCollectionsKt.optString(xReadableMap, "log_extra", "");
                IAdThirdTrackerDepend iAdThirdTrackerDepend = C1544500qBZ.LJI;
                if (iAdThirdTrackerDepend != null) {
                    iAdThirdTrackerDepend.track(strOptString, arrayList, StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString2), strOptString3, null);
                }
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
                return;
            }
            XCoreBridgeMethod.onFailure$default(this, callback, -3, "empty trackLabel or creativeId", null, 8, null);
            return;
        }
        XCoreBridgeMethod.onFailure$default(this, callback, -3, "empty track_url_list", null, 8, null);
    }
}
