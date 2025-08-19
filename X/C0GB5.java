package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.social.utils.CombineMixListTask$run$2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.0GB5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GB5 implements C0GB9<CombineMixListResponse> {
    public final C415530GAy LIZ;
    public CombineMixListResponse LIZIZ;

    public C0GB5(C415530GAy reqParam) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        this.LIZ = reqParam;
    }

    @Override // X.C0GB9
    public final Object LIZ(C0GBC c0gbc, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new CombineMixListTask$run$2(this, c0gbc, null), continuation);
        if (objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objWithContext;
        }
        return Unit.INSTANCE;
    }
}
