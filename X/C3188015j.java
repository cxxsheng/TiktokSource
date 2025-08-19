package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("jianying_back_douyin")
/* renamed from: X.015j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3188015j {
    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
    public static Map LIZ() {
        HashMap map = new HashMap();
        String stringValue = SettingsManager.getInstance().getStringValue("jianying_back_douyin", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (stringValue.length() > 0) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            map.put("back_douyin_group", stringValue);
            ?? r1 = Unit.INSTANCE;
            callResult.value = r1;
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = r1;
            }
            callScope.getCallResult();
        }
        return map;
    }
}
