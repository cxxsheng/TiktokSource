package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363300E6b {
    public static void LIZIZ(InterfaceC363420E6n interfaceC363420E6n, Function1<? super InterfaceC363420E6n, Unit> function1) {
        for (InterfaceC363420E6n interfaceC363420E6n2 : interfaceC363420E6n.getChildren()) {
            if (interfaceC363420E6n2 != null) {
                interfaceC363420E6n2.LIZLLL(function1);
            }
        }
        function1.invoke(interfaceC363420E6n);
    }

    public static void LIZJ(InterfaceC363420E6n interfaceC363420E6n, Function1<? super InterfaceC363420E6n, Unit> function1) {
        function1.invoke(interfaceC363420E6n);
        for (InterfaceC363420E6n interfaceC363420E6n2 : interfaceC363420E6n.getChildren()) {
            if (interfaceC363420E6n2 != null) {
                interfaceC363420E6n2.LJFF(function1);
            }
        }
    }

    public static void LIZ(InterfaceC363420E6n interfaceC363420E6n, InterfaceC363420E6n interfaceC363420E6n2, int i) {
        if (interfaceC363420E6n2 == null) {
            return;
        }
        interfaceC363420E6n2.getParent();
        InterfaceC363420E6n parent = interfaceC363420E6n;
        while (true) {
            if (parent == null) {
                Intrinsics.throwNpe();
            }
            if (parent.getParent() == null) {
                break;
            }
            parent = parent.getParent();
            Intrinsics.areEqual(parent, interfaceC363420E6n2);
        }
        interfaceC363420E6n2.LJ(interfaceC363420E6n);
        if (i == interfaceC363420E6n.getChildren().size()) {
            interfaceC363420E6n.getChildren().add(interfaceC363420E6n2);
            return;
        }
        if (i < interfaceC363420E6n.getChildren().size()) {
            interfaceC363420E6n.getChildren().set(i, interfaceC363420E6n2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adoptChild index: ");
        sb.append(i);
        sb.append(", children.size: ");
        sb.append(interfaceC363420E6n.getChildren().size());
        throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
    }
}
