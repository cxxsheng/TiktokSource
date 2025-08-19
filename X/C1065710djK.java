package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0djK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065710djK implements InterfaceC1065720djL {
    public static final C1065710djK LIZ = new C1065710djK();
    public static final ArrayList<InterfaceC1065720djL> LIZIZ;

    static {
        ArrayList<InterfaceC1065720djL> arrayList = new ArrayList<>();
        LIZIZ = arrayList;
        C1CRS observer = C1CRS.LIZ;
        Intrinsics.checkNotNullParameter(observer, "observer");
        arrayList.add(observer);
    }

    @Override // X.InterfaceC1065720djL
    public final void LJII(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Iterator<InterfaceC1065720djL> it = LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1065720djL next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJII(scene);
        }
    }

    @Override // X.InterfaceC1065720djL
    public final void LJIIIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Iterator<InterfaceC1065720djL> it = LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1065720djL next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJIIIZ(scene);
        }
    }
}
