package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.1Cqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247271Cqo {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feedIMGreet_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(User user) {
        Integer numValueOf;
        if (user != null && (numValueOf = Integer.valueOf(user.getGender())) != null) {
            if (numValueOf.intValue() == 2) {
                return "她";
            }
            if (numValueOf.intValue() == 1) {
                return "他";
            }
            return " Ta ";
        }
        return " Ta ";
    }
}
