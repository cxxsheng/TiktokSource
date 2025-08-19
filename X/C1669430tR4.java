package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;

/* renamed from: X.0tR4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669430tR4 {
    public static final float LIZ = ABManager.getInstance().getIntValue(true, "feed_long_press_hot_area_opt", 31744, 0);
    public static final float LIZIZ = ABManager.getInstance().getFloatValue(true, "feed_long_press_hot_area_opt_cm", 31744, 0.0f);
    public static int LIZJ;

    public static boolean LIZJ() {
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if ((!iFoldCommonServiceDelegate.isFoldDevice() || iFoldCommonServiceDelegate.getFoldStatus() != 3 || iFoldCommonServiceDelegate.getFoldType() != 2) && !IPadCommonServiceDelegate.INSTANCE.LJII()) {
            return false;
        }
        return true;
    }

    public static int LIZIZ(Context context) {
        FragmentActivity fragmentActivity;
        int i;
        C0XZ2 value;
        int screenWidth = ScreenUtils.getScreenWidth(context);
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.LJIILL(fragmentActivity, null) && iPadMultiScreenDelegate.LJIIJ(null)) {
                LiveData<C0XZ2> liveDataLJJI = iPadMultiScreenDelegate.LJJI(fragmentActivity);
                if (liveDataLJJI != null && (value = liveDataLJJI.getValue()) != null) {
                    i = value.LIZ;
                } else {
                    i = 0;
                }
                return screenWidth - i;
            }
            return screenWidth;
        }
        return screenWidth;
    }

    public static float LIZ(float f, Context context) {
        if (context == null) {
            return 0.0f;
        }
        return (f / 2.54f) * context.getResources().getDisplayMetrics().xdpi;
    }
}
