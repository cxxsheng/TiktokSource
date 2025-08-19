package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0QaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677050QaK {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(int i, FragmentActivity fragmentActivity) {
        Object objCreateFailure;
        Object obj = null;
        try {
            Nita nita = Nita.INSTANCE;
            nita.getClass();
            if (!Nita.LJIIJJI(i, null, "PlayletTabNitaView") || fragmentActivity == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) nita.getNitaView("PlayletTabNitaView"), i, fragmentActivity, false, 4, null);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.tab.v.PlayletTabNitaViewManager", "gprev", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (View) obj;
    }
}
