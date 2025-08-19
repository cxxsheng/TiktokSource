package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.EditText;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847210y3o {
    public final ViewGroup LIZ;
    public final EditText LIZIZ;
    public final Context LIZJ;
    public final InterfaceC1847240y3r LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1847210y3o)) {
            return false;
        }
        C1847210y3o c1847210y3o = (C1847210y3o) obj;
        return Intrinsics.areEqual(this.LIZ, c1847210y3o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1847210y3o.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1847210y3o.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1847210y3o.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC1847240y3r interfaceC1847240y3r = this.LIZLLL;
        return iHashCode + (interfaceC1847240y3r == null ? 0 : interfaceC1847240y3r.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSharePanelBottomReserveViewParams(rootView=");
        sb.append(this.LIZ);
        sb.append(", editView=");
        sb.append(this.LIZIZ);
        sb.append(", realContext=");
        sb.append(this.LIZJ);
        sb.append(", changeListener=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1847210y3o(ViewGroup rootView, EditText editView, Context realContext, InterfaceC1847240y3r interfaceC1847240y3r) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(editView, "editView");
        Intrinsics.checkNotNullParameter(realContext, "realContext");
        this.LIZ = rootView;
        this.LIZIZ = editView;
        this.LIZJ = realContext;
        this.LIZLLL = interfaceC1847240y3r;
    }
}
