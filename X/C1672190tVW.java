package X;

import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.QBindState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tVW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672190tVW {
    public static final boolean LIZ(QIPresenter qIPresenter, QUIManager qUIManager, InterfaceC818090VwK interfaceC818090VwK, QBindState bindFuncState) {
        Intrinsics.checkNotNullParameter(qIPresenter, "<this>");
        Intrinsics.checkNotNullParameter(bindFuncState, "bindFuncState");
        if (qUIManager == null || interfaceC818090VwK != null || !qUIManager.getInnerCheckBindState()) {
            return true;
        }
        int i = C1672200tVX.LIZ[bindFuncState.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (qUIManager.getHasSyncBind()) {
                return false;
            }
        } else if (!qUIManager.getHasSyncBind()) {
            return false;
        }
        return true;
    }
}
