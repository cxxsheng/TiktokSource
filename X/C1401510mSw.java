package X;

import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* renamed from: X.0mSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401510mSw {
    public static boolean LIZ() {
        if (UIUtils.getScreenHeight(AppContextManager.INSTANCE.getApplicationContext()) >= DuxUnitExtensionKt.dp2px(OpenOptimizeTakePhotoMaxW.OPTION_W)) {
            return true;
        }
        return false;
    }
}
