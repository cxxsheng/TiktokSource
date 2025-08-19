package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C39, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C39 {
    public final List<String> LIZ;
    public final C1C36 LIZIZ;

    public abstract String LIZ(String str);

    public String LIZLLL(Map<String, ? extends Object> map) {
        throw new IllegalAccessError("MODE_SYNC but invokeSync no impl");
    }

    public C1C39(List<String> list, C1C36 c1c36) {
        this.LIZ = list;
        this.LIZIZ = c1c36;
    }

    public void LIZJ(Map<String, ? extends Object> map, InterfaceC1809530x52 interfaceC1809530x52) {
        throw new IllegalAccessError("MODE_ASYNC but invokeAsync no impl");
    }

    public static void LJ(String str, JSONObject jSONObject) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(":ok");
        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
    }

    public static void LIZIZ(int i, String str, String str2, JSONObject jSONObject) throws JSONException {
        if (str2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(":fail");
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(":fail ");
            sb2.append(str2);
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb2));
        }
        if (i != 0) {
            jSONObject.put("errNo", i);
        }
    }
}
