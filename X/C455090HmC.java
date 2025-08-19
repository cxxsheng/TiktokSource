package X;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0HmC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455090HmC {
    public static InterfaceC455100HmD LIZ;

    public static void onEvent(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (LIZ == null) {
            LIZ = (InterfaceC455100HmD) C455610Hn2.LIZ(InterfaceC455100HmD.class);
        }
        InterfaceC455100HmD interfaceC455100HmD = LIZ;
        if (interfaceC455100HmD != null) {
            interfaceC455100HmD.onEvent(str, jSONObject);
        }
    }

    public static void LIZ(String str, String str2) {
        if (LIZ == null) {
            LIZ = (InterfaceC455100HmD) C455610Hn2.LIZ(InterfaceC455100HmD.class);
        }
        InterfaceC455100HmD interfaceC455100HmD = LIZ;
        if (interfaceC455100HmD != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("#");
            sb.append(str2);
            StringBuilderCache.release(sb);
            interfaceC455100HmD.LIZJ();
        }
    }

    public static void LIZIZ(String str, String str2) {
        if (LIZ == null) {
            LIZ = (InterfaceC455100HmD) C455610Hn2.LIZ(InterfaceC455100HmD.class);
        }
        InterfaceC455100HmD interfaceC455100HmD = LIZ;
        if (interfaceC455100HmD != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("#");
            sb.append(str2);
            StringBuilderCache.release(sb);
            interfaceC455100HmD.LIZJ();
        }
    }

    public static void LIZJ(String str, String str2, Throwable th) {
        if (LIZ == null) {
            LIZ = (InterfaceC455100HmD) C455610Hn2.LIZ(InterfaceC455100HmD.class);
        }
        InterfaceC455100HmD interfaceC455100HmD = LIZ;
        if (interfaceC455100HmD != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("#");
            sb.append(str2);
            sb.append("#");
            sb.append(Log.getStackTraceString(th));
            StringBuilderCache.release(sb);
            interfaceC455100HmD.LIZJ();
        }
    }
}
