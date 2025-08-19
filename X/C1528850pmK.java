package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528850pmK {
    public static final C1528830pmI LIZ(InputStream inputStream) throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        JSONArray jSONArrayOptJSONArray = null;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                JSONObject jSONObject = new JSONObject(text);
                String groupVersion = jSONObject.optString("version", "");
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("android");
                if (jSONObjectOptJSONObject2 != null) {
                    jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("card_list");
                }
                HashMap map = new HashMap();
                boolean z = false;
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    int i = 0;
                    while (i < length) {
                        if (jSONArrayOptJSONArray != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i)) != null) {
                            String cardVersion = jSONObjectOptJSONObject.optString("card_version", "");
                            String id = jSONObjectOptJSONObject.optString("card_id", "");
                            String path = jSONObjectOptJSONObject.optString("card_template_path", "");
                            jSONObjectOptJSONObject.optString("desc");
                            jSONObjectOptJSONObject.optBoolean("fetch_res", z);
                            ArrayList arrayList = new ArrayList();
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("res_http_prefix");
                            if (jSONArrayOptJSONArray2 != null) {
                                int length2 = jSONArrayOptJSONArray2.length();
                                for (int i2 = 0; i2 < length2; i2++) {
                                    String strOptString = jSONArrayOptJSONArray2.optString(i2);
                                    if (strOptString != null) {
                                        arrayList.add(strOptString);
                                    }
                                }
                            }
                            jSONObjectOptJSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                            Intrinsics.checkNotNullExpressionValue(id, "id");
                            Intrinsics.checkNotNullExpressionValue(cardVersion, "cardVersion");
                            Intrinsics.checkNotNullExpressionValue(path, "path");
                            map.put(id, new C1528840pmJ(cardVersion, id, path, arrayList));
                        }
                        i++;
                        z = false;
                    }
                }
                Intrinsics.checkNotNullExpressionValue(groupVersion, "groupVersion");
                return new C1528830pmI(groupVersion, map);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.ki.ngl.com8.gro23", "reagrcon", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ki.ngl.com8.gro23", "reagrcon", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
