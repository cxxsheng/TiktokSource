package X;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ycB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1868520ycB {
    public final C1868310ybq LIZ;
    public final C1868310ybq LIZIZ;
    public final HashMap<String, InterfaceC1868530ycC> LIZJ;
    public final boolean LIZLLL;
    public boolean LJ;
    public final String LJFF;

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

    public boolean LIZJ() {
        return this.LIZLLL;
    }

    public AbstractC1868520ycB(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJFF = name;
        this.LIZ = new C1868310ybq();
        this.LIZIZ = new C1868310ybq();
        this.LIZJ = new HashMap<>();
        this.LIZLLL = true;
    }

    public final void LJII(String eventName, InterfaceC1868530ycC bindEventMethod) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(bindEventMethod, "bindEventMethod");
        this.LIZJ.put(eventName, bindEventMethod);
    }

    public static void LJI(AbstractC1868520ycB abstractC1868520ycB, String name, InterfaceC1870790yfq method) {
        abstractC1868520ycB.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        abstractC1868520ycB.LIZIZ.LIZ(name, null, method, null);
    }

    public final void LJFF(String[] names, InterfaceC1868340ybt method, InterfaceC1868450yc4 interfaceC1868450yc4) {
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(method, "method");
        for (String str : names) {
            this.LIZIZ.LIZ(str, names, method, interfaceC1868450yc4);
        }
        this.LIZIZ.LIZ(names, names, method, interfaceC1868450yc4);
    }

    public final void LJIIIIZZ(String name, InterfaceC1870790yfq method, InterfaceC1868440yc3 interfaceC1868440yc3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ.LIZ(name, null, method, interfaceC1868440yc3);
    }

    public final void LJIIIZ(String[] names, InterfaceC1868340ybt method, InterfaceC1868450yc4 interfaceC1868450yc4) {
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(method, "method");
        for (String str : names) {
            this.LIZ.LIZ(str, names, method, interfaceC1868450yc4);
        }
        this.LIZ.LIZ(names, names, method, interfaceC1868450yc4);
    }
}
