package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04p8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1256704p8 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Boolean> LIZJ;

    public C1256704p8(Function0<Unit> imagePublishClick, Function0<Unit> saveEditClick, Function0<Boolean> isNote) {
        Intrinsics.checkNotNullParameter(imagePublishClick, "imagePublishClick");
        Intrinsics.checkNotNullParameter(saveEditClick, "saveEditClick");
        Intrinsics.checkNotNullParameter(isNote, "isNote");
        this.LIZ = imagePublishClick;
        this.LIZIZ = saveEditClick;
        this.LIZJ = isNote;
    }
}
