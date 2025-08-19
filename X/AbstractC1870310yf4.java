package X;

import android.content.Context;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yf4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1870310yf4 {
    public final String LIZ;
    public final C1869980yeX LIZIZ;
    public final C1869980yeX LIZJ;
    public final HashMap<String, InterfaceC1870330yf6> LIZLLL;
    public final boolean LJ;
    public volatile boolean LJFF;

    public NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public boolean LIZIZ() {
        return false;
    }

    public abstract void LIZLLL();

    public boolean LJ() {
        return false;
    }

    public boolean LJFF() {
        return false;
    }

    public boolean LIZJ() {
        return this.LJ;
    }

    public AbstractC1870310yf4(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = new C1869980yeX();
        this.LIZJ = new C1869980yeX();
        this.LIZLLL = new HashMap<>();
        this.LJ = true;
    }

    public final void LJIIIIZZ(String eventName, InterfaceC1870330yf6 interactionCallback) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(interactionCallback, "interactionCallback");
        this.LIZLLL.put(eventName, interactionCallback);
    }

    public static void LJII(AbstractC1870310yf4 abstractC1870310yf4, String name, InterfaceC1870800yfr method) {
        abstractC1870310yf4.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        abstractC1870310yf4.LIZJ.LIZ(name, null, method, null);
    }

    public final void LJI(String[] names, InterfaceC1870320yf5 method, InterfaceC1869900yeP interfaceC1869900yeP) {
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(method, "method");
        for (String str : names) {
            this.LIZJ.LIZ(str, names, method, interfaceC1869900yeP);
        }
        this.LIZJ.LIZ(names, names, method, interfaceC1869900yeP);
    }

    public final void LJIIIZ(String name, InterfaceC1870800yfr method, InterfaceC1869870yeM interfaceC1869870yeM) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZIZ.LIZ(name, null, method, interfaceC1869870yeM);
    }

    public static void LJIIJ(AbstractC1870310yf4 abstractC1870310yf4, String[] names, InterfaceC1870320yf5 method) {
        abstractC1870310yf4.getClass();
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(method, "method");
        for (String str : names) {
            abstractC1870310yf4.LIZIZ.LIZ(str, names, method, null);
        }
        abstractC1870310yf4.LIZIZ.LIZ(names, names, method, null);
    }
}
