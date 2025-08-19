package X;

import com.bytedance.ies.ugc.aweme.book.book.optimize.AbsRequestManager;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [Response] */
/* renamed from: X.103m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192263103m<Response> implements InterfaceC192256103f<Response> {
    public final /* synthetic */ AbsRequestManager<Response> LIZ;

    public C192263103m(AbsRequestManager<Response> absRequestManager) {
        this.LIZ = absRequestManager;
    }

    @Override // X.InterfaceC192256103f
    public final void onNext(Response response) {
        AbsRequestManager<Response> absRequestManager = this.LIZ;
        absRequestManager.LIZJ = false;
        ((BehaviorSubject) absRequestManager.LIZIZ.getValue()).onNext(new C09I9(response));
    }

    @Override // X.InterfaceC192256103f
    public final void onError(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        AbsRequestManager<Response> absRequestManager = this.LIZ;
        absRequestManager.LIZJ = false;
        ((BehaviorSubject) absRequestManager.LIZIZ.getValue()).onNext(new C09IA(new Exception(error.getMessage())));
    }
}
