package X;

import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17VS, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17VS implements InterfaceC1643650slU, InterfaceC1480530oWO {
    public final BehaviorSubject<String> a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643650slU
    public final BehaviorSubject pt() {
        return this.a;
    }

    public C17VS() {
        BehaviorSubject<String> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.a = behaviorSubjectCreate;
    }

    @Override // X.InterfaceC1643650slU
    public final String In() {
        String value = this.a.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    @Override // X.InterfaceC1480530oWO
    public final void LJJJJ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a.onNext(content);
    }
}
