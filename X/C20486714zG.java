package X;

import android.app.Activity;
import android.widget.FrameLayout;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;

/* renamed from: X.14zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20486714zG {
    public static final /* synthetic */ int LIZ = 0;

    public static FrameLayout.LayoutParams LIZ(C20487514zO c20487514zO) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        LuckyDogLogger.i("PositionUtils", "analyseLayoutParams() called;");
        layoutParams.gravity = 19;
        if (c20487514zO == null) {
            LuckyDogLogger.i("PositionUtils", "analyseLayoutParams() position 为空，走默认;");
            return layoutParams;
        }
        int iLJ = c20487514zO.LJ();
        int iLIZLLL = c20487514zO.LIZLLL();
        int iLIZ = c20487514zO.LIZ();
        int iLIZIZ = c20487514zO.LIZIZ();
        if (iLJ != -1) {
            layoutParams.gravity = 48;
            iLIZ = 0;
        } else if (iLIZ != -1) {
            layoutParams.gravity = 80;
            iLJ = 0;
        } else {
            layoutParams.gravity = 17;
            iLJ = 0;
            iLIZ = 0;
        }
        if (iLIZIZ != -1) {
            layoutParams.gravity |= 3;
            iLIZLLL = 0;
        } else if (iLIZLLL != -1) {
            layoutParams.gravity |= 5;
            iLIZIZ = 0;
        } else {
            layoutParams.gravity |= 3;
            iLIZIZ = 0;
            iLIZLLL = 0;
        }
        Activity topActivity = LifecycleSDK.getTopActivity();
        if (topActivity == null) {
            LuckyDogApiConfigManager.INSTANCE.getClass();
            ILuckyDogAppConfig iLuckyDogAppConfig = LuckyDogApiConfigManager.LJFF;
            if (iLuckyDogAppConfig != null) {
                topActivity = iLuckyDogAppConfig.getTopActivity();
            } else {
                topActivity = null;
            }
        }
        layoutParams.setMargins((int) UIUtils.dip2Px(topActivity, iLIZIZ), (int) UIUtils.dip2Px(topActivity, iLJ), (int) UIUtils.dip2Px(topActivity, iLIZLLL), (int) UIUtils.dip2Px(topActivity, iLIZ));
        return layoutParams;
    }
}
