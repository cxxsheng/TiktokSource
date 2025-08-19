package X;

import com.bytedance.kmp.gamecp.live.api.GameCpInstanceScope;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17VA, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17VA implements C07VH, C17VC {
    public final GameCpInstanceScope a;
    public final C17VG b;
    public final BehaviorSubject<C17VI> c;
    public final CompositeDisposable d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C17VC
    public final BehaviorSubject<C17VI> LIZ() {
        return this.c;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    public C17VA(GameCpInstanceScope scope, C17VG inst) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = scope;
        this.b = inst;
        C17VB.LIZ("TeamPlayRepository", "init ->>> ");
        BehaviorSubject<C17VI> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.c = behaviorSubjectCreate;
        this.d = new CompositeDisposable();
    }
}
