package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.14Zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20328314Zi implements C14ZM {
    public final InterfaceC453120Hj1 a;
    public final Context b;
    public String c;
    public final List<InterfaceC453850HkC<Void>> d = new ArrayList();
    public final List<InterfaceC453850HkC<Void>> e = new ArrayList();

    @Override // X.C14ZM
    public final void LJJJLL() {
        InterfaceC453120Hj1 interfaceC453120Hj1 = this.a;
        InterfaceC453850HkC<C449250Hcm> interfaceC453850HkC = new InterfaceC453850HkC<C449250Hcm>() { // from class: X.14Zk
            @Override // X.InterfaceC453850HkC
            public final void onCall(C449250Hcm c449250Hcm) {
                this.LIZ.LJJIIZI(true);
            }
        };
        interfaceC453120Hj1.getClass();
        C0I1Q.LIZIZ(null, interfaceC453850HkC);
        InterfaceC453120Hj1 interfaceC453120Hj12 = this.a;
        InterfaceC453850HkC<C449240Hcl> interfaceC453850HkC2 = new InterfaceC453850HkC<C449240Hcl>() { // from class: X.14Zl
            @Override // X.InterfaceC453850HkC
            public final void onCall(C449240Hcl c449240Hcl) {
                this.LIZ.LJJIIZI(true);
            }
        };
        interfaceC453120Hj12.getClass();
        C0I1Q.LIZIZ(null, interfaceC453850HkC2);
        InterfaceC453120Hj1 interfaceC453120Hj13 = this.a;
        InterfaceC453850HkC<C804050VZg> interfaceC453850HkC3 = new InterfaceC453850HkC<C804050VZg>() { // from class: X.14Zm
            @Override // X.InterfaceC453850HkC
            public final void onCall(C804050VZg c804050VZg) {
                this.LIZ.LJJIIZI(false);
            }
        };
        interfaceC453120Hj13.getClass();
        C0I1Q.LIZIZ(null, interfaceC453850HkC3);
    }

    @Override // X.C14ZM
    public final C20328414Zj getDeviceInfo() {
        String string = this.c;
        String secUid = null;
        if (TextUtils.isEmpty(string)) {
            SharedPreferences sharedPreferencesLIZIZ = C20328114Zg.LIZJ(this.b).c.LIZIZ(new Object[0]);
            if (sharedPreferencesLIZIZ != null) {
                string = sharedPreferencesLIZIZ.getString("device_id", null);
            } else {
                string = null;
            }
        }
        this.a.getClass();
        InterfaceC449270Hco interfaceC449270Hco = (InterfaceC449270Hco) C0HKM.LIZ(InterfaceC449270Hco.class);
        if (interfaceC449270Hco != null) {
            secUid = interfaceC449270Hco.getSecUid();
        }
        if (TextUtils.isEmpty(secUid)) {
            secUid = "0";
        }
        return new C20328414Zj(string, secUid);
    }

    @Override // X.C14ZM
    public final void LJJIJIIJIL(C14ZN c14zn) {
        synchronized (this) {
            ((ArrayList) this.d).remove(c14zn);
        }
    }

    @Override // X.C14ZM
    public final void LJJJZ(InterfaceC453850HkC<Void> interfaceC453850HkC) {
        synchronized (this) {
            ((ArrayList) this.d).add(interfaceC453850HkC);
        }
    }

    public final void LJJIIZI(boolean z) {
        synchronized (this) {
            Iterator it = ((ArrayList) this.d).iterator();
            while (it.hasNext()) {
                InterfaceC453850HkC interfaceC453850HkC = (InterfaceC453850HkC) it.next();
                if (interfaceC453850HkC != null) {
                    interfaceC453850HkC.onCall(null);
                }
            }
        }
        C20329214Zr.LIZJ().LIZ(z);
    }

    @Override // X.C14ZM
    public final void LJJIL(String str) {
        this.c = str;
        SharedPreferences sharedPreferencesLIZIZ = C20328114Zg.LIZJ(this.b).c.LIZIZ(new Object[0]);
        if (sharedPreferencesLIZIZ != null) {
            sharedPreferencesLIZIZ.edit().putString("device_id", str).apply();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sp is null when save did ");
            sb.append(str);
            C20332614aP.LIZIZ(StringBuilderCache.release(sb));
        }
        synchronized (this) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                InterfaceC453850HkC interfaceC453850HkC = (InterfaceC453850HkC) it.next();
                if (interfaceC453850HkC != null) {
                    interfaceC453850HkC.onCall(null);
                }
            }
        }
    }

    public C20328314Zi(Context context, InterfaceC453120Hj1 interfaceC453120Hj1) {
        this.b = context;
        this.a = interfaceC453120Hj1;
    }
}
