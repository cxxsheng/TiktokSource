package X;

import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Enz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379760Enz {
    public static <E> boolean LIZJ(InterfaceC379770Eo0<E> interfaceC379770Eo0, List<? extends E> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return interfaceC379770Eo0.LIZJ(items, new C378650EmC("", LocalizeDataNetScene.None, null));
    }

    public static <E> boolean LIZ(InterfaceC379770Eo0<E> interfaceC379770Eo0, List<String> primaryKeys, Function1<? super List<? extends E>, Unit> function1) {
        Intrinsics.checkNotNullParameter(primaryKeys, "primaryKeys");
        return interfaceC379770Eo0.LJIIIZ(primaryKeys, new C378650EmC("", LocalizeDataNetScene.None, null), function1);
    }
}
