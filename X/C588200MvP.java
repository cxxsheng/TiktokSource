package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588200MvP implements ECHybridNetworkTask.Callback {
    public final /* synthetic */ Continuation<C587130Mtg> LIZ;
    public final /* synthetic */ String LIZIZ;

    public C588200MvP(SafeContinuation safeContinuation, String str) {
        this.LIZ = safeContinuation;
        this.LIZIZ = str;
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
        C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZLLL(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
        C582800Mmh.LIZJ(str, str2, eCHybridNetworkVO);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        Continuation<C587130Mtg> continuation = this.LIZ;
        C587130Mtg c587130Mtg = new C587130Mtg(false, apiKey, eCHybridNetworkVO, this.LIZIZ, null, t2);
        Result.m1866constructorimpl(c587130Mtg);
        continuation.resumeWith(c587130Mtg);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        Continuation<C587130Mtg> continuation = this.LIZ;
        C587130Mtg c587130Mtg = new C587130Mtg(true, apiKey, requestVO, this.LIZIZ, result, null);
        Result.m1866constructorimpl(c587130Mtg);
        continuation.resumeWith(c587130Mtg);
    }
}
