package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMN {
    public final Function1<String, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;
    public final Function1<AiPortraitModelStruct, Unit> LIZLLL;
    public final Function1<String, Unit> LJ;

    public C0GMN(Function0 dismiss, Function1 deletePortraitModel, Function1 enterChoosePhotoPage, Function1 retryPortraitModel, Function1 selectDefaultPortrait) {
        Intrinsics.checkNotNullParameter(deletePortraitModel, "deletePortraitModel");
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(enterChoosePhotoPage, "enterChoosePhotoPage");
        Intrinsics.checkNotNullParameter(retryPortraitModel, "retryPortraitModel");
        Intrinsics.checkNotNullParameter(selectDefaultPortrait, "selectDefaultPortrait");
        this.LIZ = deletePortraitModel;
        this.LIZIZ = dismiss;
        this.LIZJ = enterChoosePhotoPage;
        this.LIZLLL = retryPortraitModel;
        this.LJ = selectDefaultPortrait;
    }
}
