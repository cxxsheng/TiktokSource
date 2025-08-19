package com.bytedance.android.live.uikit.base;

import com.bytedance.android.livesdk.paas.HostInfoPresenter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;

/* loaded from: classes47.dex */
public class LiveFlavorUtils {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean isDouyin;
    public static final boolean isDouyinOnly;
    public static final boolean isDouyinOrHuoshan;
    public static final boolean isDylite;
    public static final boolean isHuoshan;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Boolean] */
    static {
        HostInfoPresenter hostInfoPresenter = HostInfoPresenter.INSTANCE;
        isDouyin = hostInfoPresenter.isDouyin();
        isHuoshan = hostInfoPresenter.isHuoshan();
        isDylite = hostInfoPresenter.isDouyinLite();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        LIZ = ((Boolean) callScope.getCallResult().value).booleanValue();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Boolean.FALSE;
        }
        LIZIZ = ((Boolean) callScope2.getCallResult().value).booleanValue();
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            callScope3.getCallResult().value = Boolean.FALSE;
        }
        LIZJ = ((Boolean) callScope3.getCallResult().value).booleanValue();
        CallScope callScope4 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope4.getHasMatched()) {
            callScope4.getCallResult().value = Unit.INSTANCE;
        }
        callScope4.getCallResult();
        isDouyinOrHuoshan = HostInfoPresenter.LIZIZ();
        isDouyinOnly = HostInfoPresenter.LIZ();
    }
}
