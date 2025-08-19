package X;

import Y.ARunnableS7S1400000_50;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* renamed from: X.1GCT, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCT implements InterfaceC1508370pFI {
    public final PiaMethod.Scope LIZ;
    public final C2332381GBl LIZIZ;
    public final C1GC9 LIZJ;
    public boolean LIZLLL;
    public final C1GCU<JsonObject> LJ = new C1GCU<>();
    public InterfaceC2332831GDe LJFF = null;
    public int LJI = 0;
    public final SparseArray<InterfaceC1508420pFN<C1GDC>> LJII = new SparseArray<>();

    @Override // X.InterfaceC1508370pFI
    public final void LIZ(Object obj, String str) {
        ThreadUtil.LIZJ(new ARunnableS7S1400000_50(this, obj, str, 2));
    }

    public static <T> void LIZLLL(InterfaceC1508420pFN<T> interfaceC1508420pFN, T t2) {
        if (interfaceC1508420pFN != null) {
            try {
                interfaceC1508420pFN.accept(t2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.br.pia", "safacc3", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Bridge] invoke callback error:", th);
            }
        }
    }

    public C1GCT(PiaMethod.Scope scope, C2332381GBl c2332381GBl, C1GC9 c1gc9) {
        this.LIZ = scope;
        this.LIZIZ = c2332381GBl;
        this.LIZJ = c1gc9;
    }

    public final void LIZIZ(InterfaceC1508420pFN interfaceC1508420pFN, InterfaceC1508420pFN interfaceC1508420pFN2, JsonElement jsonElement, String str) {
        ThreadUtil.LIZJ(new ARunnableS7S1400000_50(this, interfaceC1508420pFN2, str, jsonElement, interfaceC1508420pFN, 1));
    }

    public final void LIZJ(int i, String str, String str2, Throwable th) {
        StringBuilder sb = new StringBuilder("name=");
        sb.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb.append(", message=");
            sb.append(str2);
        }
        if (th != null) {
            sb.append(", error=");
            sb.append(Log.getStackTraceString(th));
        }
        C2332381GBl c2332381GBl = this.LIZIZ;
        if (c2332381GBl != null) {
            c2332381GBl.LJIIIZ.LIZIZ("bridge", i, sb.toString());
        }
    }
}
