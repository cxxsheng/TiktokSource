package X;

import Y.ACallableS405S0100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TTv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C751680TTv extends C0TU4 {
    public final List<VideoImageExtractBean> LJFF;

    @Override // X.C0TU9
    public String LIZ() {
        return "extract_movie";
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return C751570TTk.LIZLLL(this.LJFF);
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Task.callInBackground(new ACallableS405S0100000_18(this, 14)).continueWith(new AContinuationS304S0200000_18(listener, this, 17));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C751680TTv(Application application, List<VideoImageExtractBean> list) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.LJFF = list;
    }
}
