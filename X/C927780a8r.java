package X;

import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0a8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927780a8r {
    public static final void LIZ(WidgetManager widgetManager, Fragment fragment) {
        Unit unit;
        if (widgetManager == null) {
            unit = null;
        } else {
            try {
                widgetManager.removeFromFragmentManager(null, fragment);
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.FeedViewHolderMemLeakOptUtilsKt", "detachFromFragment", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(unit);
        if (widgetManager != null) {
            widgetManager.setContentView(null);
        }
    }
}
