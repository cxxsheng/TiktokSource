package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aweme_luckydog_api.settings.UgTaskPageData;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;

@SettingsKey("aweme_lite_task_tab_ug")
/* renamed from: X.0fry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147950fry {
    public static final C1147950fry LIZ = new C1147950fry();

    @Group("兜底配置")
    public static final UgTaskPageData LIZIZ;

    @JvmStatic
    public static final UgTaskPageData LIZ() {
        try {
            IABParcelWrapperService.LIZ.getClass();
            IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
            UgTaskPageData ugTaskPageData = LIZIZ;
            UgTaskPageData ugTaskPageData2 = (UgTaskPageData) iABParcelWrapperServiceLIZ.LIZ(C1147950fry.class, UgTaskPageData.class, ugTaskPageData, true);
            if (ugTaskPageData2 == null) {
                return (UgTaskPageData) SettingsManager.getInstance().getValueSafely("aweme_lite_task_tab_ug", UgTaskPageData.class, ugTaskPageData);
            }
            return ugTaskPageData2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe130.set1.tas56", "con", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZIZ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        String[] strArr = new String[0];
        String[] strArr2 = new String[0];
        String[] strArr3 = new String[0];
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        LIZIZ = new UgTaskPageData(false, 0L, true, map, map2, strArr, strArr2, strArr3, true, ((Boolean) callScope.getCallResult().value).booleanValue());
    }
}
