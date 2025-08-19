package X;

import com.bytedance.ies.ugc.aweme.interest.uploader.image.UploadException;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745990T7y implements InterfaceC21424818mB {
    public final /* synthetic */ List<String> LIZ;
    public final /* synthetic */ Continuation<List<C0G9J>> LIZIZ;

    @Override // X.InterfaceC21424818mB
    public final void LIZ() {
    }

    @Override // X.InterfaceC21424818mB
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC21424818mB
    public final void LJFF(int i) {
        CollectionsKt___CollectionsKt.getOrNull(this.LIZ, i);
    }

    @Override // X.InterfaceC21424818mB
    public final void LIZJ(List<C0G9J> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Continuation<List<C0G9J>> continuation = this.LIZIZ;
        Result.m1866constructorimpl(response);
        continuation.resumeWith(response);
    }

    @Override // X.InterfaceC21424818mB
    public final void LJ(UploadException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Continuation<List<C0G9J>> continuation = this.LIZIZ;
        Object objCreateFailure = ResultKt.createFailure(exception);
        Result.m1866constructorimpl(objCreateFailure);
        continuation.resumeWith(objCreateFailure);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C745990T7y(List<String> list, Continuation<? super List<C0G9J>> continuation) {
        this.LIZ = list;
        this.LIZIZ = continuation;
    }
}
