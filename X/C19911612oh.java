package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.praise.IPraiseDialogController;
import com.ss.android.ugc.aweme.praise.dialogimpl.PraiseDialogControllerDefaultImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19911612oh {
    public static final IPraiseDialogController LIZ() {
        IPraiseDialogController iPraiseDialogControllerLJIILIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPraiseDialogController.class, false);
        if (serviceFromMap != null) {
            iPraiseDialogControllerLJIILIIL = (IPraiseDialogController) serviceFromMap;
        } else {
            iPraiseDialogControllerLJIILIIL = PraiseDialogControllerDefaultImpl.LJIILIIL();
        }
        Intrinsics.checkNotNullExpressionValue(iPraiseDialogControllerLJIILIIL, "getService(...)");
        return iPraiseDialogControllerLJIILIIL;
    }
}
