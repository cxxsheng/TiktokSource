package X;

import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLiveStatusTouchPrefetch;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper;
import com.ss.android.ugc.aweme.search.helper.ISearchLiveStatusPrefetchHelper;

/* renamed from: X.0gwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189050gwG {
    public static final C1189060gwH LIZ = new C1189060gwH();

    public static void LIZ(ISearchInterDataPrefetchHelper iSearchInterDataPrefetchHelper) {
        ISearchLiveStatusPrefetchHelper iSearchLiveStatusPrefetchHelperLLLF;
        C1IUN c1iun = C1IUN.LIZJ;
        ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI = c1iun.LJZI();
        if (iSearchGuessTouchPrefetchHelperLJZI != null) {
            iSearchGuessTouchPrefetchHelperLJZI.guessSearchFetchCancel("", "feed");
        }
        if (iSearchInterDataPrefetchHelper != null) {
            iSearchInterDataPrefetchHelper.cancelGold("", "feed");
            iSearchInterDataPrefetchHelper.cancelHot("", "feed");
        }
        if (SearchLiveStatusTouchPrefetch.LIZ() && (iSearchLiveStatusPrefetchHelperLLLF = c1iun.LLLF()) != null) {
            iSearchLiveStatusPrefetchHelperLLLF.reset();
        }
    }
}
