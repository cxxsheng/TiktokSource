package X;

import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import io.reactivex.Flowable;

/* renamed from: X.1EN3, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EN3 implements InterfaceC2284591ENq {
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0sUo] */
    @Override // X.InterfaceC2284591ENq
    public final C1633310sUo currentUserStateChange() {
        return new Flowable<C1485580oeX>() { // from class: X.0sUo
            @Override // io.reactivex.Flowable
            public final void LJJIJL(InterfaceC1631510sRu<? super C1485580oeX> interfaceC1631510sRu) {
            }
        };
    }

    @Override // X.InterfaceC2284591ENq
    public final boolean isLogin() {
        return LiveFeedContext.hostService().LJIL().isLogin();
    }
}
