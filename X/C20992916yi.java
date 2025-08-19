package X;

import Y.AActionS602S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20992916yi extends AbstractC20952916sG {
    public final IRoom b;
    public final C20991216yR c;
    public final CompositeDisposable d;

    @Override // X.InterfaceC20862716di
    public final C20991216yR LJLJLJ() {
        return this.c;
    }

    public C20992916yi(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.b = room;
        this.c = new C20991216yR(this.b);
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS602S0100000_43(this, 23)), compositeDisposable);
    }
}
