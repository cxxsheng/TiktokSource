package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.mob.Constants$C2CardShowType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.CommonReasonInfo;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.FallLabelStruct;
import com.ss.ugc.aweme.FallReasonCandidate;
import com.ss.ugc.aweme.FallReasonContainer;
import com.ss.ugc.aweme.FallReasonElement;
import com.ss.ugc.aweme.FallStaticReason;
import com.ss.ugc.aweme.ReasonImageInfo;
import com.ss.ugc.aweme.ReasonTextInfo;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i3L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231880i3L {
    public static final String LJFF(String str) {
        if (!Intrinsics.areEqual(str, "static_photo") && !Intrinsics.areEqual(str, "playable_photos")) {
            return "a1128.b6573.c774359.d0";
        }
        return "a1128.b6573.c993823.d0";
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Activity topActivity = ActivityStack.getTopActivity();
        String previousPage = null;
        if (topActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) topActivity;
        } else {
            fragmentActivity = null;
        }
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
        if (searchEnterParamLJIJJLI != null) {
            previousPage = searchEnterParamLJIJJLI.getPreviousPage();
        }
        String str = C1224800hrv.LIZLLL;
        String str2 = C1224800hrv.LJ;
        if (str2 == null) {
            str2 = "";
        }
        C1218010hgy c1218010hgy = new C1218010hgy("search_middle_page", "first", str, null, null, str2, null, String.valueOf(previousPage), new C1170670gSc(LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(402))).toString());
        eventMapBuilder.appendParam("search_params", GsonProtectorUtils.toJson(new Gson(), c1218010hgy));
        eventMapBuilder.appendParam("search_session_id", c1218010hgy.LIZJ());
        eventMapBuilder.appendParam("process_id", c1218010hgy.LIZ());
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        if (C1BCM.LJI(aweme) && C1BCM.LJII(aweme)) {
            eventMapBuilder.appendParam("cover_play_type", "cover_auto_play");
        }
    }

    public static final void LJ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        String type = (String) aweme.getOtherParam("MIDDLE_PAGE_C2_CARD_SHOW_TYPE");
        if (type == null) {
            type = Constants$C2CardShowType.NORMAL.getType();
        }
        eventMapBuilder.appendParam("show_type", type);
    }

    public static final void LIZ(String msg, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_native", 1);
        eventMapBuilderNewBuilder.appendParam("action_type", "guess_list_log");
        eventMapBuilderNewBuilder.appendParam("error_msg", msg);
        eventMapBuilderNewBuilder.appendParam(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_transfer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "com.ss.android.ugc.aweme.hubble.feed.mob.MobEventsKt", "C2MobMiddlePageSearchTransfer", "(Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, Aweme aweme) {
        CommonReasonInfo commonReasonInfo;
        String str;
        FallLabelStruct fallLabelStruct;
        List<FallReasonCandidate> list;
        FallReasonCandidate fallReasonCandidate;
        FallStaticReason fallStaticReason;
        List<FallReasonContainer> list2;
        FallReasonContainer fallReasonContainer;
        List<FallReasonElement> list3;
        FallReasonElement fallReasonElement;
        String str2;
        List<String> list4;
        List<CommonReasonInfo> listLJIIIIZZ = C1BCM.LJIIIIZZ(aweme);
        String str3 = null;
        if (listLJIIIIZZ != null) {
            commonReasonInfo = (CommonReasonInfo) CollectionsKt___CollectionsKt.first((List) listLJIIIIZZ);
        } else {
            commonReasonInfo = null;
        }
        if (commonReasonInfo != null) {
            eventMapBuilder.appendParam("recommend_type", commonReasonInfo.getId());
            return;
        }
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        if (fallCardStruct != null) {
            str = fallCardStruct.recommendReason;
        } else {
            str = null;
        }
        User author = aweme.getAuthor();
        if (!Intrinsics.areEqual(str, "猜你想看") && !Intrinsics.areEqual(str, "猜你喜欢")) {
            if (author != null) {
                if (author.getFollowStatus() == 2) {
                    eventMapBuilder.appendParam("recommend_type", "friend");
                    return;
                } else if (author.getFollowStatus() == 1) {
                    eventMapBuilder.appendParam("recommend_type", "following");
                    return;
                }
            }
            FallCardStruct fallCardStruct2 = aweme.fallCardStruct;
            if (fallCardStruct2 == null || (fallLabelStruct = fallCardStruct2.fallLabel) == null || (list = fallLabelStruct.candidates) == null || (fallReasonCandidate = (FallReasonCandidate) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (fallStaticReason = fallReasonCandidate.staticLabel) == null || (list2 = fallStaticReason.containers) == null || (fallReasonContainer = (FallReasonContainer) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (list3 = fallReasonContainer.elements) == null || (fallReasonElement = (FallReasonElement) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) == null) {
                return;
            }
            ReasonImageInfo reasonImageInfo = fallReasonElement.image;
            ReasonTextInfo reasonTextInfo = fallReasonElement.text;
            if (reasonImageInfo != null) {
                str2 = reasonImageInfo.uri;
            } else {
                str2 = null;
            }
            if (!StringExtKt.isNotNullOrEmpty(str2) || reasonImageInfo == null || (list4 = reasonImageInfo.urlList) == null || list4.isEmpty()) {
                return;
            }
            if (reasonTextInfo != null) {
                str3 = reasonTextInfo.content;
            }
            if (!StringExtKt.isNotNullOrEmpty(str3)) {
                return;
            }
            eventMapBuilder.appendParam("recommend_type", "hotlist");
            return;
        }
        eventMapBuilder.appendParam("recommend_type", "recommend");
    }
}
