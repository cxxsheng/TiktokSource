package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.tab.ITabSwitcher;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2207911BMs {
    public final String LIZ;
    public C2207911BMs LIZIZ;
    public final List<C2207911BMs> LIZJ;
    public C2207911BMs LIZLLL;
    public int LJ;
    public Object LJFF;
    public C1BN7 LJI;
    public WeakReference<ITabSwitcher> LJII;

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[tabId:");
        sb.append(this.LIZ);
        sb.append(", position:");
        sb.append(this.LJ);
        sb.append(", currentNode:");
        C2207911BMs c2207911BMs = this.LIZLLL;
        if (c2207911BMs != null) {
            str = c2207911BMs.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", children:");
        sb.append(((ArrayList) this.LIZJ).size());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C2207911BMs(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = tabId;
        this.LIZJ = new ArrayList();
        this.LJ = -1;
    }

    public final C2207911BMs LIZIZ(int i) {
        if (i >= 0 && i < ((ArrayList) this.LIZJ).size()) {
            return (C2207911BMs) ((ArrayList) this.LIZJ).get(i);
        }
        return null;
    }

    public final void LJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C1BNP c1bnp = C1BNP.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetChild from:");
        sb.append(from);
        sb.append(", size:");
        sb.append(((ArrayList) this.LIZJ).size());
        sb.append(", this:");
        sb.append(this);
        c1bnp.LIZLLL("TabNode", StringBuilderCache.release(sb));
        this.LIZLLL = null;
        ((ArrayList) this.LIZJ).clear();
    }

    public static C2207911BMs LIZLLL(C2207911BMs c2207911BMs, String str) {
        c2207911BMs.getClass();
        return LIZJ(c2207911BMs, str, false);
    }

    public static void LIZ(C2207911BMs c2207911BMs, C2207911BMs tabNode) {
        c2207911BMs.getClass();
        Intrinsics.checkNotNullParameter(tabNode, "tabNode");
        tabNode.LIZIZ = c2207911BMs;
        tabNode.LJ = ((ArrayList) c2207911BMs.LIZJ).size();
        ((ArrayList) c2207911BMs.LIZJ).add(tabNode);
    }

    public final boolean LJFF(int i, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (i >= 0 && i < ((ArrayList) this.LIZJ).size()) {
            return LJI(args, ((C2207911BMs) ((ArrayList) this.LIZJ).get(i)).LIZ);
        }
        return false;
    }

    public final boolean LJI(Bundle args, String toTabId) {
        C2207911BMs next;
        ITabSwitcher iTabSwitcher;
        Intrinsics.checkNotNullParameter(toTabId, "toTabId");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<C2207911BMs> it = this.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, toTabId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null) {
            WeakReference<ITabSwitcher> weakReference = this.LJII;
            if (weakReference != null && (iTabSwitcher = weakReference.get()) != null && iTabSwitcher.switchToTab(toTabId, args)) {
                return true;
            }
            return false;
        }
        Iterator it2 = ((ArrayList) this.LIZJ).iterator();
        while (it2.hasNext()) {
            C2207911BMs c2207911BMs = (C2207911BMs) it2.next();
            if (c2207911BMs.LJI(args, toTabId)) {
                while (true) {
                    C2207911BMs c2207911BMs2 = c2207911BMs.LIZIZ;
                    if (c2207911BMs2 == null) {
                        break;
                    }
                    Intrinsics.checkNotNull(c2207911BMs2);
                    if (Intrinsics.areEqual(c2207911BMs2.LIZLLL, c2207911BMs)) {
                        break;
                    }
                    C2207911BMs c2207911BMs3 = c2207911BMs.LIZIZ;
                    Intrinsics.checkNotNull(c2207911BMs3);
                    c2207911BMs3.LJI(args, c2207911BMs.LIZ);
                    c2207911BMs = c2207911BMs.LIZIZ;
                    Intrinsics.checkNotNull(c2207911BMs);
                }
                return true;
            }
        }
        return false;
    }

    public static C2207911BMs LIZJ(C2207911BMs c2207911BMs, String str, boolean z) {
        String str2;
        if (str == null) {
            return null;
        }
        Iterator it = ((ArrayList) c2207911BMs.LIZJ).iterator();
        while (it.hasNext()) {
            C2207911BMs c2207911BMs2 = (C2207911BMs) it.next();
            if (Intrinsics.areEqual(c2207911BMs2.LIZ, str)) {
                return c2207911BMs2;
            }
            if (z) {
                C2207911BMs c2207911BMsLIZJ = LIZJ(c2207911BMs2, str, true);
                if (c2207911BMsLIZJ != null) {
                    str2 = c2207911BMsLIZJ.LIZ;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(str2, str)) {
                    return c2207911BMsLIZJ;
                }
            }
        }
        return null;
    }
}
