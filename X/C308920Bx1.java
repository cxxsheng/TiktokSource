package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bx1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308920Bx1 {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final PublishSubject<Unit> LJIIJ;
    public final PublishSubject<Unit> LJIIJJI;
    public final PublishSubject<Unit> LJIIL;
    public final PublishSubject<Unit> LJIILIIL;
    public final PublishSubject<Unit> LJIILJJIL;
    public final PublishSubject<Unit> LJIILL;
    public final PublishSubject<Unit> LJIILLIIL;
    public final PublishSubject<Unit> LJIIZILJ;
    public final PublishSubject<Unit> LJIJ;
    public final PublishSubject<Unit> LJIJI;
    public final CompositeDisposable LJIJJ;

    public C308920Bx1() {
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIJ = publishSubjectCreate;
        PublishSubject<Unit> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIIJJI = publishSubjectCreate2;
        PublishSubject<Unit> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIIL = publishSubjectCreate3;
        PublishSubject<Unit> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJIILIIL = publishSubjectCreate4;
        PublishSubject<Unit> publishSubjectCreate5 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate5, "create(...)");
        this.LJIILJJIL = publishSubjectCreate5;
        PublishSubject<Unit> publishSubjectCreate6 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate6, "create(...)");
        this.LJIILL = publishSubjectCreate6;
        PublishSubject<Unit> publishSubjectCreate7 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate7, "create(...)");
        this.LJIILLIIL = publishSubjectCreate7;
        PublishSubject<Unit> publishSubjectCreate8 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate8, "create(...)");
        this.LJIIZILJ = publishSubjectCreate8;
        PublishSubject<Unit> publishSubjectCreate9 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate9, "create(...)");
        this.LJIJ = publishSubjectCreate9;
        PublishSubject<Unit> publishSubjectCreate10 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate10, "create(...)");
        this.LJIJI = publishSubjectCreate10;
        this.LJIJJ = new CompositeDisposable();
    }

    public final void LIZ() {
        this.LJIJJ.clear();
        this.LIZ = 0L;
        PublishSubject<Unit> publishSubject = this.LJIIJ;
        Unit unit = Unit.INSTANCE;
        publishSubject.onNext(unit);
        this.LIZIZ = 0 - this.LIZ;
        this.LJIIJJI.onNext(unit);
        this.LIZJ = 0 - this.LIZ;
        this.LJIIL.onNext(unit);
        this.LIZLLL = 0 - this.LIZ;
        this.LJIILIIL.onNext(unit);
        this.LJ = 0 - this.LIZ;
        this.LJIILJJIL.onNext(unit);
        this.LJFF = 0 - this.LIZ;
        this.LJIILL.onNext(unit);
        this.LJI = 0 - this.LIZ;
        this.LJIILLIIL.onNext(unit);
        this.LJII = 0 - this.LIZ;
        this.LJIIZILJ.onNext(unit);
        this.LJIIIIZZ = 0 - this.LIZ;
        this.LJIJ.onNext(unit);
        this.LJIIIZ = 0 - this.LIZ;
        this.LJIJI.onNext(unit);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadDurationMonitorData(clickTimeInMillis=");
        sb.append(this.LIZ);
        sb.append(", startGameApiRequest=");
        sb.append(this.LIZIZ);
        sb.append(", startGameApiSucccess=");
        sb.append(this.LIZJ);
        sb.append(", receivedStartGameMsg=");
        sb.append(this.LIZLLL);
        sb.append(", startGameStateMachineTransition=");
        sb.append(this.LJ);
        sb.append(", receivedSwitchSceneMsg=");
        sb.append(this.LJFF);
        sb.append(", startSwitchScene=");
        sb.append(this.LJI);
        sb.append(", switchSceneSuccess=");
        sb.append(this.LJII);
        sb.append(", uiRenderStart=");
        sb.append(this.LJIIIIZZ);
        sb.append(", uiRenderEnd=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
