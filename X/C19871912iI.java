package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.12iI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19871912iI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String type, String str) throws JSONException {
        String str2;
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != 110986) {
            if (iHashCode != 3321850) {
                if (iHashCode != 110541305 || !type.equals("token") || BtmSDK.INSTANCE.removeSearchTokenC()) {
                    return;
                } else {
                    str2 = "clipboard_token";
                }
            } else if (!type.equals("link") || BtmSDK.INSTANCE.removeSearchTokenC()) {
                return;
            } else {
                str2 = "clipboard_link";
            }
        } else if (type.equals("pic")) {
            str2 = "qr_code";
        } else {
            return;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StartNodeInfo startNodeInfo = new StartNodeInfo();
        startNodeInfo.setType(str2);
        if (str != null) {
            startNodeInfo.getExtraInfo().putOpt("schema", str);
        }
        btmSDK.externalEvoke(startNodeInfo);
    }
}
