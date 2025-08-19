package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.detail.ab.SearchAppBannerConditionSettings;
import com.ss.android.ugc.aweme.detail.ab.SearchAppBannerSettings;
import com.ss.android.ugc.aweme.detail.ab.SearchAppBannerUriSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e6E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079910e6E {
    public static boolean LIZ(Aweme aweme, FeedParam param) {
        String strLIZIZ;
        SuggestWords suggestWords;
        List<SuggestWord> list;
        List<SuggestOneWord> list2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(param, "param");
        if (aweme != null) {
            try {
                aweme.getDesc();
                User author = aweme.getAuthor();
                if (author != null) {
                    author.getNickname();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.ope3.SearchAppJumpEntranceWrapper$Companion", "enalybotbar", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        if (!((Boolean) SearchAppBannerSettings.LIZ.getValue()).booleanValue()) {
            return false;
        }
        String aid = null;
        if (((Boolean) SearchAppBannerConditionSettings.LIZ.getValue()).booleanValue()) {
            String str3 = C1079920e6F.LIZ;
            if (str3 == null || str3.length() == 0 || (AwemeRawAdExtensions.LJIIZILJ(C1079920e6F.LIZ) && !Intrinsics.areEqual(C1079920e6F.LIZ, param.getSearchKeyword()))) {
                C1079920e6F.LIZIZ = false;
                C1079920e6F.LIZJ = null;
            }
            if (aweme != null) {
                aweme.getAid();
            }
            if (C1079920e6F.LIZIZ && AwemeRawAdExtensions.LJIIZILJ(C1079920e6F.LIZJ)) {
                String str4 = C1079920e6F.LIZJ;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                if (!Intrinsics.areEqual(str4, aid)) {
                    return false;
                }
            }
        }
        if ((!Intrinsics.areEqual(param.getEventType(), "general_search") && !Intrinsics.areEqual(param.getEventType(), "search_result")) || (strLIZIZ = SearchAppBannerUriSettings.LIZIZ()) == null || strLIZIZ.length() == 0) {
            return false;
        }
        Uri uri = Uri.parse(strLIZIZ);
        String queryParameter = uri.getQueryParameter("channel");
        String queryParameter2 = uri.getQueryParameter("__dev");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        if ((!GeckoUtils.checkIsExists(queryParameter) && !Intrinsics.areEqual(queryParameter2, ProfileManager.VERSION)) || aweme == null || (suggestWords = aweme.getSuggestWords()) == null || (list = suggestWords.suggestWords) == null || list.size() <= 0 || (list2 = list.get(0).words) == null || list2.size() <= 0 || (str = list2.get(0).word) == null || str.length() == 0) {
            return false;
        }
        for (SuggestWord suggestWord : list) {
            if (suggestWord != null && (str2 = suggestWord.scene) != null && Intrinsics.areEqual(str2, "search_app_banner")) {
                return true;
            }
        }
        return false;
    }
}
