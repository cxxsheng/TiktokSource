package X;

import com.bytedance.android.live.browser.jsbridge.base.CheckDesktopGuideCanShowResultModel;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fBT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121600fBT extends AbstractC1409380mfd<C1121590fBS, CheckDesktopGuideCanShowResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        long jLongValue;
        C1121590fBS model = (C1121590fBS) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZLLL = model.LIZLLL();
        String str = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        String strLIZ = model.LIZ();
        if (strLIZ == null) {
            strLIZ = strLIZLLL;
        }
        String strLIZJ = model.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = LiveAudienceAvatarConfig.DEFAULT;
        }
        String strLIZIZ = model.LIZIZ();
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(strLIZLLL, strLIZ, str, strLIZJ, "0", StringBuilderCache.release(sb), null);
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        Long lLIZ = C200500jA.LIZ();
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 1440;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        ALambdaS952S0100000_15 aLambdaS952S0100000_15 = new ALambdaS952S0100000_15(this, 84);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, lValueOf, aLambdaS952S0100000_15);
    }
}
