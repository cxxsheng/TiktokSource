package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XYv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854900XYv {
    public static boolean LIZ(User user) {
        if (C00EC.LIZ && user != null && user.getUid() != null) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(int i, User user) {
        if (!LIZ(user)) {
            return;
        }
        String uid = user.getUid();
        Keva keva = C809910Vj8.LIZ;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva keva2 = C809910Vj8.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uid);
        sb.append("_switch_account_full_show_count");
        keva2.storeInt(StringBuilderCache.release(sb), i);
    }
}
