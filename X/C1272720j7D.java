package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import org.json.JSONObject;

/* renamed from: X.0j7D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272720j7D {
    public static InterfaceC1272730j7E LIZ;

    public static void onEvent(String str, JSONObject jSONObject) {
        InterfaceC1272730j7E interfaceC1272730j7E = LIZ;
        if (interfaceC1272730j7E != null) {
            interfaceC1272730j7E.onEvent(str, jSONObject);
        }
    }

    public static void LIZ(int i, String str, String str2, Throwable th) {
        String string;
        InterfaceC1272730j7E interfaceC1272730j7E = LIZ;
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('\n');
            Throwable cause = th;
            while (true) {
                if (cause instanceof UnknownHostException) {
                    string = "";
                    break;
                }
                cause = cause.getCause();
                if (cause == null) {
                    StringWriter stringWriter = new StringWriter();
                    PrintWriter printWriter = new PrintWriter(stringWriter);
                    th.printStackTrace(printWriter);
                    printWriter.flush();
                    string = stringWriter.toString();
                    break;
                }
            }
            sb.append(string);
            str2 = StringBuilderCache.release(sb);
        }
        if (interfaceC1272730j7E != null) {
            interfaceC1272730j7E.log(i, str, str2);
        }
    }
}
