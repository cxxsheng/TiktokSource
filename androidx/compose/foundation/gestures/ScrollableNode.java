package androidx.compose.foundation.gestures;

import X.C0EX3;
import X.C0F47;
import X.C0FKA;
import X.C0FKC;
import X.C0FLE;
import X.C0FLH;
import X.C371040EZv;
import X.C371490Eae;
import X.C371620Ear;
import X.C371700Eaz;
import X.C371740Eb3;
import X.C384680Evv;
import X.C390100FBd;
import X.C961110b0c;
import X.InterfaceC370670EYk;
import X.InterfaceC371120Ea3;
import X.InterfaceC371170Ea8;
import X.InterfaceC371300EaL;
import X.InterfaceC371310EaM;
import X.InterfaceC371500Eaf;
import X.InterfaceC371540Eaj;
import X.InterfaceC372170Ebk;
import X.InterfaceC372900Ecv;
import android.view.KeyEvent;
import androidx.compose.foundation.FocusedBoundsObserverNode;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class ScrollableNode extends C0FKA implements C0FLH, InterfaceC372170Ebk, InterfaceC372900Ecv, C0FLE {
    public final ContentInViewNode A;
    public final C371490Eae B;
    public final ScrollableGesturesNode C;
    public InterfaceC371170Ea8 p;
    public Orientation q;
    public InterfaceC371310EaM r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5065t;
    public InterfaceC371540Eaj u;
    public InterfaceC370670EYk v;
    public final NestedScrollDispatcher w;
    public final C371620Ear x;
    public final ScrollingLogic y;
    public final ScrollableNestedScrollConnection z;

    @Override // X.C0FLE
    public final boolean LJLIIIL(KeyEvent keyEvent) {
        return false;
    }

    @Override // X.C0FLH
    public final void LJLLI() {
        InterfaceC371120Ea3 interfaceC371120Ea3 = (InterfaceC371120Ea3) C390100FBd.LIZ(this, CompositionLocalsKt.LJ);
        this.x.LIZ = new C384680Evv(new C961110b0c(interfaceC371120Ea3));
    }

    @Override // X.C0FK7
    public final void LJLZ() {
        InterfaceC371120Ea3 interfaceC371120Ea3 = (InterfaceC371120Ea3) C390100FBd.LIZ(this, CompositionLocalsKt.LJ);
        this.x.LIZ = new C384680Evv(new C961110b0c(interfaceC371120Ea3));
        C0FKC.LIZ(this, new ALambdaS839S0100000_8(this, 17));
    }

    @Override // X.InterfaceC372900Ecv
    public final void LJLJJI(InterfaceC371500Eaf interfaceC371500Eaf) {
        interfaceC371500Eaf.LIZIZ(false);
    }

    @Override // X.C0FLE
    public final boolean LJL(KeyEvent keyEvent) {
        float f;
        long jLIZ;
        float f2;
        if (!this.s) {
            return false;
        }
        if ((!C371700Eaz.LIZ(C371040EZv.LIZ(keyEvent.getKeyCode()), C371700Eaz.LJIIJJI) && !C371700Eaz.LIZ(C371040EZv.LIZ(keyEvent.getKeyCode()), C371700Eaz.LJIIJ)) || C371740Eb3.LIZ(keyEvent) != 2 || keyEvent.isCtrlPressed()) {
            return false;
        }
        ScrollingLogic scrollingLogic = this.y;
        if (this.q == Orientation.Vertical) {
            int iLIZIZ = C0F47.LIZIZ(this.A.w);
            if (C371700Eaz.LIZ(C371040EZv.LIZ(keyEvent.getKeyCode()), C371700Eaz.LJIIJ)) {
                f2 = iLIZIZ;
            } else {
                f2 = -iLIZIZ;
            }
            jLIZ = C0EX3.LIZ(0.0f, f2);
        } else {
            int i = (int) (this.A.w >> 32);
            if (C371700Eaz.LIZ(C371040EZv.LIZ(keyEvent.getKeyCode()), C371700Eaz.LJIIJ)) {
                f = i;
            } else {
                f = -i;
            }
            jLIZ = C0EX3.LIZ(f, 0.0f);
        }
        BuildersKt__Builders_commonKt.launch$default(LJLLJ(), null, null, new ScrollableNode$onKeyEvent$1$1(scrollingLogic, jLIZ, null), 3, null);
        return true;
    }

    public ScrollableNode(InterfaceC371170Ea8 interfaceC371170Ea8, Orientation orientation, InterfaceC371310EaM interfaceC371310EaM, boolean z, boolean z2, InterfaceC371540Eaj interfaceC371540Eaj, InterfaceC370670EYk interfaceC370670EYk, InterfaceC371300EaL interfaceC371300EaL) {
        this.p = interfaceC371170Ea8;
        this.q = orientation;
        this.r = interfaceC371310EaM;
        this.s = z;
        this.f5065t = z2;
        this.u = interfaceC371540Eaj;
        this.v = interfaceC370670EYk;
        NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
        this.w = nestedScrollDispatcher;
        C371620Ear c371620Ear = new C371620Ear(new C384680Evv(new C961110b0c(ScrollableKt.LJFF)));
        this.x = c371620Ear;
        InterfaceC371170Ea8 interfaceC371170Ea82 = this.p;
        Orientation orientation2 = this.q;
        InterfaceC371310EaM interfaceC371310EaM2 = this.r;
        boolean z3 = this.f5065t;
        InterfaceC371540Eaj interfaceC371540Eaj2 = this.u;
        ScrollingLogic scrollingLogic = new ScrollingLogic(interfaceC371170Ea82, orientation2, interfaceC371310EaM2, z3, interfaceC371540Eaj2 == null ? c371620Ear : interfaceC371540Eaj2, nestedScrollDispatcher);
        this.y = scrollingLogic;
        ScrollableNestedScrollConnection scrollableNestedScrollConnection = new ScrollableNestedScrollConnection(scrollingLogic, this.s);
        this.z = scrollableNestedScrollConnection;
        ContentInViewNode contentInViewNode = new ContentInViewNode(this.q, this.p, this.f5065t, interfaceC371300EaL);
        LLFF(contentInViewNode);
        this.A = contentInViewNode;
        C371490Eae c371490Eae = new C371490Eae(this.s);
        LLFF(c371490Eae);
        this.B = c371490Eae;
        LLFF(new NestedScrollNode(scrollableNestedScrollConnection, nestedScrollDispatcher));
        LLFF(new FocusTargetNode());
        LLFF(new BringIntoViewResponderNode(contentInViewNode));
        LLFF(new FocusedBoundsObserverNode(new ALambdaS892S0100000_8(this, 15)));
        ScrollableGesturesNode scrollableGesturesNode = new ScrollableGesturesNode(scrollingLogic, this.q, this.s, nestedScrollDispatcher, this.v);
        LLFF(scrollableGesturesNode);
        this.C = scrollableGesturesNode;
    }
}
