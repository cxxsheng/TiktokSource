package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0teL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677660teL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interact-");
        sb.append(tag);
        socialLog.LIZLLL(StringBuilderCache.release(sb), str);
    }
}
