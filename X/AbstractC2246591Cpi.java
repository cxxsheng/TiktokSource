package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2246591Cpi {
    public static final /* synthetic */ int h = 0;
    public final String a;
    public volatile boolean b;
    public volatile boolean c;
    public InterfaceC2246651Cpo d;
    public final long e;
    public final boolean f;
    public long g;

    public abstract View LIZIZ();

    public boolean LIZLLL() {
        return false;
    }

    public boolean LJ() {
        return false;
    }

    public boolean LJFF() {
        return false;
    }

    public int LJI() {
        return 0;
    }

    public abstract void LJIIIIZZ();

    public abstract void LJIIJ();

    public long LIZJ() {
        return this.e;
    }

    public boolean LJII() {
        return this.f;
    }

    public void LJIIIZ() {
        this.b = false;
        this.d = null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationWidget{");
        sb.append(this.a);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(boolean z) {
        this.c = true;
        InterfaceC2246651Cpo interfaceC2246651Cpo = this.d;
        if (interfaceC2246651Cpo != null) {
            interfaceC2246651Cpo.LIZ(null, z);
        }
    }

    public AbstractC2246591Cpi(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.a = token;
        this.e = 5000L;
        this.f = true;
    }
}
