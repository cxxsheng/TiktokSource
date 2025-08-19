package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import io.reactivex.MaybeEmitter;
import kotlin.jvm.internal.ALambdaS111S0201000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;

/* renamed from: X.0UyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793900UyP extends AbstractC793910UyQ {
    public final /* synthetic */ MaybeEmitter<C0V2G> c;

    public C793900UyP(MaybeEmitter<C0V2G> maybeEmitter) {
        this.c = maybeEmitter;
    }

    @Override // X.AbstractC795540V2n
    public final void LJFF(BaseApiResponse baseApiResponse) {
        C0V2G c0v2g = (C0V2G) baseApiResponse;
        if (c0v2g == null) {
            MaybeEmitter<C0V2G> maybeEmitter = this.c;
            C793890UyO.LIZ(maybeEmitter, new ALambdaS544S0200000_19((MaybeEmitter) maybeEmitter, (MaybeEmitter<C0V2G>) c0v2g, (C0V2G) 21));
        } else {
            MaybeEmitter<C0V2G> maybeEmitter2 = this.c;
            C793890UyO.LIZ(maybeEmitter2, new ALambdaS544S0200000_19((MaybeEmitter) maybeEmitter2, (MaybeEmitter<C0V2G>) c0v2g, (C0V2G) 22));
        }
    }

    @Override // X.AbstractC795540V2n
    public final void LIZLLL(BaseApiResponse baseApiResponse, int i) {
        MaybeEmitter<C0V2G> maybeEmitter = this.c;
        C793890UyO.LIZ(maybeEmitter, new ALambdaS111S0201000_19(i, (int) baseApiResponse, (C0V2G) maybeEmitter, (MaybeEmitter<C0V2G>) 1));
    }
}
