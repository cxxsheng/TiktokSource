package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ZcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907520ZcB {
    public boolean LIZ;
    public InterfaceC671950QHe LIZIZ;

    public static boolean LIZIZ() {
        Boolean boolValueOf;
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null) {
            boolValueOf = Boolean.valueOf(currentClient.isEffectInited());
        } else {
            boolValueOf = null;
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    public static boolean LIZ() {
        Boolean boolValueOf;
        if (!LIZIZ()) {
            return false;
        }
        C906330ZaG currentClient = ((InterfaceC926160a6F) C658270Pl8.LIZ(InterfaceC926160a6F.class)).getCurrentClient();
        if (currentClient != null) {
            boolValueOf = Boolean.valueOf(currentClient.C());
        } else {
            boolValueOf = null;
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    public static String[] LIZJ(String[] nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        ArrayList arrayList = new ArrayList();
        for (String str : nodes) {
            arrayList.add(StringsKt__StringsJVMKt.replace$default(str, "file://", "", false, 4, (Object) null));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
