package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209401BSl {
    public final String LIZ;
    public final int LIZIZ;
    public boolean LIZJ;
    public C2209401BSl LIZLLL;
    public final List<C2209401BSl> LJ;
    public C2209401BSl LJFF;
    public WeakReference<Fragment> LJI;
    public WeakReference<InterfaceC1853410yDo> LJII;
    public WeakReference<InterfaceC2209461BSr> LJIIIIZZ;
    public volatile C2209401BSl LJIIIZ;

    public final String LIZJ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TetrisPageNode(name='");
        sb.append(this.LIZ);
        sb.append("', index=");
        sb.append(this.LIZIZ);
        sb.append(", enable=");
        sb.append(this.LIZJ);
        sb.append(", parentName=");
        C2209401BSl c2209401BSl = this.LIZLLL;
        String str2 = null;
        if (c2209401BSl != null) {
            str = c2209401BSl.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", currentNodeName=");
        C2209401BSl c2209401BSl2 = this.LJFF;
        if (c2209401BSl2 != null) {
            str2 = c2209401BSl2.LIZ;
        }
        sb.append(str2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TetrisPageNode(name='");
        sb.append(this.LIZ);
        sb.append("', index=");
        sb.append(this.LIZIZ);
        sb.append(", enable=");
        sb.append(this.LIZJ);
        sb.append(", parent=");
        sb.append(this.LIZLLL);
        sb.append(", children=");
        sb.append(this.LJ);
        sb.append(", currentNode=");
        sb.append(this.LJFF);
        sb.append(", fragment=");
        sb.append(this.LJI);
        sb.append(", infoProvider=");
        sb.append(this.LJII);
        sb.append(", switcher=");
        sb.append(this.LJIIIIZZ);
        sb.append(", routingPage=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2209401BSl(String name, int i, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LJ = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(int i, Bundle args, Function3 callback) {
        boolean zV6;
        InterfaceC2209461BSr interfaceC2209461BSr;
        String strZg;
        InterfaceC2209461BSr interfaceC2209461BSr2;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2209401BSl c2209401BSl = this.LJFF;
        if (Intrinsics.areEqual(this.LIZ, "HOME") && i < ((ArrayList) this.LJ).size()) {
            C2209401BSl c2209401BSl2 = (C2209401BSl) ((ArrayList) this.LJ).get(i);
            this.LJIIIZ = c2209401BSl2;
            WeakReference<InterfaceC2209461BSr> weakReference = this.LJIIIIZZ;
            if (weakReference != null && (interfaceC2209461BSr2 = weakReference.get()) != null) {
                zV6 = interfaceC2209461BSr2.V6(i, args);
            } else {
                zV6 = false;
            }
            if (zV6) {
                Intrinsics.checkNotNull(c2209401BSl2);
                this.LJFF = c2209401BSl2;
                this.LJIIIZ = null;
                WeakReference<InterfaceC2209461BSr> weakReference2 = this.LJIIIIZZ;
                if (weakReference2 != null && (interfaceC2209461BSr = weakReference2.get()) != null && (strZg = interfaceC2209461BSr.zg()) != null) {
                    Iterator it = ((ArrayList) this.LJ).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C2209401BSl) next).LIZ, strZg)) {
                            if (next != 0) {
                                c2209401BSl = next;
                            }
                        }
                    }
                }
                C2209401BSl c2209401BSl3 = this.LJFF;
                Intrinsics.checkNotNull(c2209401BSl3);
                callback.invoke(this, c2209401BSl, c2209401BSl3);
                return true;
            }
            this.LJIIIZ = null;
            return false;
        }
        Iterator it2 = ((ArrayList) this.LJ).iterator();
        while (it2.hasNext()) {
            if (((C2209401BSl) it2.next()).LIZ(i, args, callback)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LIZIZ(String toNode, Bundle args, Function3<? super C2209401BSl, ? super C2209401BSl, ? super C2209401BSl, Unit> callback) {
        Object next;
        InterfaceC2209461BSr interfaceC2209461BSr;
        InterfaceC2209461BSr interfaceC2209461BSr2;
        String strZg;
        Intrinsics.checkNotNullParameter(toNode, "toNode");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object obj = this.LJFF;
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C2209401BSl) next).LIZ, toNode)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2209401BSl c2209401BSl = (C2209401BSl) next;
        if (next != null) {
            this.LJIIIZ = c2209401BSl;
            WeakReference<InterfaceC2209461BSr> weakReference = this.LJIIIIZZ;
            if (weakReference != null && (interfaceC2209461BSr = weakReference.get()) != null && interfaceC2209461BSr.Da(args, toNode)) {
                Intrinsics.checkNotNull(c2209401BSl);
                this.LJFF = c2209401BSl;
                this.LJIIIZ = null;
                WeakReference<InterfaceC2209461BSr> weakReference2 = this.LJIIIIZZ;
                if (weakReference2 != null && (interfaceC2209461BSr2 = weakReference2.get()) != null && (strZg = interfaceC2209461BSr2.zg()) != null) {
                    Iterator it2 = ((ArrayList) this.LJ).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((C2209401BSl) next2).LIZ, strZg)) {
                            if (next2 != null) {
                                obj = next2;
                            }
                        }
                    }
                }
                C2209401BSl c2209401BSl2 = this.LJFF;
                Intrinsics.checkNotNull(c2209401BSl2);
                callback.invoke(this, obj, c2209401BSl2);
                return true;
            }
            this.LJIIIZ = null;
            return false;
        }
        Iterator it3 = ((ArrayList) this.LJ).iterator();
        while (it3.hasNext()) {
            if (((C2209401BSl) it3.next()).LIZIZ(toNode, args, callback)) {
                return true;
            }
        }
        return false;
    }
}
