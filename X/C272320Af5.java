package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;

/* renamed from: X.0Af5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272320Af5 implements InterfaceC272660Afd {
    public C776440URb a;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC272660Afd
    public final C078C LLJLIL() {
        return this.a;
    }

    @Override // X.InterfaceC272660Afd
    public final boolean S71(String str) {
        String str2;
        C776440URb c776440URb = this.a;
        if (c776440URb != null && (str2 = c776440URb.LIZ) != null && str != null && TextUtils.equals(str2, str)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC272660Afd
    public final boolean c81(EXTERNAL_CONFIG_TYPE external_config_type, String str) {
        C776440URb c776440URb = this.a;
        if (c776440URb == null) {
            return true;
        }
        return c776440URb.gc(external_config_type, str, true);
    }

    @Override // X.InterfaceC272660Afd
    public final void d7(C776450URc c776450URc, String str) {
        if (this.a == null) {
            C776440URb c776440URb = new C776440URb(str, str);
            this.a = c776440URb;
            c776440URb.LIZJ = c776450URc;
        }
    }

    @Override // X.InterfaceC272660Afd
    public final boolean f6(EXTERNAL_CONFIG_TYPE external_config_type, String str) {
        C776440URb c776440URb = this.a;
        if (c776440URb != null && c776440URb.f6(external_config_type, str)) {
            return true;
        }
        return false;
    }
}
