package X;

import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I98, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I98 extends AbstractC453210HjA {
    public final C466050I9g LJ;
    public final C0IBU LJFF;

    @Override // X.AbstractC453210HjA
    public final void LIZIZ(JSONObject jSONObject) {
        jSONObject.remove("bd_did");
        jSONObject.remove("install_id");
        jSONObject.remove("ssid");
        jSONObject.remove("device_id");
        jSONObject.remove("klink_edi");
        jSONObject.remove("klink_eii");
    }

    @Override // X.AbstractC453210HjA
    public final boolean LIZ(JSONObject jSONObject) throws JSONException {
        SharedPreferences sharedPreferencesLIZ = this.LJFF.LIZ(this.LJ);
        String deviceId = ((C0I99) C465940I8v.LIZ(C0I99.class, String.valueOf(this.LJ.LIZ))).getDeviceId();
        String string = sharedPreferencesLIZ.getString("bd_did", null);
        String string2 = sharedPreferencesLIZ.getString("install_id", null);
        String string3 = sharedPreferencesLIZ.getString("ssid", null);
        String string4 = sharedPreferencesLIZ.getString("klink_edi", null);
        String string5 = sharedPreferencesLIZ.getString("klink_eii", null);
        String string6 = sharedPreferencesLIZ.getString("klink_egdi", null);
        C440250H8a.LJIIIIZZ("install_id", string2, jSONObject);
        C440250H8a.LJIIIIZZ("device_id", deviceId, jSONObject);
        C440250H8a.LJIIIIZZ("ssid", string3, jSONObject);
        C440250H8a.LJIIIIZZ("bd_did", string, jSONObject);
        C440250H8a.LJIIIIZZ("klink_edi", string4, jSONObject);
        C440250H8a.LJIIIIZZ("klink_eii", string5, jSONObject);
        C440250H8a.LJIIIIZZ("klink_egdi", string6, jSONObject);
        return true;
    }

    public C0I98(C466050I9g c466050I9g, C0IBU c0ibu) {
        this.LJ = c466050I9g;
        this.LJFF = c0ibu;
    }
}
