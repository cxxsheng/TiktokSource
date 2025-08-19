package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ThS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757910ThS {
    public static final boolean LJFF(String str) {
        if (!Intrinsics.areEqual(str, "prop_card") && !Intrinsics.areEqual(str, "prop_card_internal") && !Intrinsics.areEqual(str, "prop_card_detail")) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(Bundle bundle, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (bundle != null) {
            String string = bundle.getString("search_method");
            if (string != null && string.length() > 0) {
                eventMapBuilder.appendParam("search_method", string);
            }
            String string2 = bundle.getString("is_panel_unfold");
            if (string2 != null && string2.length() > 0) {
                eventMapBuilder.appendParam("is_panel_unfold", string2);
            }
            String string3 = bundle.getString("search_id");
            if (string3 != null && string3.length() > 0) {
                eventMapBuilder.appendParam("search_id", string3);
            }
        }
    }

    public static final HashMap<String, String> LJ(ShortVideoContext shortVideoContext, Pair<String, String>... extras) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("enter_from", "video_shoot_page");
        pairArr[1] = TuplesKt.to("creation_id", shortVideoContext.F);
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        pairArr[2] = TuplesKt.to("shoot_way", shootWay);
        pairArr[3] = TuplesKt.to("draft_id", String.valueOf(shortVideoContext.getEditReportModel().getDraftId()));
        String str2 = shortVideoContext.d5;
        if (str2 == null) {
            str2 = "";
        }
        pairArr[4] = TuplesKt.to("prop_plus_icon", str2);
        String contentType = shortVideoContext.getEditReportModel().getContentType();
        if (contentType != null) {
            str = contentType;
        }
        pairArr[5] = TuplesKt.to("content_type", str);
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        for (Pair<String, String> pair : extras) {
            mapHashMapOf.put(pair.getFirst(), pair.getSecond());
        }
        return mapHashMapOf;
    }

    public static final EventMapBuilder LIZJ(EventMapBuilder eventMapBuilder, MvMobModel mvMobModel, String str) {
        String strJoinToString$default;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (mvMobModel == null) {
            return eventMapBuilder;
        }
        String fromSoftMvSource = mvMobModel.getFromSoftMvSource();
        String str4 = "";
        if (fromSoftMvSource == null) {
            fromSoftMvSource = "";
        }
        eventMapBuilder.appendParam("from_soft_mv_source", fromSoftMvSource);
        List<String> fromSoftMvIds = mvMobModel.getFromSoftMvIds();
        if (fromSoftMvIds != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(fromSoftMvIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        eventMapBuilder.appendParam("from_soft_mv_id", strJoinToString$default);
        boolean zIsDefaultSoftMV = mvMobModel.isDefaultSoftMV(str);
        String str5 = ProfileManager.VERSION;
        if (!zIsDefaultSoftMV) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_soft_default_mv", str2);
        String fromMvSource = mvMobModel.getFromMvSource();
        if (fromMvSource == null) {
            fromMvSource = "";
        }
        eventMapBuilder.appendParam("from_mv_source", fromMvSource);
        eventMapBuilder.appendParam("from_mv_id", String.valueOf(mvMobModel.getFromMVId()));
        Integer liveCntTotal = mvMobModel.getLiveCntTotal();
        if (liveCntTotal != null) {
            eventMapBuilder.appendParam("live_cnt_total", liveCntTotal.intValue());
        }
        Integer liveCntActive = mvMobModel.getLiveCntActive();
        if (liveCntActive != null) {
            eventMapBuilder.appendParam("live_cnt_active", liveCntActive.intValue());
        }
        if (!mvMobModel.isDefaultMV(str)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_default_mv", str3);
        Boolean boolIsPortrait = mvMobModel.isPortrait();
        if (boolIsPortrait != null) {
            if (boolIsPortrait.booleanValue()) {
                str5 = "0";
            }
            eventMapBuilder.appendParam("is_non_portrait", str5);
        }
        eventMapBuilder.appendParam("from_mv_scene", mvMobModel.getFromMvScene());
        String mvScene = mvMobModel.getMvScene();
        if (mvScene != null) {
            str4 = mvScene;
        }
        eventMapBuilder.appendParam("mv_scene", str4);
        eventMapBuilder.appendParamIfNotNull("plus_icon_type", mvMobModel.getPlusIconType());
        return eventMapBuilder;
    }

    public static final void LIZLLL(Map<String, String> map, MvMobModel mvMobModel, String str) {
        String strJoinToString$default;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (mvMobModel == null) {
            return;
        }
        String fromSoftMvSource = mvMobModel.getFromSoftMvSource();
        String str4 = "";
        if (fromSoftMvSource == null) {
            fromSoftMvSource = "";
        }
        map.put("from_soft_mv_source", fromSoftMvSource);
        List<String> fromSoftMvIds = mvMobModel.getFromSoftMvIds();
        if (fromSoftMvIds == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(fromSoftMvIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "";
        }
        map.put("from_soft_mv_id", strJoinToString$default);
        boolean zIsDefaultSoftMV = mvMobModel.isDefaultSoftMV(str);
        String str5 = ProfileManager.VERSION;
        if (!zIsDefaultSoftMV) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_soft_default_mv", str2);
        String fromMvSource = mvMobModel.getFromMvSource();
        if (fromMvSource == null) {
            fromMvSource = "";
        }
        map.put("from_mv_source", fromMvSource);
        map.put("from_mv_id", String.valueOf(mvMobModel.getFromMVId()));
        if (!mvMobModel.isDefaultMV(str)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        map.put("is_default_mv", str3);
        Boolean boolIsPortrait = mvMobModel.isPortrait();
        if (boolIsPortrait != null) {
            if (boolIsPortrait.booleanValue()) {
                str5 = "0";
            }
            map.put("is_non_portrait", str5);
        }
        String fromMvScene = mvMobModel.getFromMvScene();
        if (fromMvScene == null) {
            fromMvScene = "";
        }
        map.put("from_mv_scene", fromMvScene);
        String mvScene = mvMobModel.getMvScene();
        if (mvScene != null) {
            str4 = mvScene;
        }
        map.put("mv_scene", str4);
    }

    public static final String LIZ(C0RYS toolMusicExtraParser, String effectId, String sdkExtra, HashMap<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(toolMusicExtraParser, "toolMusicExtraParser");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(sdkExtra, "sdkExtra");
        C0RYU c0ryuLIZIZ = toolMusicExtraParser.LIZIZ(effectId, sdkExtra);
        if (c0ryuLIZIZ != null && c0ryuLIZIZ.LIZIZ()) {
            str = "music_prop";
        } else {
            str = "normal_prop";
        }
        if (map != null) {
            map.put("prop_type", str);
        }
        return str;
    }
}
