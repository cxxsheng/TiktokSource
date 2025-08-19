package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.localize.debug.history.LocalizeLogVM$rememberByItems$1;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0EfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374540EfZ implements InterfaceC377900Ekz {
    public static final /* synthetic */ int LIZIZ = 0;
    public final MutableSharedFlow<C290400BJr> LIZ = SharedFlowKt.MutableSharedFlow$default(10000, 0, null, 6, null);

    static {
        new C374540EfZ();
    }

    @Override // X.InterfaceC377900Ekz
    public final List LIZIZ(InterfaceC376930EjQ customDao, C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(customDao, "customDao");
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        List list = (List) customDao.LIZJ(whereExpression).LIZ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // X.InterfaceC377900Ekz
    public final void LIZ(InterfaceC376930EjQ customDao, List list, String action, int i) {
        Intrinsics.checkNotNullParameter(customDao, "customDao");
        Intrinsics.checkNotNullParameter(action, "action");
        if (list == null || list.isEmpty()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LocalizeLogVM$rememberByItems$1(list, this, customDao, action, i, null), 2, null);
    }
}
