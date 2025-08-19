package X;

import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;

/* renamed from: X.0Yox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889960Yox extends AbstractC892640YtH implements InterfaceC888830Yn8 {
    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "CardDiscardAbility";
    }

    @Override // X.InterfaceC888830Yn8
    public final void P1() {
        InterfaceC889970Yoy interfaceC889970YoyLIZJ;
        DynamicCardEngine dynamicCardEngineLJLILLLLZI;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null && (interfaceC889970YoyLIZJ = interfaceC889820YojLJIIJ.LIZJ()) != null && (dynamicCardEngineLJLILLLLZI = interfaceC889970YoyLIZJ.LJLILLLLZI()) != null) {
            dynamicCardEngineLJLILLLLZI.onDestroy();
        }
    }
}
