package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21039517Ew implements C17EV {
    public final C21039217Et a = new C21039217Et(null, null);

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17EV
    public final void Oi() {
        this.a.Oi();
    }

    @Override // X.C17EV
    public final PublishSubject Ta1() {
        return this.a.k;
    }

    @Override // X.C17ES
    public final void LIZ(int i) {
        this.a.LIZ(i);
    }

    @Override // X.C17ES
    public final void LIZIZ(boolean z) {
        this.a.LIZIZ(z);
    }

    @Override // X.C17ES
    public final void LIZJ(boolean z) {
        this.a.LIZJ(z);
    }

    @Override // X.C17ES
    public final void LIZLLL(boolean z) {
        this.a.LIZLLL(z);
    }

    @Override // X.C17ES
    public final void LJFF(Function1<? super C21031017Bp, Unit> function1) {
        this.a.c.p = function1;
    }

    @Override // X.C17ES
    public final void LJII(int i) {
        this.a.LJII(i);
    }

    @Override // X.C17ES
    public final void LJIIIIZZ(boolean z) {
        this.a.LJIIIIZZ(z);
    }

    @Override // X.C17ES
    public final void LJIIIZ(C21031617Bv c21031617Bv) {
        this.a.LJIIIZ(c21031617Bv);
    }

    @Override // X.C17ES
    public final void LJIIJ(int i) {
        this.a.LJIIJ(i);
    }

    @Override // X.C17ES
    public final void LJIIJJI(boolean z) {
        this.a.LJIIJJI(z);
    }

    @Override // X.C17ES
    public final void LJIILIIL(boolean z) {
        this.a.LJIILIIL(z);
    }

    @Override // X.C17ES
    public final void LJIILJJIL(C17CN c17cn) {
        this.a.LJIILJJIL(c17cn);
    }

    @Override // X.C17ES
    public final void LJIILL(boolean z) {
        this.a.LJIILL(z);
    }

    @Override // X.C17ES
    public final void LJIILLIIL(LiveMode liveMode) {
        this.a.LJIILLIIL(liveMode);
    }

    @Override // X.C17ES
    public final void LJIIZILJ(int i) {
        this.a.LJIIZILJ(i);
    }

    @Override // X.C17EV
    public final void JS(C17ET controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a.JS(controller);
    }

    @Override // X.C17EV
    public final boolean W2(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        return this.a.W2(sei);
    }

    @Override // X.C17EV
    public final C17EU db(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        return this.a.db(sei);
    }
}
