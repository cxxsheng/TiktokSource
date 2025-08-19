package X;

import org.json.JSONObject;

/* renamed from: X.0g9L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158720g9L {
    public InterfaceC1160260gBp LIZ;
    public InterfaceC1159530gAe LIZIZ;
    public InterfaceC1160250gBo LIZJ;

    public void onAppLogEvent(String str, JSONObject jSONObject) {
        InterfaceC1159530gAe interfaceC1159530gAe = this.LIZIZ;
        if (interfaceC1159530gAe != null) {
            interfaceC1159530gAe.onAppLogEvent(str, jSONObject);
        }
    }

    public void onALogEvent(int i, String str, String str2) {
        InterfaceC1159530gAe interfaceC1159530gAe = this.LIZIZ;
        if (interfaceC1159530gAe != null) {
            interfaceC1159530gAe.onALogEvent(i, str, str2);
        }
    }
}
