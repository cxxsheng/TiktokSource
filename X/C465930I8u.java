package X;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.base.Oaid;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465930I8u {
    public static final String[] LIZ;

    static {
        String[] strArr = {"mc", "build_serial", "aliyun_uuid", "udid", "serial_number", "sim_serial_number"};
        String[] strArr2 = AppLog.BASE_HEADER_KEYS;
        String[] strArr3 = new String[strArr2.length + 6];
        LIZ = strArr3;
        System.arraycopy(strArr2, 0, strArr3, 0, strArr2.length);
        System.arraycopy(strArr, 0, strArr3, strArr2.length, strArr.length);
    }

    public static void LIZ(Context context, JSONObject jSONObject) throws JSONException {
        String oaidId = Oaid.instance(context).getOaidId();
        if (!TextUtils.isEmpty(oaidId)) {
            jSONObject.put("oaid", oaidId);
        }
    }
}
