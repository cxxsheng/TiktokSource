package X;

import com.bytedance.ies.dmt.ui.toast.DmtToast;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331090kdM implements InterfaceC1331040kdH {
    public static final C1331090kdM LIZ = new C1331090kdM();

    @Override // X.InterfaceC1331040kdH
    public final Object LIZ(C1331140kdR c1331140kdR, Continuation<? super Boolean> continuation) {
        String forbidShootToastMessage = c1331140kdR.LIZJ.LIZIZ.getForbidShootToastMessage();
        if (forbidShootToastMessage != null && !StringsKt__StringsKt.isBlank(forbidShootToastMessage)) {
            DmtToast.makeNeutralToast(c1331140kdR.LIZJ.LIZ, forbidShootToastMessage, 0).show();
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }
}
