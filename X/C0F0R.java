package X;

import X.InterfaceC595802Dx;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0F0R, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0R {
    public static final C0FAH LIZ(Function1 function1, final Function2 function2) {
        Function2<InterfaceC595802Dx, Object, Object> function22 = new Function2<InterfaceC595802Dx, Object, Object>() { // from class: androidx.compose.runtime.saveable.ListSaverKt$listSaver$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC595802Dx interfaceC595802Dx, Object obj) {
                InterfaceC595802Dx interfaceC595802Dx2 = interfaceC595802Dx;
                List<Object> listInvoke = function2.invoke(interfaceC595802Dx2, obj);
                int size = listInvoke.size();
                for (int i = 0; i < size; i++) {
                    Object obj2 = listInvoke.get(i);
                    if (obj2 != null && !interfaceC595802Dx2.LIZ(obj2)) {
                        "item can't be saved".toString();
                        throw new IllegalArgumentException("item can't be saved");
                    }
                }
                if (!listInvoke.isEmpty()) {
                    return new ArrayList(listInvoke);
                }
                return null;
            }
        };
        Intrinsics.checkNotNull(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, Original of androidx.compose.runtime.saveable.ListSaverKt.listSaver?>");
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1);
        return new C0FAH(function22, function1);
    }
}
