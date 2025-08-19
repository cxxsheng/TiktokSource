package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sdq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638910sdq {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GIFT_MSG_MAIN]");
        sb.append(tag);
        String strRelease = StringBuilderCache.release(sb);
        if (str == null) {
            str = "";
        }
        C21223317um.LIZ(strRelease, str);
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GIFT_MSG_MAIN]");
        sb.append(tag);
        String strRelease = StringBuilderCache.release(sb);
        if (str == null) {
            str = "";
        }
        C21223317um.LIZJ(4, strRelease, str, null);
    }

    @JvmStatic
    public static final void LIZJ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[GIFT_MSG_MAIN]");
        sb.append(tag);
        String strRelease = StringBuilderCache.release(sb);
        if (str == null) {
            str = "";
        }
        C21223317um.LJ(strRelease, str, null);
    }
}
