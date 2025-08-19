package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324690kT2 extends BaseListPresenter<C1325000kTX> {
    public final void LJJJJZI(String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        C1325000kTX c1325000kTX = (C1325000kTX) this.mModel;
        if (c1325000kTX != null) {
            sendRequest(1, c1325000kTX.LJIIZILJ(activityName));
        }
    }
}
