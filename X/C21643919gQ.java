package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.cocreate.panel.data.VerifyModel;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21643919gQ extends C21644119gS<VerifyModel> {
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // X.C21644119gS
    public final void LIZIZ() {
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
    }

    @Override // X.InterfaceC23649098i
    public final void unBind() {
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
        this.b.clear();
    }

    @Override // X.C21644119gS
    public final boolean LIZ() {
        C21644419gV c21644419gV = C21644519gW.LIZ;
        C21644419gV c21644419gV2 = C21644519gW.LIZ;
        if (c21644419gV2 == null) {
            return true;
        }
        return Intrinsics.areEqual(c21644419gV2.LIZLLL(), Boolean.TRUE);
    }

    @Override // X.C21644119gS
    public final long LIZLLL() {
        Long lLIZJ;
        C21644419gV c21644419gV = C21644519gW.LIZ;
        C21644419gV c21644419gV2 = C21644519gW.LIZ;
        if (c21644419gV2 != null && (lLIZJ = c21644419gV2.LIZJ()) != null) {
            return lLIZJ.longValue();
        }
        return 1000L;
    }
}
