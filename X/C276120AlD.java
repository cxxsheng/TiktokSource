package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer;
import com.bytedance.android.livesdkapi.paramtransfer.model.RoomBundleParams;
import com.bytedance.android.livesdkapi.paramtransfer.utils.RoomParamTransferUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0AlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C276120AlD extends BaseRoomParamsConsumer {
    public static boolean LIZIZ(String str) {
        if (str.length() > 0 && !Intrinsics.areEqual(str, "{}")) {
            return true;
        }
        return false;
    }

    public final void LIZ(Bundle bundle, String str, String str2) throws JSONException {
        JSONObject jSONObjectCreateJSONObject;
        if (str != null && str.length() != 0) {
            bundle.putString(getBundleKey(), str2);
            return;
        }
        RoomParamTransferUtils roomParamTransferUtils = RoomParamTransferUtils.INSTANCE;
        JSONObject jSONObjectCreateJSONObject2 = roomParamTransferUtils.createJSONObject(str, "", null);
        if (jSONObjectCreateJSONObject2 == null || (jSONObjectCreateJSONObject = roomParamTransferUtils.createJSONObject(str2, "", null)) == null) {
            return;
        }
        Iterator<String> itKeys = jSONObjectCreateJSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObjectCreateJSONObject2.put(next, jSONObjectCreateJSONObject.opt(next));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectCreateJSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (LIZIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            bundle.putString(getBundleKey(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.consume.BaseRoomParamsConsumer, com.bytedance.android.livesdkapi.paramtransfer.consume.IRoomParamsConsumer
    public void consume(RoomBundleParams roomBundleParams, RoomParamsConsumeStage stage, Bundle bundle, Map<String, String> map) throws JSONException {
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (roomBundleParams == null || bundle == null) {
            return;
        }
        int i = C276070Al8.LIZ[stage.ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        String commonParam = getCommonParam(roomBundleParams);
        if (commonParam != null && LIZIZ(commonParam)) {
            LIZ(bundle, bundle.getString(getBundleKey()), commonParam);
        }
        String clickParam = getClickParam(roomBundleParams);
        if (clickParam != null && LIZIZ(clickParam)) {
            LIZ(bundle, bundle.getString(getBundleKey()), clickParam);
        }
        String firstShowParam = getFirstShowParam(roomBundleParams);
        if (firstShowParam == null || !LIZIZ(firstShowParam)) {
            return;
        }
        LIZ(bundle, bundle.getString(getBundleKey()), firstShowParam);
    }
}
