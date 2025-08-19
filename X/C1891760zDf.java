package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891760zDf implements InterfaceC1870270yf0 {
    public static final C1891760zDf LIZ = new C1891760zDf();

    public final int LIZ() {
        return AppContextManager.INSTANCE.getAppId();
    }

    public final String LIZJ() {
        return AppContextManager.INSTANCE.getBussinessVersionName();
    }

    public final String LIZLLL() {
        return AppContextManager.INSTANCE.getChannel();
    }

    public final long LJFF() {
        return AppContextManager.INSTANCE.getUpdateVersionCode();
    }

    public final String LJ() {
        String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
        Intrinsics.checkNotNullExpressionValue(strCurrentSkinName, "currentSkinName(...)");
        return strCurrentSkinName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "douyin";
        }
        return (String) callScope.getCallResult().value;
    }
}
