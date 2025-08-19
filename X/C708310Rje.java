package X;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* renamed from: X.0Rje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708310Rje {
    public static final C708300Rjd LIZ() {
        int i;
        int i2;
        boolean z = true;
        if (!AnonymousClass0154.LIZ().LIZIZ()) {
            z = false;
        }
        if (z) {
            i = 1080;
            i2 = 1920;
        } else {
            i = OpenOptimizeTakePhotoMaxW.OPTION_W;
            i2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        return new C708300Rjd(i, i2);
    }
}
