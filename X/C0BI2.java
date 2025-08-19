package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BI2, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BI2 {
    public static final boolean LIZ(ChanFeedLiveStruct chanFeedLiveStruct) {
        Intrinsics.checkNotNullParameter(chanFeedLiveStruct, "<this>");
        if (chanFeedLiveStruct.paidType == 1 && !TextUtils.isEmpty(chanFeedLiveStruct.ticketSchema)) {
            return true;
        }
        return false;
    }

    public static final String LIZIZ(long j) {
        if (j <= 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('0');
            sb.append(j);
            return StringBuilderCache.release(sb);
        }
        return String.valueOf(j);
    }
}
