package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375980Eht {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(User user, StringBuilder content, int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (user != null) {
            String strLIZIZ = UserNameUtils.LIZIZ(user, "");
            if (strLIZIZ != null && strLIZIZ.length() >= i) {
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i2 >= strLIZIZ.length()) {
                        break;
                    }
                    char cCharAt = strLIZIZ.charAt(i2);
                    int i5 = i3 + 1;
                    if (i4 >= i * 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        String strSubstring = strLIZIZ.substring(0, i3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        sb.append((char) 8230);
                        strLIZIZ = StringBuilderCache.release(sb);
                        break;
                    }
                    if (IMProxy.get().getContactService().LJIIJ(cCharAt)) {
                        i4 += 2;
                    } else {
                        i4++;
                    }
                    i2++;
                    i3 = i5;
                }
            }
            content.append(strLIZIZ);
        }
    }
}
