package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tuy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687970tuy {
    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        ChanFeedVideoStruct chanFeedVideoStruct;
        RecallReasonStruct recallReasonStruct;
        String str;
        String str2;
        if (aweme == null || (chanFeedVideoStruct = aweme.chanFeedVideo) == null || (recallReasonStruct = chanFeedVideoStruct.recallReason) == null || (str = recallReasonStruct.type) == null || Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID) || (str2 = recallReasonStruct.text) == null || str2.length() == 0) {
            return false;
        }
        return true;
    }
}
