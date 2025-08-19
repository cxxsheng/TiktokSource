package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("search_widget_vivo_width_optimize")
/* renamed from: X.017e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3235017e {
    public static final float LIZ;

    static {
        Object objCreateFailure;
        float fFloatValue = 0.85f;
        try {
            objCreateFailure = Float.valueOf(SettingsManager.getInstance().getFloatValue("search_widget_vivo_width_optimize", 0.85f));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.api.abs1.SearchWidgetVivoWidthOptimizeSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Float f = (Float) objCreateFailure;
        if (f != null) {
            fFloatValue = f.floatValue();
        }
        LIZ = fFloatValue;
    }
}
