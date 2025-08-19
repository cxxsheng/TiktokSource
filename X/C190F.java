package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.190F, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C190F {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InterfaceC877700YOn interfaceC877700YOn, Integer num, Integer num2, int i) throws JSONException {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if (interfaceC877700YOn != null) {
            JSONObject jSONObject = new JSONObject();
            if (num != null) {
                jSONObject.put("bottom_margin", num.intValue());
            }
            if (num2 != null) {
                jSONObject.put("width", num2.intValue());
            }
            interfaceC877700YOn.sendEvent("mannor.onViewParams", jSONObject);
        }
    }

    public static void LIZ(InterfaceC877700YOn interfaceC877700YOn, String downloadStatus, String str, String str2, String str3, int i) throws JSONException {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        if (interfaceC877700YOn != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("download_status", downloadStatus);
            if (str != null) {
                jSONObject.put("text", str);
            }
            if (str2 != null) {
                jSONObject.put("percent", str2);
            }
            if (str3 != null) {
                jSONObject.put("size", str3);
            }
            interfaceC877700YOn.sendEvent("mannor.onDownloadStatus", jSONObject);
        }
    }
}
