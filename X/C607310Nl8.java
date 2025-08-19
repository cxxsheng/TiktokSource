package X;

import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import java.io.Serializable;

/* renamed from: X.0Nl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607310Nl8 {
    public static WindowNavigationParam LIZIZ(Serializable serializable) {
        return new WindowNavigationParam(serializable, false);
    }

    public static Serializable LIZ(WindowNavigationParam windowNavigationParam, Serializable serializable) {
        if (windowNavigationParam != null) {
            if (windowNavigationParam.useLast) {
                return serializable;
            }
            return windowNavigationParam.getParam();
        }
        return null;
    }
}
