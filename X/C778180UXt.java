package X;

import com.bytedance.android.xr.fusion.feedshare.FeedShareDataItemModel;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778180UXt {
    public static String LIZ(HashMap map) {
        Object obj;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("click_avatar_enter_live");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, ProfileManager.VERSION)) {
            return "head_icon";
        }
        if (map != null) {
            obj2 = map.get("feed_type");
        }
        if (Intrinsics.areEqual(obj2, String.valueOf(FeedShareDataItemModel.XrEventShareFeedType.LIVE.ordinal()))) {
            return "share_tab";
        }
        if (Intrinsics.areEqual(obj2, String.valueOf(FeedShareDataItemModel.XrEventShareFeedType.SEARCH_LIST.ordinal()))) {
            return "search_live";
        }
        if (Intrinsics.areEqual(obj2, String.valueOf(FeedShareDataItemModel.XrEventShareFeedType.RECOMMEND.ordinal()))) {
            return "feed_enter";
        }
        return "";
    }
}
