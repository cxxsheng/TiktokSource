package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import org.json.JSONObject;

/* renamed from: X.0fok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145950fok {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        if (!(topActivity instanceof AppMonitor.IHomeActivity) && !GoldBoosterDowngradeImpl.LIZ().enableTaskPageViewFrameOpt()) {
            topActivity.finish();
        } else {
            GoldBoosterDowngradeImpl.LIZ().tryHideMoneyGrowthFragment();
        }
    }

    public static BridgeResult LIZIZ(int i, JSONObject jSONObject, String str) {
        if (i == 1) {
            return BridgeResult.Companion.createSuccessResult(jSONObject, str);
        }
        if (i == 0) {
            return BridgeResult.Companion.createErrorResult(str, jSONObject);
        }
        BridgeResult bridgeResultCreateSuccessResult = BridgeResult.Companion.createSuccessResult(jSONObject, str);
        bridgeResultCreateSuccessResult.setCode(i);
        return bridgeResultCreateSuccessResult;
    }
}
