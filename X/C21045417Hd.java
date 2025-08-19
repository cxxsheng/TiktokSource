package X;

import Y.AObjectS180S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.CrossRoomTrayScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21045417Hd implements C07VH {
    public final GiftScope a;
    public CrossRoomTrayScope b;
    public final CompositeDisposable c;
    public final AObjectS180S0100000_43 d;

    @Override // X.C07VH
    public final void onStart() {
        ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).registerPkStateChangeObserver(this.d);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.clear();
        CrossRoomTrayScope crossRoomTrayScope = this.b;
        if (crossRoomTrayScope != null && C21234017wV.LIZIZ(crossRoomTrayScope)) {
            C21234017wV.LIZJ(crossRoomTrayScope);
        }
        this.b = null;
        ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).unRegisterPkStateChangeObserver(this.d);
    }

    public C21045417Hd(GiftScope giftScope) {
        Intrinsics.checkNotNullParameter(giftScope, "giftScope");
        this.a = giftScope;
        this.c = new CompositeDisposable();
        this.d = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 19);
    }
}
