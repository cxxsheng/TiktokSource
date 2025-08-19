package X;

import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314170CDc implements C0CCE {
    public final BehaviorSubject<C0C5M> LIZIZ;
    public final BehaviorSubject<C0C5M> LIZJ;
    public final BehaviorSubject<Integer> LIZLLL;
    public final BehaviorSubject LJ;
    public final BehaviorSubject LJFF;
    public C0C5M LJI;
    public final BehaviorSubject<C314160CDb> LJII;
    public final BehaviorSubject LJIIIIZZ;
    public final BehaviorSubject<C314160CDb> LJIIIZ;
    public final BehaviorSubject LJIIJ;

    @Override // X.C0CCE
    public final BehaviorSubject LJJIIJ() {
        return this.LJ;
    }

    @Override // X.C0CCE
    public final BehaviorSubject ej() {
        return this.LJFF;
    }

    @Override // X.C0CCE
    public final BehaviorSubject fj() {
        return this.LJIIJ;
    }

    @Override // X.C0CCE
    public final C0C5M ij() {
        return this.LJI;
    }

    @Override // X.C0CCE
    public final BehaviorSubject jj() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0CCE
    public final C0C5M LJJIII() {
        C0C5M value = this.LIZIZ.getValue();
        if (value == null) {
            return new C0C5M(0, (List) null, 0, (ClientUIInfo) null, 28);
        }
        return value;
    }

    @Override // X.C0CCE
    public final int aj() {
        Integer value = this.LIZLLL.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 2;
    }

    @Override // X.C0CCE
    public final C0C5M bj() {
        C0C5M value = this.LIZJ.getValue();
        if (value == null) {
            return new C0C5M(0, (List) null, 0, (ClientUIInfo) null, 28);
        }
        return value;
    }

    @Override // X.C0CCE
    public final boolean kj() {
        List<Integer> list = LJJIII().LIZIZ;
        if (list != null) {
            return list.contains(4);
        }
        return false;
    }

    @Override // X.C0CCE
    public final void reset() {
        this.LJI = LJJIII();
        gj(new C0C5M(0, (List) null, 0, (ClientUIInfo) null, 28));
        cj(new C0C5M(0, (List) null, 0, (ClientUIInfo) null, 28));
        dj(new C314160CDb(0, 0, true, 2));
        hj(new C314160CDb(0, 0, true, 2));
    }

    @Override // X.C0CCE
    public final void cj(C0C5M c0c5m) {
        C0C5M value = c0c5m;
        Intrinsics.checkNotNullParameter(value, "value");
        BehaviorSubject<C0C5M> behaviorSubject = this.LIZJ;
        C0CCE.LIZ.getClass();
        if (!C0AYI.LIZIZ.contains(Integer.valueOf(value.LIZ))) {
            value = new C0C5M(0, (List) null, 0, (ClientUIInfo) null, 28);
        }
        behaviorSubject.onNext(value);
    }

    @Override // X.C0CCE
    public final void dj(C314160CDb value) {
        Intrinsics.checkNotNullParameter(value, "value");
        BehaviorSubject<C314160CDb> behaviorSubject = this.LJII;
        C0CCE.LIZ.getClass();
        if (!C0AYI.LIZIZ.contains(Integer.valueOf(value.LIZ))) {
            value = new C314160CDb(0, 0, value.LIZJ, 2);
        }
        behaviorSubject.onNext(value);
    }

    @Override // X.C0CCE
    public final void gj(C0C5M c0c5m) {
        C0C5M value = c0c5m;
        Intrinsics.checkNotNullParameter(value, "value");
        BehaviorSubject<C0C5M> behaviorSubject = this.LIZIZ;
        C0CCE.LIZ.getClass();
        if (!C0AYI.LIZIZ.contains(Integer.valueOf(value.LIZ))) {
            value = new C0C5M(0, (List) null, 0, (ClientUIInfo) null, 28);
        }
        behaviorSubject.onNext(value);
    }

    @Override // X.C0CCE
    public final void hj(C314160CDb value) {
        Intrinsics.checkNotNullParameter(value, "value");
        BehaviorSubject<C314160CDb> behaviorSubject = this.LJIIIZ;
        C0CCE.LIZ.getClass();
        if (!C0AYI.LIZIZ.contains(Integer.valueOf(value.LIZ))) {
            value = new C314160CDb(0, 0, value.LIZJ, 2);
        }
        behaviorSubject.onNext(value);
    }

    public C314170CDc(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        BehaviorSubject<C0C5M> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C0C5M(0, (List) null, 0, (ClientUIInfo) null, 28));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZIZ = behaviorSubjectCreateDefault;
        BehaviorSubject<C0C5M> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(new C0C5M(0, (List) null, 0, (ClientUIInfo) null, 28));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.LIZJ = behaviorSubjectCreateDefault2;
        BehaviorSubject<Integer> behaviorSubjectCreateDefault3 = BehaviorSubject.createDefault(2);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault3, "createDefault(...)");
        this.LIZLLL = behaviorSubjectCreateDefault3;
        this.LJ = behaviorSubjectCreateDefault;
        this.LJFF = behaviorSubjectCreateDefault3;
        BehaviorSubject<C314160CDb> behaviorSubjectCreateDefault4 = BehaviorSubject.createDefault(new C314160CDb(0, 0, false, 6));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault4, "createDefault(...)");
        this.LJII = behaviorSubjectCreateDefault4;
        this.LJIIIIZZ = behaviorSubjectCreateDefault4;
        BehaviorSubject<C314160CDb> behaviorSubjectCreateDefault5 = BehaviorSubject.createDefault(new C314160CDb(0, 0, false, 6));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault5, "createDefault(...)");
        this.LJIIIZ = behaviorSubjectCreateDefault5;
        this.LJIIJ = behaviorSubjectCreateDefault5;
    }
}
