package X;

import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21063417Ob implements InterfaceC21063317Oa, C07VH {
    public final BehaviorSubject<C17WK> a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21063317Oa
    public final Observable<C17WK> observeCoreRoomInfo() {
        return this.a;
    }

    public C21063417Ob() {
        BehaviorSubject<C17WK> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.a = behaviorSubjectCreate;
    }
}
