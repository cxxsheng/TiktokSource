package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@SettingsKey("follow_relation_tab_hide_count")
/* renamed from: X.015o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3193015o {
    static {
        SettingsManager.getInstance().getBooleanValue("follow_relation_tab_hide_count", true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue() && C3192015n.LIZ) {
            return false;
        }
        return true;
    }
}
