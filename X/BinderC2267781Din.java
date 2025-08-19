package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Din, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class BinderC2267781Din extends AbstractBinderC2267751Dik {
    public final /* synthetic */ C2267801Dip b;

    public BinderC2267781Din(C2267801Dip c2267801Dip) {
        this.b = c2267801Dip;
    }

    @Override // X.AbstractBinderC2267751Dik, X.InterfaceC2267171Dho
    public void onEvent(String str, String str2) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = null;
        }
        C1784050wPw.LIZ("ByteBench AppLogCenternot json");
        C1791950wcg.onEvent(str, jSONObject);
    }

    @Override // X.InterfaceC2267171Dho
    public final void onInfo(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("info: ");
        sb.append(i);
        sb.append(",msg: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("ByteBenchServiceManager");
        InterfaceC2267821Dir interfaceC2267821Dir = this.b.LJ;
        if (interfaceC2267821Dir != null) {
            ((C2267881Dix) interfaceC2267821Dir).LIZIZ(i, str);
        }
    }

    @Override // X.InterfaceC2267171Dho
    public final void onError(int i, int i2, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(i);
        sb.append(",ret: ");
        sb.append(i2);
        sb.append(",msg: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("ByteBenchServiceManager");
        InterfaceC2267821Dir interfaceC2267821Dir = this.b.LJ;
        if (interfaceC2267821Dir != null) {
            ((C2267881Dix) interfaceC2267821Dir).LIZ(i, i2, str);
        }
    }
}
