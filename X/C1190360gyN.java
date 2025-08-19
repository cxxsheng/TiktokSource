package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.api.ISearchMobEventService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190360gyN implements ISearchMobEventService {
    public static final C1190360gyN LIZIZ = new C1190360gyN();
    public final /* synthetic */ ISearchMobEventService LIZ = ISearchService.Companion.LIZ(ISearchService.LIZ).LLLII();

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobClickTickerIconEntrance(Aweme aweme, String str, String str2, Fragment fragment) {
        this.LIZ.mobClickTickerIconEntrance(aweme, str, str2, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobGeneralEvent(String eventName, AbstractC20793016Ib<?> originEvent, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        this.LIZ.mobGeneralEvent(eventName, originEvent, map);
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobShowTickerIconEntrance(Aweme aweme, String str, Fragment fragment) {
        this.LIZ.mobShowTickerIconEntrance(aweme, str, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingShow(int i, String wordsSource, String searchPosition, String enterGroupId, String str, String str2, String str3, Map<String, String> map, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        this.LIZ.mobTrendingShow(i, wordsSource, searchPosition, enterGroupId, str, str2, str3, map, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingShowMasked(int i, String wordsSource, String searchPosition, String enterGroupId, Map<String, String> extra, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.mobTrendingShowMasked(i, wordsSource, searchPosition, enterGroupId, extra, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingWordsClick(String wordsSource, String wordsContent, String groupId, String searchPosition, String enterGroupId, String str, String str2, String str3, Integer num, Map<String, String> map, String str4, String str5, String str6, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        this.LIZ.mobTrendingWordsClick(wordsSource, wordsContent, groupId, searchPosition, enterGroupId, str, str2, str3, num, map, str4, str5, str6, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingWordsShow(String wordsSource, String wordsContent, String groupId, String searchPosition, String enterGroupId, String str, String str2, String str3, Integer num, Map<String, String> map, String str4, String str5, String str6, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        this.LIZ.mobTrendingWordsShow(wordsSource, wordsContent, groupId, searchPosition, enterGroupId, str, str2, str3, num, map, str4, str5, str6, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingWordsShowMasked(String wordsSource, String wordsContent, String groupId, String searchPosition, String enterGroupId, Map<String, String> extra, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ.mobTrendingWordsShowMasked(wordsSource, wordsContent, groupId, searchPosition, enterGroupId, extra, fragment);
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void onSearchEntranceShow(String str, Aweme aweme, Map<String, String> map) {
        this.LIZ.onSearchEntranceShow(str, aweme, map);
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void searchEtPasteText(String enterFrom, String actionType, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZ.searchEtPasteText(enterFrom, actionType, str, str2);
    }
}
