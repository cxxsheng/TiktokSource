package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.text.SimpleDateFormat;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19336810eB {
    public static void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        aweme.appendMobParam("rec_user_large_card_unique_key", string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsFeedInsertRecUserCardManager.appendAwemeUniqueKey: uid=");
        sb.append(string);
        String msg = StringBuilderCache.release(sb);
        SimpleDateFormat simpleDateFormat = C192315105m.LIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("logRecUserLargeCardMusic", msg);
    }
}
