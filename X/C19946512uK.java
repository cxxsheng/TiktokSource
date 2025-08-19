package X;

import java.util.HashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12uK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19946512uK implements InterfaceC19936012sd {
    public static final C19946512uK a = new C19946512uK();
    public static Set<String> b = SetsKt__SetsKt.emptySet();
    public static Set<String> c = SetsKt__SetsKt.emptySet();
    public static Set<String> d = SetsKt__SetsKt.emptySet();

    public final void LIZ() {
        HashSet hashSet = new HashSet();
        Set<String> set = C19955112vi.LIZ;
        Set<String> set2 = C595102Dq.LIZ().c;
        hashSet.addAll(set);
        hashSet.addAll(set2);
        C282410AvM.LIZ(hashSet);
        c = set;
        d = set2;
        b = hashSet;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "__inner_back") && b.contains("inner_back") && c19948512ue != null) {
            C20010613Bd.LIZIZ(new RunnableC19946712uM(c19948512ue, "inner_back"));
        }
    }
}
