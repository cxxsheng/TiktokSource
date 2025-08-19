package X;

import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchEntityClick;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h6Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195430h6Y {
    public static final void LIZ(VisualSearchViewModel visualSearchViewModel, String str, int i, String isUserAdd, String searchCoord, String switchMode) {
        String authorId;
        String groupId;
        String str2;
        String str3;
        String enterFrom;
        String enterFromSecond;
        String scanTabName;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        VisualSearchParams value2;
        NextLiveData<VisualSearchParams> nextLiveDataAl13;
        VisualSearchParams value3;
        NextLiveData<VisualSearchParams> nextLiveDataAl14;
        VisualSearchParams value4;
        NextLiveData<VisualSearchParams> nextLiveDataAl15;
        VisualSearchParams value5;
        HashMap<String, String> logMap;
        NextLiveData<VisualSearchParams> nextLiveDataAl16;
        VisualSearchParams value6;
        HashMap<String, String> logMap2;
        NextLiveData<VisualSearchParams> nextLiveDataAl17;
        VisualSearchParams value7;
        NextLiveData<VisualSearchParams> nextLiveDataAl18;
        VisualSearchParams value8;
        Intrinsics.checkNotNullParameter(isUserAdd, "isUserAdd");
        Intrinsics.checkNotNullParameter(searchCoord, "searchCoord");
        Intrinsics.checkNotNullParameter(switchMode, "switchMode");
        PicSearchEntityClick picSearchEntityClick = new PicSearchEntityClick();
        String scanType = null;
        if (visualSearchViewModel != null && (nextLiveDataAl18 = visualSearchViewModel.al1()) != null && (value8 = nextLiveDataAl18.getValue()) != null) {
            authorId = value8.getAuthorId();
        } else {
            authorId = null;
        }
        picSearchEntityClick.LJJIFFI(authorId);
        if (visualSearchViewModel != null && (nextLiveDataAl17 = visualSearchViewModel.al1()) != null && (value7 = nextLiveDataAl17.getValue()) != null) {
            groupId = value7.getGroupId();
        } else {
            groupId = null;
        }
        picSearchEntityClick.LJJIJIL(groupId);
        if (visualSearchViewModel != null && (nextLiveDataAl16 = visualSearchViewModel.al1()) != null && (value6 = nextLiveDataAl16.getValue()) != null && (logMap2 = value6.getLogMap()) != null) {
            str2 = logMap2.get("room_id");
        } else {
            str2 = null;
        }
        picSearchEntityClick.LJJI("room_id", str2);
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        if (visualSearchViewModel != null && (nextLiveDataAl15 = visualSearchViewModel.al1()) != null && (value5 = nextLiveDataAl15.getValue()) != null && (logMap = value5.getLogMap()) != null) {
            str3 = logMap.get("anchor_id");
        } else {
            str3 = null;
        }
        picSearchEntityClick.LJJI("anchor_id", str3);
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        if (visualSearchViewModel != null && (nextLiveDataAl14 = visualSearchViewModel.al1()) != null && (value4 = nextLiveDataAl14.getValue()) != null) {
            enterFrom = value4.getEnterFrom();
        } else {
            enterFrom = null;
        }
        picSearchEntityClick.LJJIJIIJI(enterFrom);
        if (visualSearchViewModel != null && (nextLiveDataAl13 = visualSearchViewModel.al1()) != null && (value3 = nextLiveDataAl13.getValue()) != null) {
            enterFromSecond = value3.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        picSearchEntityClick.LJJI("enter_from_second", enterFromSecond);
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
        if (visualSearchViewModel != null && (nextLiveDataAl12 = visualSearchViewModel.al1()) != null && (value2 = nextLiveDataAl12.getValue()) != null) {
            scanTabName = value2.getScanTabName();
        } else {
            scanTabName = null;
        }
        picSearchEntityClick.LJJI("tab_name", scanTabName);
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
        picSearchEntityClick.LJJI("entity_coord", searchCoord);
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
        picSearchEntityClick.LJJI("is_user_add", isUserAdd);
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
        picSearchEntityClick.LJJI("words_position", String.valueOf(i));
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
            scanType = value.getScanType();
        }
        String str4 = "question";
        if (!Intrinsics.areEqual(scanType, "question")) {
            str4 = LiveAudienceAvatarConfig.DEFAULT;
        }
        picSearchEntityClick.LJJI("search_page", str4);
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
        picSearchEntityClick.LJJI("raw_pic", str);
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
        picSearchEntityClick.LJJI("words_source", "photo_search");
        Intrinsics.checkNotNull(picSearchEntityClick, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
        picSearchEntityClick.LJJI("switch_mode", switchMode);
        picSearchEntityClick.post();
    }
}
