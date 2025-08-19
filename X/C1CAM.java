package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.1CAM, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CAM {
    public static boolean LIZ(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle == null) {
            if (bundle2.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                return true;
            }
            return false;
        }
        if (bundle2 == null) {
            if (bundle.getInt("android.media.browse.extra.PAGE", -1) == -1 && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == -1) {
                return true;
            }
            return false;
        }
        if (bundle.getInt("android.media.browse.extra.PAGE", -1) == bundle2.getInt("android.media.browse.extra.PAGE", -1) && bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) == bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Bundle bundle, Bundle bundle2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (bundle == null) {
            i = -1;
        } else {
            i = bundle.getInt("android.media.browse.extra.PAGE", -1);
        }
        if (bundle2 == null) {
            i2 = -1;
        } else {
            i2 = bundle2.getInt("android.media.browse.extra.PAGE", -1);
        }
        if (bundle == null) {
            i3 = -1;
        } else {
            i3 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        }
        if (bundle2 == null) {
            i4 = -1;
        } else {
            i4 = bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        }
        int i8 = UserPublishActiveness.INVALID_VALUE;
        if (i != -1 && i3 != -1) {
            i6 = i * i3;
            i5 = (i3 + i6) - 1;
        } else {
            i5 = UserPublishActiveness.INVALID_VALUE;
            i6 = 0;
        }
        if (i2 != -1 && i4 != -1) {
            i7 = i2 * i4;
            i8 = (i4 + i7) - 1;
        } else {
            i7 = 0;
        }
        if (i5 >= i7 && i8 >= i6) {
            return true;
        }
        return false;
    }
}
