package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.settings.AppLinkSettingsSelf;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0WAV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WAV {
    public static JSONObject LIZ;
    public static final List<String> LIZIZ = new ArrayList();
    public static final List<String> LIZJ = new ArrayList();

    public static JSONObject LIZ() {
        Object objCreateFailure;
        JSONObject aBSettings;
        AppLinkSettingsSelf appLinkSettingsSelf;
        if (LIZ == null) {
            try {
                IndividualManager individualManagerLIZLLL = C0W9R.LJI.LIZLLL();
                if (individualManagerLIZLLL != null && (appLinkSettingsSelf = (AppLinkSettingsSelf) individualManagerLIZLLL.obtain(AppLinkSettingsSelf.class)) != null) {
                    aBSettings = appLinkSettingsSelf.getABSettings();
                } else {
                    aBSettings = null;
                }
                LIZ = aBSettings;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ad.app65.ut.set9", "getABSettings", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                C19808612Vl.LJIIIZ("bdal_applink_settings_error", new JSONObject());
            }
        }
        JSONObject jSONObject = LIZ;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }
}
