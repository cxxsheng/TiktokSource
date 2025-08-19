package X;

import android.content.Context;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ynk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889210Ynk implements C0YAL {
    public final Context LIZ;
    public InterfaceC872790Y5q LIZIZ;

    public C889210Ynk(Context context) {
        this.LIZ = context;
    }

    @Override // X.C0YAL
    public final void LIZIZ(Object obj) {
        InterfaceC872790Y5q interfaceC872790Y5q;
        if (obj instanceof InterfaceC872790Y5q) {
            interfaceC872790Y5q = (InterfaceC872790Y5q) obj;
        } else {
            interfaceC872790Y5q = null;
        }
        this.LIZIZ = interfaceC872790Y5q;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // X.C0YAL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC1170040gRb r15, com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r16, final java.lang.Object r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C889210Ynk.LIZ(X.0gRb, com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch, java.lang.Object):void");
    }

    public static void LIZJ(InterfaceC1170040gRb interfaceC1170040gRb, String str, String str2, String str3, JSONObject jSONObject) throws JSONException {
        if (interfaceC1170040gRb != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("aweme_id", str);
            jSONObject2.put("action", str2);
            jSONObject2.put("source", str3);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            interfaceC1170040gRb.sendEvent("searchCardStatusChange", jSONObject2);
        }
    }
}
