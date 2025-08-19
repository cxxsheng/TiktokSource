package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.music.MusicPlayVM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tDS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660990tDS {
    public static MusicPlayVM LIZ(FragmentActivity activity) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            objCreateFailure = (MusicPlayVM) new ViewModelProvider(activity).get(MusicPlayVM.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.mu.MusicPlayVM$Companion", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (MusicPlayVM) objCreateFailure;
    }

    public static MusicPlayVM LIZIZ(InterfaceC1660220tCD owner) {
        Object objCreateFailure;
        FragmentActivity fragmentActivityRequireActivity;
        Intrinsics.checkNotNullParameter(owner, "owner");
        try {
            if (owner instanceof C1661000tDT) {
                fragmentActivityRequireActivity = ((C1661000tDT) owner).a.requireActivity();
            } else {
                fragmentActivityRequireActivity = ((C1661010tDU) owner).a;
            }
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "if (owner is HorizonFrag…ActivityWrapper).activity");
            objCreateFailure = (MusicPlayVM) ViewModelProviders.of(fragmentActivityRequireActivity).get(MusicPlayVM.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.mu.MusicPlayVM$Companion", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (MusicPlayVM) objCreateFailure;
    }
}
