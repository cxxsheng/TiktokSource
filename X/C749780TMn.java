package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749780TMn {
    public static final Keva LIZ = Keva.getRepo("smart_video_repo");

    public static SmartVideoModel LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sessionId);
        sb.append("_key");
        String string = keva.getString(StringBuilderCache.release(sb), "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return (SmartVideoModel) C2325508x8.LIZ(string, SmartVideoModel.class);
    }
}
