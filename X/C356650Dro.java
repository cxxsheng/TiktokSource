package X;

import com.bytedance.android.shopping.abscontainer.arch.platform.async.PlatformAsyncScope$delayOnMain$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0Dro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356650Dro implements InterfaceC356340DrJ {
    public final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));

    @Override // X.InterfaceC356340DrJ
    public final C356910DsE LIZ(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new C356910DsE(BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, block, 3, null));
    }

    @Override // X.InterfaceC356340DrJ
    public final C356910DsE LIZIZ(long j, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new C356910DsE(BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new PlatformAsyncScope$delayOnMain$1(j, block, null), 3, null));
    }
}
