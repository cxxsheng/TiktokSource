package X;

import android.view.Window;
import com.bytedance.common.utility.DeviceUtils;
import com.gyf.barlibrary.FlymeOSStatusBarFontUtils;
import com.gyf.barlibrary.OSUtils;

/* renamed from: X.1AbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186791AbS {
    public static final void LIZ(Window window, boolean z) {
        C346430DbK.LIZ.getClass();
        C346430DbK.LIZIZ(window, z);
        if (OSUtils.isMIUI6Later()) {
            DeviceUtils.setMiuiStatusBarDarkMode(z, window);
        }
        if (OSUtils.isFlymeOS4Later()) {
            FlymeOSStatusBarFontUtils.setStatusBarDarkIcon(window, z);
        }
    }
}
