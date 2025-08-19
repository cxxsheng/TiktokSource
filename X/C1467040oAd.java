package X;

import android.graphics.Rect;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.container.InteractPlayView;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467040oAd implements C07VH, InterfaceC644810PAu {
    public final InterfaceC1467050oAe a;
    public final IXplayCoreService b;
    public final InterfaceC639360Ovj c;
    public final InterfaceC1467410oBE d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC644810PAu
    public final ViewGroup LIZ() {
        return this.a.LIZ();
    }

    @Override // X.InterfaceC644810PAu
    public final Observable<Unit> LIZJ() {
        return this.c.LIZJ();
    }

    @Override // X.InterfaceC644810PAu
    public final Observable<InterfaceC644720PAl> LIZLLL() {
        return this.b.LJJLIL();
    }

    @Override // X.InterfaceC644810PAu
    public final ViewGroup LJII() {
        return this.a.LJFF();
    }

    @Override // X.InterfaceC644810PAu
    public final Boolean LJJZ() {
        return this.b.LJJZ();
    }

    @Override // X.InterfaceC644810PAu
    public final String getRtcExtInfo() {
        return this.b.getRtcExtInfo();
    }

    @Override // X.InterfaceC644810PAu
    public final Rect LIZIZ() {
        Rect rectLIZIZ = this.c.LIZIZ();
        if (rectLIZIZ != null) {
            Rect rect = new Rect(rectLIZIZ);
            this.a.LJFF().offsetDescendantRectToMyCoords(this.c.LIZLLL(), rect);
            return rect;
        }
        return null;
    }

    @Override // X.InterfaceC644810PAu
    public final Rect LJIIIIZZ() {
        InteractPlayView interactPlayViewLJFF = this.a.LJFF();
        return new Rect(0, 0, interactPlayViewLJFF.getWidth(), interactPlayViewLJFF.getHeight());
    }

    @Override // X.InterfaceC644810PAu
    public final Rect LJFF() {
        C1477500oRV startParams = this.b.getStartParams();
        if (startParams == null) {
            return null;
        }
        ViewGroup viewGroupLJII = this.a.LJII();
        return C1467060oAf.LIZ(new C1467120oAl(viewGroupLJII.getWidth(), viewGroupLJII.getHeight()), new C1467120oAl(startParams.LJ, startParams.LJFF));
    }

    public C1467040oAd(InterfaceC1467050oAe containerImpl, IXplayCoreService xplayCoreService, InterfaceC639360Ovj littleWindowService, C1461840o2F xplayInternalContext, InterfaceC1467410oBE xplayMessageService) {
        Intrinsics.checkNotNullParameter(containerImpl, "containerImpl");
        Intrinsics.checkNotNullParameter(xplayCoreService, "xplayCoreService");
        Intrinsics.checkNotNullParameter(littleWindowService, "littleWindowService");
        Intrinsics.checkNotNullParameter(xplayInternalContext, "xplayInternalContext");
        Intrinsics.checkNotNullParameter(xplayMessageService, "xplayMessageService");
        this.a = containerImpl;
        this.b = xplayCoreService;
        this.c = littleWindowService;
        this.d = xplayMessageService;
    }
}
