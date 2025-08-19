package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* renamed from: X.0eAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082800eAt {
    public static boolean LIZ(SharePackage sharePackage) {
        if (sharePackage == null) {
            return false;
        }
        return TextUtils.equals(sharePackage.getExtras().getString("IS_FRIEND_PRIVATE"), "true");
    }
}
