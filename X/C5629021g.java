package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5629021g {
    public static final /* synthetic */ int LIZ = 0;

    public static Boolean LIZ(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(key, "key");
        String queryParameter = uri.getQueryParameter(key);
        if (queryParameter != null) {
            int iHashCode = queryParameter.hashCode();
            if (iHashCode != 48) {
                if (iHashCode != 49) {
                    if (iHashCode != 3569038) {
                        if (iHashCode != 97196323 || !queryParameter.equals("false")) {
                            return null;
                        }
                    } else if (!queryParameter.equals("true")) {
                        return null;
                    }
                } else if (!queryParameter.equals(ProfileManager.VERSION)) {
                    return null;
                }
                return Boolean.TRUE;
            }
            if (!queryParameter.equals("0")) {
                return null;
            }
            return Boolean.FALSE;
        }
        return null;
    }
}
