package X;

import android.content.Context;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener;
import org.json.JSONObject;

/* renamed from: X.11XO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XO {
    public static final JSONObject LIZ = new JSONObject();
    public static Context LIZIZ;
    public static InterfaceC19558811Xj LIZJ;
    public static InterfaceC19569911ag LIZLLL;
    public static InterfaceC19566311a6 LJ;
    public static C11WA LJFF;
    public static InterfaceC19560411Xz LJI;
    public static IAppDownloadMonitorListener LJII;
    public static C11W0 LJIIIIZZ;
    public static C11UJ LJIIIZ;
    public static C11Y6 LJIIJ;
    public static InterfaceC19558011Xb LJIIJJI;
    public static C11Y5 LJIIL;
    public static InterfaceC19552211Uv LJIILIIL;
    public static InterfaceC19559711Xs LJIILJJIL;
    public static InterfaceC19559611Xr LJIILL;
    public static InterfaceC19559511Xq LJIILLIIL;
    public static C11WO LJIIZILJ;
    public static InterfaceC19562711Yw LJIJ;
    public static C11SB LJIJI;
    public static C11W3 LJIJJ;
    public static JSONObject LJIJJLI;

    public static Context LIZ() {
        Context context = LIZIZ;
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("Context is null");
    }

    public static JSONObject LIZIZ() {
        C11WA c11wa = LJFF;
        if (c11wa == null) {
            return LIZ;
        }
        JSONObject jSONObject = c11wa.get();
        if (jSONObject == null) {
            return LIZ;
        }
        return jSONObject;
    }

    public static C11UJ LIZJ() {
        if (LJIIIZ == null) {
            LJIIIZ = new C11UJ() { // from class: X.11Xk
                @Override // X.C11UJ
                public final void LIZ() {
                }

                @Override // X.C11UJ
                public final void monitorException(Throwable th, String str) {
                }

                @Override // X.C11UJ
                public final void monitorException(boolean z, boolean z2, Throwable th, String str) {
                }
            };
        }
        return LJIIIZ;
    }

    public static void LIZLLL(Context context) {
        if (LIZIZ == null && context != null && context.getApplicationContext() != null) {
            LIZIZ = context.getApplicationContext();
        }
    }
}
