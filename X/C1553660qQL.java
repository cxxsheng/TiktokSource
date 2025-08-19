package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qQL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553660qQL {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL = true;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;

    public static boolean LIZ(Uri uri, String str, Boolean bool) {
        String queryParameter = uri.getQueryParameter(str);
        if (!Intrinsics.areEqual(queryParameter, "0") && !Intrinsics.areEqual(queryParameter, "false")) {
            if (!Intrinsics.areEqual(queryParameter, ProfileManager.VERSION) && !Intrinsics.areEqual(queryParameter, "true")) {
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
