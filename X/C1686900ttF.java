package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686900ttF {
    public static final Map<String, Integer> LIZ = new LinkedHashMap();

    @JvmStatic
    public static final int LIZ(Aweme aweme) {
        long j;
        RecallReasonStruct recallReasonStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Integer num = (Integer) ((LinkedHashMap) LIZ).get(aweme.getAid());
        if (num != null && num.intValue() > 0) {
            return num.intValue();
        }
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct != null && (recallReasonStruct = chanFeedVideoStruct.recallReason) != null) {
            j = recallReasonStruct.playProgress;
        } else {
            j = 0;
        }
        return (int) j;
    }

    public static void LIZIZ(int i, String str) {
        if (str != null) {
            LIZ.put(str, Integer.valueOf(i));
        }
    }
}
