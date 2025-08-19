package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

@SettingsKey("share_use_album")
/* renamed from: X.01HE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HE {

    @Group("兜底配置")
    public static final C01HD LIZ;
    public static final C01HD LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Boolean.TRUE;
        }
        C01HD c01hd = new C01HD(zBooleanValue, ((Boolean) callScope2.getCallResult().value).booleanValue());
        LIZ = c01hd;
        LIZIZ = (C01HD) SettingsManager.getInstance().getValueSafely("share_use_album", C01HD.class, c01hd);
    }
}
