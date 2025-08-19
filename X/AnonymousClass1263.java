package X;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.1263, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1263 {
    public static final <T extends C129V> T LIZ(AnonymousClass1258 anonymousClass1258, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(anonymousClass1258, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        if (interfaceC197421125w != null) {
            return (T) interfaceC197421125w.LJIJ(clazz);
        }
        return null;
    }

    public static final void LIZIZ(AnonymousClass1258 anonymousClass1258, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(anonymousClass1258, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        Object objContext = null;
        if (interfaceC197421125w != null) {
            objContext = interfaceC197421125w.context();
        }
        if (!(objContext instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) objContext) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, block, 2, null);
    }
}
