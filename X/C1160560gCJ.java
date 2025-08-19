package X;

import org.json.JSONObject;

/* renamed from: X.0gCJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160560gCJ {
    public InterfaceC1160770gCe LIZ;
    public InterfaceC1160850gCm LIZIZ;

    public void onAppLogEvent(String str, JSONObject jSONObject) {
        InterfaceC1160770gCe interfaceC1160770gCe = this.LIZ;
        if (interfaceC1160770gCe != null) {
            interfaceC1160770gCe.onAppLogEvent(str, jSONObject);
        }
    }

    public void onALogEvent(int i, String str, String str2) {
        InterfaceC1160770gCe interfaceC1160770gCe = this.LIZ;
        if (interfaceC1160770gCe != null) {
            interfaceC1160770gCe.onALogEvent(i, str, str2);
        }
    }
}
