package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.BottomBarTitle;
import com.ss.android.ugc.aweme.hotspot.ab.channel.HotSpotChannelCacheSourceAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: X.0cbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022510cbe {
    public static final boolean LIZIZ(Aweme aweme) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        try {
            objCreateFailure = Boolean.valueOf(LIZ(aweme));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.xt.ca.HotSpotChannelCacheExtendKt", "isYellowBarValid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LIZ(Aweme aweme) {
        BottomBarInfo bottomBarInfo;
        BottomBarTitle bottomBarTitle;
        String str;
        HashMap<String, String> map;
        String str2;
        int iIntValue;
        int iLIZJ;
        List<String> groupValues;
        String str3;
        List<BottomBarInfo> list = aweme.commonBarInfo;
        if (list == null || (bottomBarInfo = (BottomBarInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || !Intrinsics.areEqual(bottomBarInfo.id, "trending_page") || (bottomBarTitle = bottomBarInfo.title) == null || (str = bottomBarTitle.text) == null || (map = bottomBarInfo.tracerInfo) == null || (str2 = map.get("sentence_tag")) == null) {
            return false;
        }
        int iLIZJ2 = C03TO.LIZJ(str2);
        HotSpotChannelCacheSourceAB.LIZ.getClass();
        Lazy lazy = HotSpotChannelCacheSourceAB.LIZJ;
        List<Integer> listLIZLLL = ((C1022520cbf) lazy.getValue()).LIZLLL();
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLIZJ = ((C1022520cbf) lazy.getValue()).LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        Integer numLIZIZ = ((C1022520cbf) lazy.getValue()).LIZIZ();
        if (numLIZIZ != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        if (!listLIZLLL.contains(Integer.valueOf(iLIZJ2 / 1000))) {
            return false;
        }
        if (listLIZJ.isEmpty() || iIntValue <= 0) {
            return true;
        }
        if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                MatchResult matchResultFind$default = Regex.find$default(new Regex((String) it.next()), str, 0, 2, null);
                if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str3 = (String) CollectionsKt___CollectionsKt.getOrNull(groupValues, 1)) != null) {
                    iLIZJ = C03TO.LIZJ(str3);
                } else {
                    iLIZJ = UserPublishActiveness.INVALID_VALUE;
                }
                if (iLIZJ <= iIntValue) {
                    return true;
                }
            }
        }
        return false;
    }
}
