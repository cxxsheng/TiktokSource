package X;

import android.view.View;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.messagewindow.business.card.BottomRightCommonCard;
import com.bytedance.android.live.room.api.messagewindow.anim.CardAnimState;
import com.bytedance.android.live.room.api.messagewindow.anim.CardAnimType;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService;
import com.bytedance.android.livesdkapi.interact.IAbsCardWindow;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sHY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1625090sHY implements InterfaceC1625070sHW, InterfaceC1625260sHp, IAbsCardWindow, InterfaceC1625120sHb {
    public final DataCenter a;
    public final Object b;
    public final int c;
    public final C1625100sHZ d;
    public final MsgWindowPosition e;
    public CardConstraint f;
    public boolean g;
    public View h;
    public boolean i;
    public boolean j;
    public final C903430ZPm k;
    public AbstractC1625210sHk l;

    @Override // X.InterfaceC1625110sHa
    public final InterfaceC1624080sFv LIZ() {
        return this.d.LIZ();
    }

    @Override // X.InterfaceC1625150sHe
    public final Observable<CardAnimState> LIZIZ() {
        return this.d.LIZIZ();
    }

    @Override // X.InterfaceC1625150sHe
    public final void LIZLLL(CardAnimType animType) {
        Intrinsics.checkNotNullParameter(animType, "animType");
        this.d.LIZLLL(animType);
    }

    @Override // X.InterfaceC1625110sHa
    public final boolean LJI() {
        return this.d.LJI();
    }

    @Override // X.InterfaceC1625110sHa
    public final void LJIIIIZZ(InterfaceC1625560sIJ<? extends InterfaceC1625070sHW> fight) {
        Intrinsics.checkNotNullParameter(fight, "fight");
        this.d.LJIIIIZZ(fight);
    }

    @Override // X.InterfaceC1625120sHb
    public final void LJIIIZ(CardConstraint newConstraint) {
        Intrinsics.checkNotNullParameter(newConstraint, "newConstraint");
        this.d.LJIIIZ(newConstraint);
    }

    @Override // X.InterfaceC1625140sHd
    public final Observable<ICardLifecycle$State> LJIIJ() {
        return this.d.LJIIJ();
    }

    @Override // X.InterfaceC1625160sHf
    public final Observable<AbstractC1625410sI4> LJIIJJI() {
        return this.d.LJIIJJI();
    }

    @Override // X.InterfaceC1625150sHe
    public final void LJIIL(CardAnimType animType) {
        Intrinsics.checkNotNullParameter(animType, "animType");
        this.d.LJIIL(animType);
    }

    @Override // X.InterfaceC1625120sHb
    public final void LJIILIIL(InterfaceC1591810rPs interfaceC1591810rPs, DataCenter dataCenter) {
        this.d.LJIILIIL(interfaceC1591810rPs, dataCenter);
    }

    @Override // X.InterfaceC1625110sHa
    public final void LJIILJJIL(InterfaceC1625680sIV interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.d.LJIILJJIL(interceptor);
    }

    @Override // X.InterfaceC1625110sHa
    public final void LJIILL(InterfaceC1624080sFv anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        this.d.LJIILL(anim);
    }

    @Override // X.InterfaceC1625110sHa
    public final InterfaceC1625560sIJ<InterfaceC1625070sHW> LJIILLIIL() {
        return this.d.LJIILLIIL();
    }

    @Override // X.InterfaceC1625170sHg
    public final Observable<AbstractC1625210sHk> LJIJ() {
        return this.d.LJIJ();
    }

    public void LJIJI(InterfaceC2508409lX interfaceC2508409lX, String str) {
    }

    @Override // X.InterfaceC1625110sHa
    public final Collection<InterfaceC1625680sIV> LJIJJ() {
        return this.d.LJIJJ();
    }

    @Override // X.InterfaceC1625110sHa
    public final Disposable LJIJJLI(long j) {
        return this.d.LJIJJLI(j);
    }

    @Override // X.InterfaceC1625140sHd
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public final ICardLifecycle$State LJ() {
        return this.d.LJ();
    }

    public boolean LJJIII() {
        return this instanceof BottomRightCommonCard;
    }

    @Override // X.InterfaceC1625160sHf
    /* renamed from: LJJIIJ, reason: merged with bridge method [inline-methods] */
    public final void LJIIZILJ(AbstractC1625410sI4 reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.d.LJIIZILJ(reason);
    }

    public void LJJIIJZLJL() {
    }

    public void LJJIIZI() {
    }

    public void LJJIJ() {
    }

    public void LJJIJIIJI() {
    }

    public void LJJIJIIJIL(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public void LJJIJLIJ(HybridCard hybridCard) {
    }

    public void LJJIL(C0AE7 c0ae7) {
    }

    @Override // X.InterfaceC1625110sHa
    public final void dismiss() {
        this.d.dismiss();
    }

    @Override // X.InterfaceC1625110sHa
    public final InterfaceC1591810rPs getRoomContext() {
        return this.d.getRoomContext();
    }

    @Override // X.InterfaceC1625110sHa
    public final void hide() {
        this.d.hide();
    }

    @Override // X.InterfaceC1625110sHa
    public final void show() {
        this.d.show();
    }

    @Override // X.InterfaceC1625070sHW
    public final AbstractC1625210sHk LJII() {
        return this.l;
    }

    public CardConstraint LJJ() {
        return this.f;
    }

    public C903430ZPm LJJII() {
        return this.k;
    }

    public void dismissWindow() {
        dismiss();
    }

    public DataCenter getDataCenter() {
        return this.a;
    }

    @Override // X.InterfaceC1625070sHW
    public final Object getIdentity() {
        return this.b;
    }

    @Override // X.InterfaceC1625070sHW
    public MsgWindowPosition getPosition() {
        return this.e;
    }

    public void showWindow() {
        show();
    }

    public CardConstraint LJJI() {
        return LJJ();
    }

    public void LJJIIZ() {
        this.g = false;
        this.i = false;
    }

    public boolean isShowingWindow() {
        return isShowing();
    }

    @Override // X.InterfaceC1625070sHW
    public final boolean isShowing() {
        if (LJ().compareTo(ICardLifecycle$State.Showed) >= 0 && LJ().compareTo(ICardLifecycle$State.Hidden) < 0) {
            return true;
        }
        return false;
    }

    public void LJJIJIL(CardConstraint cardConstraint) {
        Intrinsics.checkNotNullParameter(cardConstraint, "<set-?>");
        this.f = cardConstraint;
    }

    @Override // X.InterfaceC1625140sHd
    public final void LJFF(Object obj) {
        ICardLifecycle$State state = (ICardLifecycle$State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        this.d.LJFF(state);
    }

    public final void LJJIJL(CardConstraint constraint) {
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        LJJIJIL(constraint);
        if (this.g) {
            LJIIIZ(constraint);
        }
    }

    public AbstractC1625090sHY(DataCenter dataCenter, Object identity, int i) {
        InterfaceC1625120sHb interfaceC1625120sHbNewCardAbilityImpl;
        Intrinsics.checkNotNullParameter(identity, "identity");
        C1625100sHZ c1625100sHZ = new C1625100sHZ();
        this.a = dataCenter;
        this.b = identity;
        this.c = i;
        this.d = c1625100sHZ;
        this.e = MsgWindowPosition.BOTTOM_RIGHT;
        this.f = new CardConstraint(-2, -2);
        this.k = new C903430ZPm();
        this.l = new C1625200sHj();
        IPlatformCardService.Companion.getClass();
        IPlatformCardService iPlatformCardServiceLIZ = C1623890sFc.LIZ();
        if (iPlatformCardServiceLIZ != null) {
            interfaceC1625120sHbNewCardAbilityImpl = iPlatformCardServiceLIZ.newCardAbilityImpl(this);
        } else {
            interfaceC1625120sHbNewCardAbilityImpl = null;
        }
        c1625100sHZ.a = interfaceC1625120sHbNewCardAbilityImpl;
    }
}
