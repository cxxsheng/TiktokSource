package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletHighlightContinuePlayService;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696950u9S {
    public static void LIZ(Aweme aweme, PlayletVideoParam playletVideoParam) {
        String highlighAwemeId;
        String aid;
        if (aweme != null && playletVideoParam != null && (highlighAwemeId = playletVideoParam.getHighlighAwemeId()) != null && highlighAwemeId.length() != 0 && (aid = aweme.getAid()) != null && Intrinsics.areEqual(playletVideoParam.getHighlighItemId(), aid)) {
            String highlighAwemeId2 = playletVideoParam.getHighlighAwemeId();
            Intrinsics.checkNotNullExpressionValue(highlighAwemeId2, "getHighlighAwemeId(...)");
            PlayletHighlightContinuePlayService.LIZ = new C1696970u9U(highlighAwemeId2, aid, PlayletHighlightContinuePlayService.PlayletHighlightRecordType.TYPE_EXIT);
        }
    }
}
