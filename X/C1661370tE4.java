package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tE4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661370tE4 {
    public static final void LIZ(InterfaceC1661380tE5 startProcess, C1664430tJ0 log) {
        Intrinsics.checkNotNullParameter(startProcess, "$this$startProcess");
        Intrinsics.checkNotNullParameter(log, "log");
        ArrayList arrayList = new ArrayList();
        InterfaceC1661380tE5 parentNode = startProcess;
        do {
            arrayList.add(parentNode);
            parentNode = parentNode.getParentNode();
        } while (parentNode != null);
        String module = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.reversed(arrayList), ".", null, null, 0, null, AFLambdaS391S0000000_33.get$arr$(0), 30, null);
        Intrinsics.checkNotNullParameter(module, "module");
        log.LJI = module;
        ArrayList arrayList2 = new ArrayList();
        do {
            arrayList2.add(startProcess);
            startProcess = startProcess.getParentNode();
        } while (startProcess != null);
        Iterator it = CollectionsKt___CollectionsKt.reversed(arrayList2).iterator();
        while (it.hasNext()) {
            ((InterfaceC1661380tE5) it.next()).LIZ(log);
        }
    }
}
