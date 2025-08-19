package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchGuessSmartPrefetchHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGsSmartPrefetch;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gND, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167320gND implements ISearchGuessTouchPrefetchHelper {
    public static final C1167320gND LIZ = new C1167320gND();

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper
    public final void guessSearchFetchCancel(String enterFrom, String scene) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1168440gP1.LIZLLL = null;
        C1894850zIe c1894850zIe = SearchAdvanceNetRequestPresenter.LJIIJ;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        if (C1167080gMp.LIZLLL) {
            C1170830gSs.LJ("gs");
        }
        SearchAdvanceNetRequestPresenter.LIZ.setValue(null);
        ISearchGuessTouchPrefetchHelper.Companion.sendGsTouchPrefetchMob("cancel", enterFrom, null, scene);
    }

    @Override // com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper
    public final boolean guessSearchFetch(SearchEnterParam param, String scene) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (((Number) SearchGsSmartPrefetch.LIZ.getValue()).intValue() == 1 && !Intrinsics.areEqual(scene, "result")) {
            InterfaceC1167330gNE interfaceC1167330gNELLLLLZIL = C1IUN.LIZJ.LLLLLZIL();
            String awemeId = param.getAwemeId();
            if (awemeId != null && interfaceC1167330gNELLLLLZIL != null && Intrinsics.areEqual(awemeId, SearchGuessSmartPrefetchHelper.LIZIZ)) {
                return true;
            }
        }
        C1168440gP1.LIZLLL = new C1167340gNF();
        NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
        SearchAdvanceNetRequestPresenter.LIZ.setValue(null);
        return SearchAdvanceNetRequestPresenter.LJ(param, null, true, scene);
    }

    public static void LIZ(SearchEnterParam searchEnterParam, C1167880gO7 result) {
        String enterSearchFrom;
        String strLIZ;
        String groupId;
        String videoPhWord;
        Integer numLIZIZ;
        String enterFromSecond;
        String enterSearchFrom2;
        Intrinsics.checkNotNullParameter(result, "result");
        ArrayList arrayList = new ArrayList();
        String string = null;
        if (searchEnterParam != null) {
            NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        LIZIZ(result, arrayList, "enter_from", enterSearchFrom);
        if (searchEnterParam != null) {
            strLIZ = SearchAdvanceNetRequestPresenter.LIZ(searchEnterParam, enterSearchFrom);
        } else {
            strLIZ = null;
        }
        LIZIZ(result, arrayList, "business_id", strLIZ);
        if (searchEnterParam != null) {
            NextLiveData<C1167880gO7> nextLiveData2 = SearchAdvanceNetRequestPresenter.LIZ;
            groupId = searchEnterParam.getGroupId();
            if (Intrinsics.areEqual(enterSearchFrom, "poi_page")) {
                groupId = searchEnterParam.getPoiId();
            }
        } else {
            groupId = null;
        }
        LIZIZ(result, arrayList, "from_group_id", groupId);
        if (searchEnterParam != null) {
            NextLiveData<C1167880gO7> nextLiveData3 = SearchAdvanceNetRequestPresenter.LIZ;
            videoPhWord = searchEnterParam.getVideoPhWord();
        } else {
            videoPhWord = null;
        }
        LIZIZ(result, arrayList, "query", videoPhWord);
        if (searchEnterParam != null) {
            numLIZIZ = SearchAdvanceNetRequestPresenter.LIZIZ(searchEnterParam);
        } else {
            numLIZIZ = null;
        }
        LIZIZ(result, arrayList, "count", String.valueOf(numLIZIZ));
        if (searchEnterParam != null) {
            NextLiveData<C1167880gO7> nextLiveData4 = SearchAdvanceNetRequestPresenter.LIZ;
            enterFromSecond = searchEnterParam.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        LIZIZ(result, arrayList, "enter_from_second", enterFromSecond);
        ISearchGuessTouchPrefetchHelper.Companion companion = ISearchGuessTouchPrefetchHelper.Companion;
        if (searchEnterParam == null || (enterSearchFrom2 = searchEnterParam.getEnterSearchFrom()) == null) {
            enterSearchFrom2 = "";
        }
        if (!arrayList.isEmpty()) {
            string = arrayList.toString();
        }
        companion.sendGsTouchPrefetchMob("success", enterSearchFrom2, string, result.LJFF);
    }

    public static final void LIZIZ(C1167880gO7 c1167880gO7, List<String> list, String str, String str2) {
        String str3;
        Map<String, String> map = c1167880gO7.LJII;
        if (map != null) {
            str3 = map.get(str);
        } else {
            str3 = null;
        }
        if (!Intrinsics.areEqual(str2, str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(":(");
            sb.append(str3);
            sb.append(',');
            sb.append(str2);
            sb.append(')');
            ((ArrayList) list).add(StringBuilderCache.release(sb));
        }
    }
}
