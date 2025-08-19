package X;

import android.app.NotificationChannel;
import android.os.Build;
import android.os.Parcel;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449070HcU extends BaseJson {
    public static Map LJJI(String str) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String str2 = (String) jSONObject.get(next);
                C449090HcW c449090HcW = new C449090HcW();
                byte[] bArrDecode = Base64.decode(str2, 0);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
                parcelObtain.setDataPosition(0);
                if (Build.VERSION.SDK_INT >= 26) {
                    c449090HcW.LIZ = (NotificationChannel) NotificationChannel.CREATOR.createFromParcel(parcelObtain);
                }
                map.put(next, c449090HcW);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.com.NotificationChannelListConverter", "t", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return map;
    }

    public final String LJJ(Map<String, C449090HcW> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, C449090HcW> entry : map.entrySet()) {
            String key = entry.getKey();
            C449090HcW value = entry.getValue();
            value.getClass();
            Parcel parcelObtain = Parcel.obtain();
            value.LIZ.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            add(jSONObject, key, Base64.encodeToString(bArrMarshall, 0));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
