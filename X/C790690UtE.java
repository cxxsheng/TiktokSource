package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790690UtE {
    public static final Map<String, Function1<String, Unit>> LIZ = new LinkedHashMap();
    public static final C793290UxQ LIZIZ = new InterfaceC1234520i7b() { // from class: X.0UxQ
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            Function1<String, Unit> function1Remove = C790690UtE.LIZ.remove(tabId);
            if (function1Remove == null) {
                return;
            }
            function1Remove.invoke(tabId);
        }
    };
}
