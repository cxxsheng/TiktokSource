package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BLC, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BLC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String nickName) {
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        if (nickName.length() > 4) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = nickName.substring(0, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return nickName;
    }
}
