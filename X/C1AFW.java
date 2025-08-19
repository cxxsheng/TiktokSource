package X;

import io.reactivex.Observable;

/* renamed from: X.1AFW, reason: invalid class name */
/* loaded from: classes42.dex */
public interface C1AFW<Item, Response, ReqParam> extends InterfaceC2180421AEz<Item> {
    void LIZ(boolean z, boolean z2);

    Observable<C1ADX> LIZJ();

    void LJ(int i);

    C1ADX LJIIJJI();

    Response LJIIL();

    boolean LJIILIIL();

    C1ADX LJIILLIIL();

    Observable<C1ADX> LJIIZILJ();

    C1AF4<Item> beginTransaction();

    Observable<C1ADO<ReqParam>> getStatus();

    void retry();
}
