package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import org.json.JSONObject;

/* renamed from: X.12RT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RT implements C12DW {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ JSONObject LIZIZ;

    public C12RT(boolean z, JSONObject jSONObject) {
        this.LIZ = z;
        this.LIZIZ = jSONObject;
    }

    @Override // X.C12DW
    public final void onSendResult(boolean z, int i, String str, String str2) {
        if (this.LIZ) {
            return;
        }
        if (z) {
            if (C12TL.LIZJ()) {
                WorldTechMonitor.monitorVBridge(1, "Send", "Unity", null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZIZ));
            }
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("message", str);
            jSONObject.put("seq", str2);
            WorldTechMonitor.monitorVBridge(0, "Send", "Unity", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LIZIZ));
        }
    }
}
