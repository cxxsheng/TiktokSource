package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureInfoModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishState;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.clonex.ProfileAnchorInfo;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186731AbM {
    public static NaviPublishMediaInfo LIZ(Context context, ProfileNaviPublishState publishState, ProfileNaviEditorState editorState, ProfileNaviOnboardingState profileNaviOnboardingState, boolean z, boolean z2, Boolean bool, List list, List list2, int i) {
        String strRelease;
        String str;
        String str2;
        Object obj;
        Object obj2;
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap;
        boolean z3;
        String str3;
        Object obj3;
        C2187141Ac1 c2187141Ac1;
        boolean z4;
        String str4;
        Object obj4;
        C2187141Ac1 c2187141Ac12;
        String str5;
        C2187141Ac1 c2187141Ac13;
        String inspirationKey;
        String effectId;
        InterfaceC2186311Aag interfaceC2186311AagLIZJ;
        LinkedHashMap linkedHashMap;
        ConcurrentHashMap<String, InterfaceC2186311Aag> concurrentHashMap2;
        List extraMentionUsers = list;
        List extraHashtags = list2;
        Boolean bool2 = bool;
        if ((i & 8) != 0) {
            profileNaviOnboardingState = null;
        }
        if ((i & 64) != 0) {
            bool2 = Boolean.TRUE;
        }
        if ((i & 128) != 0) {
            extraMentionUsers = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 256) != 0) {
            extraHashtags = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishState, "publishState");
        Intrinsics.checkNotNullParameter(editorState, "editorState");
        Intrinsics.checkNotNullParameter(extraMentionUsers, "extraMentionUsers");
        Intrinsics.checkNotNullParameter(extraHashtags, "extraHashtags");
        Bitmap bodyPicBitmap = publishState.getBodyPicBitmap();
        String str6 = "";
        if (bodyPicBitmap == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath());
            sb.append("/clonex/picture/");
            sb.append(System.currentTimeMillis());
            sb.append(".jpeg");
            strRelease = StringBuilderCache.release(sb);
            C382060Erh.LIZ(bodyPicBitmap, strRelease);
        }
        Pair[] pairArr = new Pair[2];
        String strLIZ = EventHelper.LIZ("enter_from");
        if (strLIZ == null) {
            strLIZ = "";
        }
        boolean z5 = false;
        pairArr[0] = TuplesKt.to("enter_from", strLIZ);
        String strLIZ2 = EventHelper.LIZ("enter_method");
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        pairArr[1] = TuplesKt.to("enter_method", strLIZ2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(EventHelper.LIZJ);
        if (publishState.getEnterFrom() == 1) {
            String actionName = publishState.getActionName();
            if (actionName == null) {
                actionName = "";
            }
            mapMutableMapOf.put("post_id", actionName);
            String backgroundName = publishState.getBackgroundName();
            if (backgroundName == null) {
                backgroundName = "";
            }
            mapMutableMapOf.put("background_id", backgroundName);
            String otherUserId = publishState.getOtherUserId();
            if (otherUserId != null) {
                str6 = otherUserId;
            }
            mapMutableMapOf.put("to_user_id", str6);
            mapMutableMapOf.put("shoot_way", "friends_avatar_duet");
        } else {
            if (profileNaviOnboardingState != null && profileNaviOnboardingState.getSelectedPosition() != -1) {
                mapMutableMapOf.put("initial_avatar_index", String.valueOf(profileNaviOnboardingState.getSelectedPosition() + 1));
                C2187001Abn starterAvatarSelected = profileNaviOnboardingState.getStarterAvatarSelected();
                if (starterAvatarSelected != null) {
                    mapMutableMapOf.put("initial_avatar_id", starterAvatarSelected.LIZ);
                }
            }
            if (z2) {
                str = "avatar_post_page";
            } else {
                str = "avatar_result_page";
            }
            mapMutableMapOf.put("publish_page", str);
            editorState.getUserConfig();
            if (z) {
                str2 = "avatar_create";
            } else if (editorState.getEditorFrom() == 1) {
                str2 = "emotion_edit";
            } else {
                str2 = "avatar_edit";
            }
            mapMutableMapOf.put("shoot_way", str2);
            String str7 = ProfileManager.VERSION;
            if (z) {
                mapMutableMapOf.put("change_avatar", GeckoXAdapter.INVALID_BUCKET_ID);
                mapMutableMapOf.put("change_emotion", GeckoXAdapter.INVALID_BUCKET_ID);
            } else {
                if (!editorState.getHasEdited()) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                mapMutableMapOf.put("change_avatar", obj);
                if (!editorState.getHasEditedEmotion()) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                mapMutableMapOf.put("change_emotion", obj2);
            }
            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
            if (c2187041Abr != null && (interfaceC2186311AagLIZJ = c2187041Abr.LIZJ()) != null) {
                mapMutableMapOf.put("emotion", interfaceC2186311AagLIZJ.getKey());
            }
            ArrayList<ProfileNaviFeatureDataModel> effectList = publishState.getEffectList();
            if (effectList != null) {
                Iterator<ProfileNaviFeatureDataModel> it = effectList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    ProfileNaviFeatureDataModel next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    ProfileNaviFeatureDataModel profileNaviFeatureDataModel = next;
                    ProfileNaviFeatureInfoModel info = profileNaviFeatureDataModel.getInfo();
                    if (info != null) {
                        inspirationKey = info.getInspirationKey();
                    } else {
                        inspirationKey = null;
                    }
                    ProfileNaviFeatureInfoModel info2 = profileNaviFeatureDataModel.getInfo();
                    if (info2 != null) {
                        effectId = info2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    if (inspirationKey != null) {
                        mapMutableMapOf.put(String.valueOf(profileNaviFeatureDataModel.getCategoryKey()), inspirationKey);
                    } else if (effectId != null) {
                        mapMutableMapOf.put(String.valueOf(profileNaviFeatureDataModel.getCategoryKey()), effectId);
                    }
                }
            }
            C2187041Abr c2187041Abr2 = C2186741AbN.LIZJ;
            if (c2187041Abr2 != null) {
                concurrentHashMap = c2187041Abr2.LIZLLL;
            } else {
                concurrentHashMap = null;
            }
            String lastSelectedCollectionKey = editorState.getLastSelectedCollectionKey();
            if (lastSelectedCollectionKey != null && lastSelectedCollectionKey.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                mapMutableMapOf.put("collection_status", "0");
            } else {
                String lastSelectedCollectionKey2 = editorState.getLastSelectedCollectionKey();
                Intrinsics.checkNotNull(lastSelectedCollectionKey2);
                mapMutableMapOf.put("collection", lastSelectedCollectionKey2);
                if (concurrentHashMap != null && (c2187141Ac1 = concurrentHashMap.get("collection")) != null) {
                    str3 = c2187141Ac1.LIZ;
                } else {
                    str3 = null;
                }
                if (!Intrinsics.areEqual(str3, editorState.getLastSelectedCollectionKey())) {
                    obj3 = "2";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                mapMutableMapOf.put("collection_status", obj3);
            }
            String lastSelectedHeadKey = editorState.getLastSelectedHeadKey();
            if (lastSelectedHeadKey != null && lastSelectedHeadKey.length() != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z4) {
                mapMutableMapOf.put("heads_status", "0");
            } else {
                String lastSelectedHeadKey2 = editorState.getLastSelectedHeadKey();
                Intrinsics.checkNotNull(lastSelectedHeadKey2);
                mapMutableMapOf.put("heads", lastSelectedHeadKey2);
                if (concurrentHashMap != null && (c2187141Ac12 = concurrentHashMap.get("heads")) != null) {
                    str4 = c2187141Ac12.LIZ;
                } else {
                    str4 = null;
                }
                if (!Intrinsics.areEqual(str4, editorState.getLastSelectedHeadKey())) {
                    obj4 = "2";
                } else {
                    obj4 = ProfileManager.VERSION;
                }
                mapMutableMapOf.put("heads_status", obj4);
            }
            String lastSelectedMakeupKey = editorState.getLastSelectedMakeupKey();
            if (lastSelectedMakeupKey == null || lastSelectedMakeupKey.length() == 0) {
                z5 = true;
            }
            if (z5) {
                mapMutableMapOf.put("makeups_status", "0");
            } else {
                String lastSelectedMakeupKey2 = editorState.getLastSelectedMakeupKey();
                Intrinsics.checkNotNull(lastSelectedMakeupKey2);
                mapMutableMapOf.put("makeups", lastSelectedMakeupKey2);
                if (concurrentHashMap != null && (c2187141Ac13 = concurrentHashMap.get("makeups")) != null) {
                    str5 = c2187141Ac13.LIZ;
                } else {
                    str5 = null;
                }
                if (!Intrinsics.areEqual(str5, editorState.getLastSelectedMakeupKey())) {
                    str7 = "2";
                }
                mapMutableMapOf.put("makeups_status", str7);
            }
        }
        String avatarPicLocalPath = publishState.getAvatarPicLocalPath();
        String videoPath = publishState.getVideoPath();
        int enterFrom = publishState.getEnterFrom();
        String emotionText = publishState.getEmotionText();
        String otherUserId2 = publishState.getOtherUserId();
        String otherUserSecId = publishState.getOtherUserSecId();
        String otherNickname = publishState.getOtherNickname();
        String actionName2 = publishState.getActionName();
        String musicId = publishState.getMusicId();
        String activityVideoType = publishState.getActivityVideoType();
        Boolean landingFriendPageFlag = publishState.getLandingFriendPageFlag();
        if (landingFriendPageFlag != null) {
            bool2 = landingFriendPageFlag;
        }
        ProfileAnchorInfo anchorInfo = publishState.getAnchorInfo();
        String actionPoseApplyKey = publishState.getActionPoseApplyKey();
        String activityExtraJson = publishState.getActivityExtraJson();
        C2187041Abr c2187041Abr3 = C2186741AbN.LIZJ;
        if (c2187041Abr3 != null && (concurrentHashMap2 = c2187041Abr3.LIZIZ) != null) {
            linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(concurrentHashMap2.size()));
            Iterator<T> it2 = concurrentHashMap2.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                linkedHashMap.put(entry.getKey(), ((InterfaceC2186311Aag) entry.getValue()).LIZ());
            }
        } else {
            linkedHashMap = null;
        }
        return new NaviPublishMediaInfo(avatarPicLocalPath, strRelease, videoPath, enterFrom, emotionText, otherUserId2, otherUserSecId, otherNickname, actionName2, extraMentionUsers, extraHashtags, musicId, mapMutableMapOf, bool2, activityVideoType, anchorInfo, actionPoseApplyKey, activityExtraJson, linkedHashMap, publishState.getHidePublishToDaily(), publishState.getMissionInfoJson());
    }
}
