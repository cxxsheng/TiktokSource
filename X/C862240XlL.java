package X;

import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862240XlL implements InterfaceC864560Xp5<SearchCardParams, C863080Xmh> {
    @Override // X.InterfaceC864560Xp5
    public final C863080Xmh LIZ(SearchCardParams searchCardParams) {
        Aweme aweme;
        ShortAnswer shortAnswerLIZLLL;
        SearchCardParams sourceModel = searchCardParams;
        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
        if (!(sourceModel instanceof SearchCardParams)) {
            sourceModel = null;
        }
        boolean z = true;
        if (sourceModel != null && (aweme = sourceModel.f8617m) != null && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
            z = false;
        }
        return new C863080Xmh(z);
    }
}
