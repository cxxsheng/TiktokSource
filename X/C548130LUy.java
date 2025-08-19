package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0LUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548130LUy {
    public static final CoroutineScope LIZ(QViewModel qViewModel) {
        Intrinsics.checkNotNullParameter(qViewModel, "<this>");
        CoroutineScope coroutineScope = (CoroutineScope) qViewModel.getTag("QViewModel.JOB_KEY");
        if (coroutineScope != null) {
            return coroutineScope;
        }
        return (CoroutineScope) qViewModel.setTagIfAbsent("QViewModel.JOB_KEY", new C548120LUx(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain())));
    }
}
