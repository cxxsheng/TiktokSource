package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import io.reactivex.MaybeEmitter;
import kotlin.jvm.internal.ALambdaS111S0201000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;

/* renamed from: X.0UyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793930UyS extends AbstractC793950UyU {
    public final /* synthetic */ MaybeEmitter<C0V2H> c;

    public C793930UyS(MaybeEmitter<C0V2H> maybeEmitter) {
        this.c = maybeEmitter;
    }

    @Override // X.AbstractC795540V2n
    public final void LJFF(BaseApiResponse baseApiResponse) {
        C0V2H c0v2h = (C0V2H) baseApiResponse;
        if (c0v2h == null) {
            MaybeEmitter<C0V2H> maybeEmitter = this.c;
            C793870UyM.LIZ(maybeEmitter, new ALambdaS544S0200000_19((MaybeEmitter) maybeEmitter, (MaybeEmitter<C0V2H>) c0v2h, (C0V2H) 19));
        } else {
            MaybeEmitter<C0V2H> maybeEmitter2 = this.c;
            C793870UyM.LIZ(maybeEmitter2, new ALambdaS544S0200000_19((MaybeEmitter) maybeEmitter2, (MaybeEmitter<C0V2H>) c0v2h, (C0V2H) 20));
        }
    }

    @Override // X.AbstractC795540V2n
    public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
        MaybeEmitter<C0V2H> maybeEmitter = this.c;
        C793870UyM.LIZ(maybeEmitter, new ALambdaS111S0201000_19((MaybeEmitter) maybeEmitter, (MaybeEmitter<C0V2H>) i, (int) baseApiResponse, (C0V2H) 0));
    }
}
