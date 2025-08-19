package X;

import android.os.Bundle;

/* renamed from: X.0VKN, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VKN extends AbstractC799650VIi {
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII = "opensdk";
    public int LJIIIIZZ = -1;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;

    public C0VKN() {
    }

    public C0VKN(Bundle bundle) {
        LIZ(bundle);
    }

    public void LIZ(Bundle bundle) {
        this.LIZIZ = bundle.getString("_bytedance_params_type_caller_package");
        this.LIZJ = bundle.getString("__bytedance_base_caller_version");
        this.LIZ = bundle.getBundle("_bytedance_params_extra");
        this.LIZLLL = bundle.getString("_bytedance_params_from_entry");
        this.LJ = bundle.getString("_bytedance_params_state");
        this.LJI = bundle.getString("_bytedance_params_client_key");
        this.LJFF = bundle.getString("_bytedance_params_redirect_uri");
        this.LJIIIZ = bundle.getString("_bytedance_params_scope");
        this.LJIIJ = bundle.getString("_bytedance_params_optional_scope0");
        this.LJIIJJI = bundle.getString("_bytedance_params_optional_scope1");
        this.LJIIIIZZ = bundle.getInt("wap_requested_orientation", -1);
        this.LJII = bundle.getString("wap_to_native_from_tag", "opensdk");
    }

    public void LIZIZ(Bundle bundle) {
        bundle.putInt("_bytedance_params_type", 1);
        bundle.putBundle("_bytedance_params_extra", this.LIZ);
        bundle.putString("_bytedance_params_from_entry", this.LIZLLL);
        bundle.putString("_bytedance_params_state", this.LJ);
        bundle.putString("_bytedance_params_client_key", this.LJI);
        bundle.putString("_bytedance_params_redirect_uri", this.LJFF);
        bundle.putString("_bytedance_params_scope", this.LJIIIZ);
        bundle.putString("_bytedance_params_optional_scope0", this.LJIIJ);
        bundle.putString("_bytedance_params_optional_scope1", this.LJIIJJI);
        bundle.putInt("wap_requested_orientation", this.LJIIIIZZ);
        bundle.putString("wap_to_native_from_tag", this.LJII);
    }
}
