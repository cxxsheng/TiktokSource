package X;

import Y.AObjectS39S0000000_32;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;

/* renamed from: X.0sen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639500sen implements InterfaceC1639520sep, C07VH {
    public Pair<C1639510seo, ? extends Disposable> a;

    @Override // X.InterfaceC1639520sep
    public final C1639510seo ra1() {
        Pair<C1639510seo, ? extends Disposable> pair = this.a;
        if (pair != null) {
            return pair.getFirst();
        }
        return null;
    }

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZ("GiftKmpInRoomService", "onStart");
        this.a = C183P.LIZ(new AObjectS39S0000000_32(21));
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable second;
        C21223317um.LIZ("GiftKmpInRoomService", "onStop");
        Pair<C1639510seo, ? extends Disposable> pair = this.a;
        if (pair != null && (second = pair.getSecond()) != null) {
            second.dispose();
        }
    }
}
