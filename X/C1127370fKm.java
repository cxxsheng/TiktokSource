package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@SettingsKey("luckydog_pendant_ug_config")
/* renamed from: X.0fKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127370fKm {

    @Group("兜底配置")
    public static final C1127380fKn LIZ;
    public static final C1127380fKn LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, X.0fKn] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new C1127380fKn(true, false, new String[]{"homepage.recommend", "homepage.follow", "homepage.nearby", "detail", "search.general", "search.video", "friend", "nearby"}, new String[]{"anti_addiction"});
        }
        C1127380fKn c1127380fKn = (C1127380fKn) callScope.getCallResult().value;
        LIZ = c1127380fKn;
        LIZIZ = (C1127380fKn) SettingsManager.getInstance().getValueSafely("luckydog_pendant_ug_config", C1127380fKn.class, c1127380fKn);
    }
}
