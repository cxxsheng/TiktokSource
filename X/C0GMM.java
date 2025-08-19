package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMM {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0GMM(Function0<Unit> deletePortraitModel, Function0<Unit> dismiss, Function1<? super Boolean, Unit> enterChoosePhotoPage) {
        Intrinsics.checkNotNullParameter(deletePortraitModel, "deletePortraitModel");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(enterChoosePhotoPage, "enterChoosePhotoPage");
        this.LIZ = deletePortraitModel;
        this.LIZIZ = dismiss;
        this.LIZJ = enterChoosePhotoPage;
    }
}
