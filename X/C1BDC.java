package X;

import android.graphics.Rect;
import android.view.View;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.ReplaySubject;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BDC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BDC {
    public C2205471BDi LIZ = new C2205471BDi(true, true, 4);
    public final C2205471BDi LIZIZ = new C2205471BDi(false, true, 4);
    public InterfaceC2205561BDr LIZJ = new InterfaceC2205561BDr() { // from class: X.1BDh
        @Override // X.InterfaceC2205561BDr
        public final C2205471BDi LIZ(View it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new C2205471BDi(false, false, 6);
        }
    };
    public final ReplaySubject<View> LIZLLL;
    public final PublishSubject<Object> LJ;
    public final PublishSubject<Unit> LJFF;
    public final BehaviorSubject<Rect> LJI;

    public C1BDC() {
        ReplaySubject<View> replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        this.LIZLLL = replaySubjectCreate;
        PublishSubject<Object> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJ = publishSubjectCreate;
        PublishSubject<Unit> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJFF = publishSubjectCreate2;
        BehaviorSubject<Rect> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJI = behaviorSubjectCreate;
    }
}
