package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.HubbleStateManagerNoElementFix;
import com.ss.android.ugc.aweme.tetris.page.manager.ObserveManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209371BSi {
    public final ObserveManager LIZ;
    public final C2209421BSn LIZIZ;

    public final boolean LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C2209401BSl c2209401BSlLIZIZ = this.LIZIZ.LIZIZ(name);
        if (c2209401BSlLIZIZ != null) {
            return c2209401BSlLIZIZ.LIZJ;
        }
        return false;
    }

    public final boolean LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C2209401BSl c2209401BSl = this.LIZIZ.LIZ;
        if (c2209401BSl == null) {
            return false;
        }
        return LIZLLL(name, c2209401BSl);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.1BSn r0 = r9.LIZIZ
            X.1BSl r4 = r0.LIZIZ(r10)
            if (r4 == 0) goto L9a
            r8 = 1
            r4.LIZJ = r8
            X.1BSl r0 = r4.LIZLLL
            r7 = 0
            r6 = 0
            if (r0 == 0) goto L9b
            java.util.List<X.1BSl> r0 = r0.LJ
            if (r0 == 0) goto L9b
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r5 = r0.iterator()
        L25:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r2 = r5.next()
            r1 = r2
            X.1BSl r1 = (X.C2209401BSl) r1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r0 != 0) goto L25
            int r1 = r1.LIZIZ
            int r0 = r4.LIZIZ
            if (r1 != r0) goto L25
            r3.add(r2)
            goto L25
        L42:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L9b
            int r0 = r3.size()
            if (r0 > r8) goto L9d
            java.lang.Object r0 = r3.get(r6)
            X.1BSl r0 = (X.C2209401BSl) r0
            r0.LIZJ = r6
        L56:
            com.ss.android.ugc.aweme.tetris.page.manager.ObserveManager r3 = r9.LIZ
            X.1BSl r6 = r4.LIZLLL
            r3.getClass()
            X.0cSk r5 = new X.0cSk
            if (r0 == 0) goto L63
            java.lang.String r7 = r0.LIZ
        L63:
            java.lang.String r1 = r4.LIZ
            r5.<init>(r7, r1)
            java.util.Map<java.lang.String, X.1AK8<X.0cSk>> r2 = r3.LIZIZ
            java.lang.String r1 = "_key_global_livedata"
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r1 = r2.get(r1)
            androidx.lifecycle.LiveData r1 = (androidx.lifecycle.LiveData) r1
            if (r1 == 0) goto L79
            r1.setValue(r5)
        L79:
            java.util.Map<java.lang.String, X.1AK8<X.0cSk>> r2 = r3.LIZIZ
            if (r6 == 0) goto L81
            java.lang.String r1 = r6.LIZ
            if (r1 != 0) goto L83
        L81:
            java.lang.String r1 = ""
        L83:
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r3 = r2.get(r1)
            kotlin.jvm.internal.ALambdaS319S0300000_46 r2 = new kotlin.jvm.internal.ALambdaS319S0300000_46
            r1 = 19
            r2.<init>(r6, r0, r4, r1)
            com.ss.android.ugc.aweme.utils.ObjectExtKt.doIfNull(r3, r2)
            androidx.lifecycle.LiveData r3 = (androidx.lifecycle.LiveData) r3
            if (r3 == 0) goto L9a
            r3.setValue(r5)
        L9a:
            return
        L9b:
            r0 = r7
            goto L56
        L9d:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Only one enable node allowed for a logicIndex, index "
            r1.append(r0)
            int r0 = r4.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ", parent "
            r1.append(r0)
            X.1BSl r0 = r4.LIZLLL
            r1.append(r0)
            java.lang.String r0 = ", oldNodes "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2209371BSi.LIZ(java.lang.String):void");
    }

    public C2209371BSi(ObserveManager observeManager, C2209421BSn innerNodeManager) {
        Intrinsics.checkNotNullParameter(observeManager, "observeManager");
        Intrinsics.checkNotNullParameter(innerNodeManager, "innerNodeManager");
        this.LIZ = observeManager;
        this.LIZIZ = innerNodeManager;
    }

    public static boolean LIZLLL(String str, C2209401BSl c2209401BSl) {
        if (Intrinsics.areEqual(c2209401BSl.LIZ, str)) {
            return true;
        }
        C2209401BSl c2209401BSl2 = c2209401BSl.LJFF;
        if (c2209401BSl2 != null && (!((ArrayList) c2209401BSl.LJ).isEmpty())) {
            return LIZLLL(str, c2209401BSl2);
        }
        return false;
    }

    public static void LJ(C2209371BSi c2209371BSi, String parentNode, int i) {
        boolean z;
        C2209401BSl c2209401BSl;
        Object next;
        C2209401BSl c2209401BSl2;
        c2209371BSi.getClass();
        Intrinsics.checkNotNullParameter(parentNode, "parentNode");
        C2209401BSl c2209401BSlLIZIZ = c2209371BSi.LIZIZ.LIZIZ(parentNode);
        if (c2209401BSlLIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNodeShow targetNode not find, parentNode: ");
            sb.append(parentNode);
            sb.append(" index: ");
            sb.append(i);
            sb.append(" notify:");
            sb.append(true);
            ALog.e("Tetris-StateManager", StringBuilderCache.release(sb));
            return;
        }
        if (((Number) HubbleStateManagerNoElementFix.LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Iterator it = ((ArrayList) c2209401BSlLIZIZ.LJ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C2209401BSl c2209401BSl3 = (C2209401BSl) next;
                    if (c2209401BSl3.LIZJ && c2209401BSl3.LIZIZ == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C2209401BSl c2209401BSl4 = (C2209401BSl) next;
            if (c2209401BSl4 == null) {
                return;
            }
            C2209401BSl c2209401BSl5 = c2209401BSl4.LIZLLL;
            if (c2209401BSl5 != null) {
                c2209401BSl2 = c2209401BSl5.LJFF;
                c2209401BSl5.LJFF = c2209401BSl4;
            } else {
                c2209401BSl2 = null;
            }
            c2209371BSi.LIZ.LIZ(c2209401BSl5, c2209401BSl2, c2209401BSl4, null);
            return;
        }
        Iterator it2 = ((ArrayList) c2209401BSlLIZIZ.LJ).iterator();
        while (it2.hasNext()) {
            C2209401BSl c2209401BSl6 = (C2209401BSl) it2.next();
            if (c2209401BSl6.LIZJ && c2209401BSl6.LIZIZ == i) {
                C2209401BSl c2209401BSl7 = c2209401BSl6.LIZLLL;
                if (c2209401BSl7 != null) {
                    c2209401BSl = c2209401BSl7.LJFF;
                    c2209401BSl7.LJFF = c2209401BSl6;
                } else {
                    c2209401BSl = null;
                }
                c2209371BSi.LIZ.LIZ(c2209401BSl7, c2209401BSl, c2209401BSl6, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onNodeShow this:");
                sb2.append(c2209371BSi);
                sb2.append(", find targetNode and notifyNodeSwitch:");
                sb2.append(true);
                sb2.append(", targetNodeName:");
                sb2.append(c2209401BSlLIZIZ.LIZJ());
                sb2.append(" index: ");
                sb2.append(i);
                sb2.append(" parentNode: ");
                sb2.append(parentNode);
                C1AKA.LIZ("Tetris-StateManager", StringBuilderCache.release(sb2));
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
