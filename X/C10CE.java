package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.TheaterScene;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import com.ss.android.ugc.aweme.pad_api.experiment.PadCinemaExperiment;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.bean.episode.EpisodeInfo;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardTagType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.controller.PadGameSkyLightController;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSLGameShowOrClick;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.playlet.service.ActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.10CE, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CE {
    public static final C10CE LIZ = new C10CE();
    public static final Set<Long> LIZIZ = new LinkedHashSet();
    public static final NextLiveData<String> LIZJ = new NextLiveData<>();
    public static final NextLiveData<Boolean> LIZLLL = new NextLiveData<>();
    public static boolean LJ;

    public static String LIZLLL(C19244810Ap card) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(card, "card");
        Object objLIZJ = card.LIZJ();
        if (objLIZJ instanceof C10CG) {
            String strLIZ = ((C10CG) card.LIZJ()).LIZ();
            if (strLIZ != null) {
                return strLIZ;
            }
        } else if ((objLIZJ instanceof C831120WcF) && ((C831120WcF) card.LIZJ()).LJFF() == 1 && (strLIZJ = ((C831120WcF) card.LIZJ()).LIZJ()) != null) {
            return strLIZJ;
        }
        return "";
    }

    public static Triple LJI(Pair typeInfo) {
        Intrinsics.checkNotNullParameter(typeInfo, "typeInfo");
        int i = C10CK.LIZ[((PadChannelCardTagType) typeInfo.getFirst()).ordinal()];
        if (i != 2) {
            if (i != 3) {
                return null;
            }
            return Triple.copy$default(AnonymousClass1090.LJ, null, null, "付费", 3, null);
        }
        return Triple.copy$default(AnonymousClass1090.LIZLLL, null, null, "独播", 3, null);
    }

    public static SectionInteractType LJII(int i) {
        SectionInteractType sectionInteractType = SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM;
        if (i != sectionInteractType.getValue()) {
            sectionInteractType = SectionInteractType.PAD_CHANNEL_HEAD_SLIDE_HORIZONTAL;
            if (i != sectionInteractType.getValue()) {
                SectionInteractType sectionInteractType2 = SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM_TWO_ROW;
                if (i != sectionInteractType2.getValue()) {
                    sectionInteractType2 = SectionInteractType.PAD_CHANNEL_HEAD_BANNER;
                    if (i != sectionInteractType2.getValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("wrong type for section interact type:");
                        sb.append(i);
                        sb.append(",return horizontal type default");
                        C109X.LIZIZ("PadTheaterController", StringBuilderCache.release(sb));
                    }
                }
                return sectionInteractType2;
            }
        }
        return sectionInteractType;
    }

    public static PadChannelSectionType LJIIIIZZ(int i) {
        PadChannelSectionType padChannelSectionType = PadChannelSectionType.NORMAL;
        if (i != padChannelSectionType.getType()) {
            PadChannelSectionType padChannelSectionType2 = PadChannelSectionType.FILTER;
            if (i != padChannelSectionType2.getType()) {
                padChannelSectionType2 = PadChannelSectionType.FEED;
                if (i != padChannelSectionType2.getType()) {
                    padChannelSectionType2 = PadChannelSectionType.HIGHLIGHT_FEED;
                    if (i != padChannelSectionType2.getType()) {
                        padChannelSectionType2 = PadChannelSectionType.VAJRA;
                        if (i != padChannelSectionType2.getType()) {
                            padChannelSectionType2 = PadChannelSectionType.HISTORY;
                            if (i != padChannelSectionType2.getType()) {
                                padChannelSectionType2 = PadChannelSectionType.BANNER;
                                if (i != padChannelSectionType2.getType()) {
                                    padChannelSectionType2 = PadChannelSectionType.RADIUS_BANNER;
                                    if (i != padChannelSectionType2.getType()) {
                                        padChannelSectionType2 = PadChannelSectionType.THREE_BANNER;
                                        if (i != padChannelSectionType2.getType()) {
                                            padChannelSectionType2 = PadChannelSectionType.GRID_NORMAL_SECTION;
                                            if (i != padChannelSectionType2.getType()) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("unkonwn type for section interact type:");
                                                sb.append(i);
                                                sb.append(",return normal default");
                                                C109X.LIZIZ("PadTheaterController", StringBuilderCache.release(sb));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return padChannelSectionType2;
        }
        return padChannelSectionType;
    }

    public static Pair LJIIIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return new Pair(PadChannelCardTagType.EXCLUSIVE, null);
            }
            if (num.intValue() == 2) {
                return new Pair(PadChannelCardTagType.VIP, null);
            }
            if (num.intValue() == 3) {
                return new Pair(PadChannelCardTagType.CHARGE, null);
            }
            if (num.intValue() == 5) {
                return new Pair(PadChannelCardTagType.LIMITED_TIME_FREE, null);
            }
        }
        return new Pair(PadChannelCardTagType.NO_TAG, null);
    }

    public static C10CJ LJ(String str) {
        C10CJ c10cj = C10CJ.LIZIZ;
        if (!Intrinsics.areEqual(str, c10cj.LIZ)) {
            C10CJ c10cj2 = C10CJ.LIZJ;
            if (!Intrinsics.areEqual(str, c10cj2.LIZ)) {
                C10CJ c10cj3 = C10CJ.LIZLLL;
                if (!Intrinsics.areEqual(str, c10cj3.LIZ)) {
                    C10CJ c10cj4 = C10CJ.LJ;
                    if (!Intrinsics.areEqual(str, c10cj4.LIZ)) {
                        C10CJ c10cj5 = C10CJ.LJFF;
                        if (!Intrinsics.areEqual(str, c10cj5.LIZ)) {
                            C10CJ c10cj6 = C10CJ.LJI;
                            if (!Intrinsics.areEqual(str, c10cj6.LIZ)) {
                                C10CJ c10cj7 = C10CJ.LJII;
                                if (!Intrinsics.areEqual(str, c10cj7.LIZ)) {
                                    C10CJ c10cj8 = C10CJ.LJIIIIZZ;
                                    if (!Intrinsics.areEqual(str, c10cj8.LIZ)) {
                                        C10CJ c10cj9 = C10CJ.LJIIIZ;
                                        if (!Intrinsics.areEqual(str, c10cj9.LIZ)) {
                                            C10CJ c10cj10 = C10CJ.LJIIJ;
                                            if (!Intrinsics.areEqual(str, c10cj10.LIZ)) {
                                                C10CJ c10cj11 = C10CJ.LJIIJJI;
                                                if (!Intrinsics.areEqual(str, c10cj11.LIZ)) {
                                                    C10CJ c10cj12 = C10CJ.LJIIL;
                                                    if (!Intrinsics.areEqual(str, c10cj12.LIZ)) {
                                                        C10CJ c10cj13 = C10CJ.LJIILIIL;
                                                        if (!Intrinsics.areEqual(str, c10cj13.LIZ)) {
                                                            if (str != null) {
                                                                if (!Intrinsics.areEqual(str, "null")) {
                                                                    return new C10CJ(str);
                                                                }
                                                                C10CJ c10cj14 = C10CJ.LJIILJJIL;
                                                                if (c10cj14 != null) {
                                                                    return c10cj14;
                                                                }
                                                            }
                                                            return C10CJ.LJIILJJIL;
                                                        }
                                                        return c10cj13;
                                                    }
                                                    return c10cj12;
                                                }
                                                return c10cj11;
                                            }
                                            return c10cj10;
                                        }
                                        return c10cj9;
                                    }
                                    return c10cj8;
                                }
                                return c10cj7;
                            }
                            return c10cj6;
                        }
                        return c10cj5;
                    }
                    return c10cj4;
                }
                return c10cj3;
            }
            return c10cj2;
        }
        return c10cj;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJFF(X.C19244810Ap r3) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10CE.LJFF(X.10Ap):kotlin.Pair");
    }

    public static void LIZ(DuxTagNew tagView, int i) {
        Intrinsics.checkNotNullParameter(tagView, "tagView");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    ViewExtensionsKt.makeGone(tagView);
                    return;
                } else {
                    tagView.setText("合集");
                    ViewExtensionsKt.LJIIIIZZ(tagView);
                    return;
                }
            }
            tagView.setText("游戏");
            ViewExtensionsKt.LJIIIIZZ(tagView);
            return;
        }
        tagView.setText("动画片");
        ViewExtensionsKt.LJIIIIZZ(tagView);
    }

    public static void LIZIZ(DuxTagNew tagView, PadChannelCardTagType labelType) {
        Intrinsics.checkNotNullParameter(tagView, "tagView");
        Intrinsics.checkNotNullParameter(labelType, "labelType");
        int i = C10CK.LIZ[labelType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                ViewExtensionsKt.makeGone(tagView);
                return;
            }
            tagView.setText("付费");
            tagView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(tagView.getContext(), R.color.__res_0x7f061562));
            tagView.setBackgroundTintList(ContextCompat.getColorStateList(tagView.getContext(), R.color.__res_0x7f061561));
            ViewExtensionsKt.LJIIIIZZ(tagView);
            return;
        }
        tagView.setText("独播");
        tagView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(tagView.getContext(), R.color.__res_0x7f061560));
        tagView.setBackgroundTintList(ContextCompat.getColorStateList(tagView.getContext(), R.color.__res_0x7f06155f));
        ViewExtensionsKt.LJIIIIZZ(tagView);
    }

    public static void LJIIL(int i, String pageKey, String id) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(id, "id");
        EventBusWrapper.post(new C10CM(i, pageKey, id));
    }

    public static void LJIIJJI(C10CJ c10cj, String str, String str2, Context context) throws UnsupportedEncodingException {
        if (str2 != null) {
            try {
                String strDecode = URLDecoder.decode(str2, "UTF-8");
                String str3 = c10cj.LIZ;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, strDecode);
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
                C0IIG.LIZIZ(str3, str, strDecode, smartRouteBuildRoute, null);
                return;
            } catch (UnsupportedEncodingException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.con2.pad17", "jutnepagbsc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cannot decode url:");
                sb.append(str2);
                C109X.LIZIZ("PadTheaterController", StringBuilderCache.release(sb));
                return;
            }
        }
        C109X.LIZIZ("PadTheaterController", "jumpToNewPageBySchema:schema is null!!");
    }

    public static void LJIIJ(Context context, String str, String str2, String str3, C10CJ c10cj, C10CJ c10cj2, Bundle bundle) {
        String str4;
        if (PadCinemaExperiment.LIZ() && bundle != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://theater/");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.open();
            return;
        }
        if (C10CH.LIZIZ(c10cj, c10cj2)) {
            str4 = "kid_channel";
        } else {
            str4 = "";
        }
        RelatedVideoEnterParams relatedVideoEnterParams = new RelatedVideoEnterParams(null, str, "long_video", str3, "", "", "", "related", null, "0", null, 65, null, -1, null, null, null, new RelatedVideoExtraParams(), null, null);
        relatedVideoEnterParams.LJIIL(str4);
        relatedVideoEnterParams.LJIJI(MapsKt__MapsKt.mapOf(TuplesKt.to("module", str2), TuplesKt.to("sub_tab_type", str2)));
        C1700180uEf.LIZ(context, relatedVideoEnterParams);
    }

    public static Bundle LIZJ(String str, String str2, PadChannelSectionType padChannelSectionType, String str3, C10CJ c10cj, C10CJ c10cj2, C09H8 c09h8) {
        String str4;
        int value;
        int iMax;
        if (PadCinemaExperiment.LIZ() && c09h8 != null) {
            Bundle bundle = new Bundle();
            bundle.putString("forbid_load_more", ProfileManager.VERSION);
            bundle.putString("previous_page", str3);
            bundle.putString("album_id", str);
            List<String> listLJJIZ = c09h8.LJJIZ();
            if (listLJJIZ != null) {
                C10CE c10ce = LIZ;
                if (str == null) {
                    str = "";
                }
                c10ce.getClass();
                int iIndexOf = listLJJIZ.indexOf(str);
                int size = 0;
                if (iIndexOf == -1) {
                    iMax = 0;
                } else {
                    iMax = Math.max(0, iIndexOf - 10);
                }
                int iMin = Math.min(listLJJIZ.size(), iMax + 20);
                if (iMin >= 0) {
                    if (iMin > listLJJIZ.size()) {
                        size = listLJJIZ.size();
                    } else {
                        size = iMin;
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLJJIZ.subList(iMax, size));
                if (mutableList != null) {
                    bundle.putString("album_ids", CollectionsKt___CollectionsKt.joinToString$default(mutableList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                }
            }
            if (c09h8.LLLLIIL()) {
                str4 = "sky_light_click";
            } else if (padChannelSectionType == PadChannelSectionType.HISTORY) {
                str4 = "history_card_click";
            } else if (padChannelSectionType != null && C10B7.LIZ(padChannelSectionType.getType())) {
                str4 = "recommend_card_click";
            } else {
                str4 = "cover_click";
            }
            bundle.putString("enter_method", str4);
            if (C10CH.LIZIZ(c10cj, c10cj2)) {
                if (c09h8.LLLLIIL()) {
                    value = TheaterScene.PadChildSkyLight.getValue();
                } else {
                    value = TheaterScene.PadChildSecondPage.getValue();
                }
            } else if (C10CH.LIZJ(c10cj)) {
                value = TheaterScene.PadCinemaTab.getValue();
            } else {
                value = TheaterScene.Unknown.getValue();
            }
            bundle.putInt("enter_scene", value);
            HashMap map = new HashMap();
            map.put("module", str2);
            map.put("sub_tab_type", str2);
            bundle.putString("tracker_params", FormatExtensionKtKt.toJSONString(map));
            return bundle;
        }
        return null;
    }

    public static void LJIILIIL(Context context, C19244810Ap c19244810Ap, C10CJ pageKey, String sectionName, C10CJ c10cj, Integer num, PadChannelSectionType padChannelSectionType, C09H8 c09h8) throws UnsupportedEncodingException {
        String strLIZJ;
        String queryParameter;
        C10B1 c10b1;
        C19245710Ay c19245710Ay;
        C1315710kEY c1315710kEY;
        C831120WcF c831120WcF;
        C19245910Ba c19245910Ba;
        String strLJFF;
        C19245910Ba c19245910Ba2;
        String strLIZLLL;
        C10CG c10cg;
        String strLIZ;
        String strLIZ2;
        C10CG c10cg2;
        C10CG c10cg3;
        String strLJIIIZ;
        C10CG c10cg4;
        String strLIZ3;
        String idStr;
        Room room;
        Room room2;
        String strLIZIZ;
        C0CYO c0cyo;
        C0CYO c0cyo2;
        String strLIZJ2;
        String strLIZLLL2;
        C10C9 c10c9;
        C10C9 c10c92;
        String strLIZIZ2;
        Long lLIZ;
        C427090Gi8 c427090Gi8;
        C427090Gi8 c427090Gi82;
        String str;
        SeriesStructV2 seriesStructV2;
        String uniqueId;
        IPlayletActivityStartService iPlayletActivityStartServiceLIZLLL;
        User user;
        String str2;
        SeriesStructV2 seriesStructV22;
        C409560Fux c409560Fux;
        C409560Fux c409560Fux2;
        String strLIZ4;
        C409550Fuw c409550Fuw;
        C409550Fuw c409550Fuw2;
        String strLIZ5;
        String str3;
        Episode episode;
        Episode episode2;
        Aweme aweme;
        String aid;
        Aweme aweme2;
        String groupIdForMob;
        User user2;
        User user3;
        String uid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        if (c19244810Ap != null) {
            String strLIZ6 = C10CL.LIZ(pageKey, c10cj);
            int iLJII = c19244810Ap.LJII();
            String str4 = "";
            if (iLJII == PadChannelCardDataType.USER.getValue()) {
                C10CE c10ce = LIZ;
                int iLJII2 = c19244810Ap.LJII();
                String str5 = pageKey.LIZ;
                Object objLIZJ = c19244810Ap.LIZJ();
                if ((objLIZJ instanceof User) && (user3 = (User) objLIZJ) != null && (uid = user3.getUid()) != null) {
                    str4 = uid;
                }
                c10ce.getClass();
                LJIIL(iLJII2, str5, str4);
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ2 = c19244810Ap.LIZJ();
                if ((objLIZJ2 instanceof User) && (user2 = (User) objLIZJ2) != null) {
                    Bundle bundle = new Bundle();
                    if (C10CH.LIZIZ(pageKey, c10cj)) {
                        bundle.putString("enter_method", "kid_channel");
                    }
                    bundle.putString("sub_tab_type", sectionName);
                    bundle.putString("previous_page", strLIZ6);
                    String str6 = pageKey.LIZ;
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://user/profile/");
                    smartRouteBuildRoute.withParam("uid", user2.getUid());
                    smartRouteBuildRoute.withParam("sec_user_id", user2.getSecUid());
                    smartRouteBuildRoute.withParam("profile_enterprise_type", user2.getCommerceUserLevel());
                    smartRouteBuildRoute.withParam(bundle);
                    C0IIG.LIZIZ(str6, sectionName, "aweme://user/profile/", smartRouteBuildRoute, null);
                    return;
                }
                return;
            }
            if (iLJII == PadChannelCardDataType.AWEME.getValue()) {
                C10CE c10ce2 = LIZ;
                int iLJII3 = c19244810Ap.LJII();
                String str7 = pageKey.LIZ;
                Object objLIZJ3 = c19244810Ap.LIZJ();
                if ((objLIZJ3 instanceof Aweme) && (aweme2 = (Aweme) objLIZJ3) != null && (groupIdForMob = aweme2.getGroupIdForMob()) != null) {
                    str4 = groupIdForMob;
                }
                c10ce2.getClass();
                LJIIL(iLJII3, str7, str4);
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ4 = c19244810Ap.LIZJ();
                if (objLIZJ4 instanceof Aweme) {
                    aweme = (Aweme) objLIZJ4;
                } else {
                    aweme = null;
                }
                Bundle bundle2 = new Bundle();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                bundle2.putString("id", aid);
                bundle2.putString("video_from", strLIZ6);
                bundle2.putString("refer", strLIZ6);
                if (C10CH.LIZIZ(pageKey, c10cj)) {
                    bundle2.putString("enter_method", "kid_channel");
                }
                bundle2.putString("sub_tab_type", sectionName);
                bundle2.putString("previous_page", strLIZ6);
                String str8 = pageKey.LIZ;
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "aweme://aweme/detail/");
                smartRouteBuildRoute2.withParam(bundle2);
                C0IIG.LIZIZ(str8, sectionName, "aweme://aweme/detail/", smartRouteBuildRoute2, null);
                return;
            }
            if (iLJII == PadChannelCardDataType.EPISODE.getValue()) {
                C10CE c10ce3 = LIZ;
                int iLJII4 = c19244810Ap.LJII();
                String str9 = pageKey.LIZ;
                Object objLIZJ5 = c19244810Ap.LIZJ();
                if (!(objLIZJ5 instanceof EpisodeInfo) || (episode2 = (Episode) objLIZJ5) == null || (str3 = episode2.idStr) == null) {
                    str3 = "";
                }
                c10ce3.getClass();
                LJIIL(iLJII4, str9, str3);
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ6 = c19244810Ap.LIZJ();
                if (!(objLIZJ6 instanceof EpisodeInfo) || (episode = (Episode) objLIZJ6) == null) {
                    return;
                }
                String strLIZ7 = C10CL.LIZ(pageKey, c10cj);
                C937490aOW c937490aOW = new C937490aOW(context, episode.getId());
                Bundle bundle3 = new Bundle();
                bundle3.putString("enter_from_merge", strLIZ7);
                bundle3.putString("enter_method", "live_cover");
                bundle3.putString("sub_tab_type", sectionName);
                Lazy lazy = PadUiUtil.LIZ;
                AppContextManager.INSTANCE.getApplicationContext();
                bundle3.putString("is_pad_landscape", String.valueOf(PadUiUtil.LIZIZ() ? 1 : 0));
                bundle3.putLong("vs_episode_id", episode.getId());
                String str10 = episode.seasonId;
                if (str10 != null) {
                    str4 = str10;
                }
                bundle3.putString("vs_ep_group_id", str4);
                bundle3.putString("is_from_pad", ProfileManager.VERSION);
                bundle3.putString("log_pb", episode.getLogPb());
                bundle3.putString("request_id", episode.requestLogID);
                c937490aOW.LJI = bundle3;
                c937490aOW.LIZJ = 16;
                VSRoomLog.LJJIL.getClass();
                for (Map.Entry entry : ((HashMap) VSRoomLog.Companion.LIZIZ(episode).LIZIZ()).entrySet()) {
                    bundle3.putString((String) entry.getKey(), (String) entry.getValue());
                }
                LiveOuterService.LLLLLLIL().LJJLIL();
                C620150ODy.LIZ.LJI(c937490aOW, null);
                return;
            }
            if (iLJII == PadChannelCardDataType.XIGUA.getValue()) {
                C10CE c10ce4 = LIZ;
                int iLJII5 = c19244810Ap.LJII();
                String str11 = pageKey.LIZ;
                Object objLIZJ7 = c19244810Ap.LIZJ();
                if ((objLIZJ7 instanceof C409550Fuw) && (c409550Fuw2 = (C409550Fuw) objLIZJ7) != null && (strLIZ5 = c409550Fuw2.LIZ()) != null) {
                    str4 = strLIZ5;
                }
                c10ce4.getClass();
                LJIIL(iLJII5, str11, str4);
                Object objLIZJ8 = c19244810Ap.LIZJ();
                if (!(objLIZJ8 instanceof C409550Fuw) || (c409550Fuw = (C409550Fuw) objLIZJ8) == null) {
                    return;
                }
                String strLIZJ3 = c409550Fuw.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jumpSchema = ");
                sb.append(strLIZJ3);
                C109X.LIZ("PadTheaterController", StringBuilderCache.release(sb));
                String str12 = pageKey.LIZ;
                SmartRoute smartRouteBuildRoute3 = SmartRouter.buildRoute(context, strLIZJ3);
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute3, "buildRoute(...)");
                C0IIG.LIZIZ(str12, sectionName, strLIZJ3, smartRouteBuildRoute3, null);
                return;
            }
            if (iLJII == PadChannelCardDataType.CAMPAIGN.getValue()) {
                C10CE c10ce5 = LIZ;
                int iLJII6 = c19244810Ap.LJII();
                String str13 = pageKey.LIZ;
                Object objLIZJ9 = c19244810Ap.LIZJ();
                if ((objLIZJ9 instanceof C409560Fux) && (c409560Fux2 = (C409560Fux) objLIZJ9) != null && (strLIZ4 = c409560Fux2.LIZ()) != null) {
                    str4 = strLIZ4;
                }
                c10ce5.getClass();
                LJIIL(iLJII6, str13, str4);
                Object objLIZJ10 = c19244810Ap.LIZJ();
                if (!(objLIZJ10 instanceof C409560Fux) || (c409560Fux = (C409560Fux) objLIZJ10) == null) {
                    return;
                }
                String str14 = pageKey.LIZ;
                String strLIZJ4 = c409560Fux.LIZJ();
                SmartRoute smartRouteBuildRoute4 = SmartRouter.buildRoute(context, c409560Fux.LIZJ());
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute4, "buildRoute(...)");
                C0IIG.LIZIZ(str14, sectionName, strLIZJ4, smartRouteBuildRoute4, null);
                return;
            }
            if (iLJII == PadChannelCardDataType.SERIES.getValue()) {
                C10CE c10ce6 = LIZ;
                int iLJII7 = c19244810Ap.LJII();
                String str15 = pageKey.LIZ;
                Object objLIZJ11 = c19244810Ap.LIZJ();
                if (!(objLIZJ11 instanceof SeriesStructV2) || (seriesStructV22 = (SeriesStructV2) objLIZJ11) == null || (str = seriesStructV22.seriesId) == null) {
                    str = "";
                }
                c10ce6.getClass();
                LJIIL(iLJII7, str15, str);
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ12 = c19244810Ap.LIZJ();
                if (objLIZJ12 instanceof SeriesStructV2) {
                    seriesStructV2 = (SeriesStructV2) objLIZJ12;
                    if (seriesStructV2 != null && (str2 = seriesStructV2.watchedItem) != null) {
                        str4 = str2;
                    }
                } else {
                    seriesStructV2 = null;
                }
                PlayletVideoParam playletVideoParam = new PlayletVideoParam();
                playletVideoParam.setPlayletInfo(seriesStructV2);
                playletVideoParam.setPreviousPage(C10CL.LIZ(pageKey, c10cj));
                playletVideoParam.setFeedGroupIdForPlayletVideo(str4);
                playletVideoParam.setShowDialogPlayletList(false);
                if (seriesStructV2 != null && (user = seriesStructV2.author) != null) {
                    uniqueId = user.getUniqueId();
                } else {
                    uniqueId = null;
                }
                playletVideoParam.setUserId(uniqueId);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("{\"sub_tab_type\":\"");
                sb2.append(sectionName);
                sb2.append("\"}");
                playletVideoParam.setLogExtra(StringBuilderCache.release(sb2));
                playletVideoParam.setEntrance(sectionName);
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletActivityStartService.class, false);
                if (serviceFromMap != null) {
                    iPlayletActivityStartServiceLIZLLL = (IPlayletActivityStartService) serviceFromMap;
                } else {
                    iPlayletActivityStartServiceLIZLLL = ActivityStartService.LIZLLL();
                }
                iPlayletActivityStartServiceLIZLLL.startVideoPlayActivity(context, playletVideoParam, str4);
                return;
            }
            if (iLJII == PadChannelCardDataType.APPOINTMENT.getValue()) {
                C10CE c10ce7 = LIZ;
                int iLJII8 = c19244810Ap.LJII();
                String str16 = pageKey.LIZ;
                Object objLIZJ13 = c19244810Ap.LIZJ();
                if ((objLIZJ13 instanceof C427090Gi8) && (c427090Gi82 = (C427090Gi8) objLIZJ13) != null) {
                    lLIZ = c427090Gi82.LIZ();
                } else {
                    lLIZ = null;
                }
                String strValueOf = String.valueOf(lLIZ);
                c10ce7.getClass();
                LJIIL(iLJII8, str16, strValueOf);
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ14 = c19244810Ap.LIZJ();
                if (!(objLIZJ14 instanceof C427090Gi8) || (c427090Gi8 = (C427090Gi8) objLIZJ14) == null) {
                    return;
                }
                try {
                    String strLIZLLL3 = c427090Gi8.LIZLLL();
                    if (strLIZLLL3 == null) {
                        return;
                    }
                    Uri.Builder builderAppendQueryParameter = Uri.parse("sslocal://webcast_room").buildUpon().appendQueryParameter("room_id", new JSONObject(strLIZLLL3).optString("id")).appendQueryParameter("enter_from_merge", strLIZ6);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("{\"sub_tab_type\":\"");
                    sb3.append(sectionName);
                    sb3.append("\"}");
                    String string = builderAppendQueryParameter.appendQueryParameter("extra_params", StringBuilderCache.release(sb3)).appendQueryParameter("enter_method", "live_cover").build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String str17 = pageKey.LIZ;
                    SmartRoute smartRouteBuildRoute5 = SmartRouter.buildRoute(context, string);
                    Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute5, "buildRoute(...)");
                    C0IIG.LIZIZ(str17, sectionName, string, smartRouteBuildRoute5, null);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.con2.pad17", "jutapp5pla", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("jumpToAppointmentPlayer fail, exception msg: ");
                    sb4.append(e.getMessage());
                    C109X.LIZIZ("PadTheaterController", StringBuilderCache.release(sb4));
                    return;
                }
            }
            if (iLJII == PadChannelCardDataType.BANNER.getValue()) {
                C10CE c10ce8 = LIZ;
                int iLJII9 = c19244810Ap.LJII();
                String str18 = pageKey.LIZ;
                Object objLIZJ15 = c19244810Ap.LIZJ();
                if ((objLIZJ15 instanceof C10C9) && (c10c92 = (C10C9) objLIZJ15) != null && (strLIZIZ2 = c10c92.LIZIZ()) != null) {
                    str4 = strLIZIZ2;
                }
                c10ce8.getClass();
                LJIIL(iLJII9, str18, str4);
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ16 = c19244810Ap.LIZJ();
                if ((objLIZJ16 instanceof C10C9) && (c10c9 = (C10C9) objLIZJ16) != null) {
                    strLIZLLL2 = c10c9.LIZLLL();
                } else {
                    strLIZLLL2 = null;
                }
                LJIIJJI(pageKey, sectionName, strLIZLLL2, context);
                return;
            }
            if (iLJII == PadChannelCardDataType.VAJRA.getValue()) {
                C10CE c10ce9 = LIZ;
                int iLJII10 = c19244810Ap.LJII();
                String str19 = pageKey.LIZ;
                c10ce9.getClass();
                LJIIL(iLJII10, str19, "");
                Object objLIZJ17 = c19244810Ap.LIZJ();
                if ((objLIZJ17 instanceof C0CYO) && (c0cyo2 = (C0CYO) objLIZJ17) != null && (strLIZJ2 = c0cyo2.LIZJ()) != null) {
                    str4 = strLIZJ2;
                }
                if (C10CH.LIZIZ(pageKey, c10cj)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                    C0XJG.LIZ(pageKey, c10cj, "pad_vajra_module_click", eventMapBuilderNewBuilder, str4, 16);
                } else {
                    C192402108v.LJI(str4);
                }
                Object objLIZJ18 = c19244810Ap.LIZJ();
                if ((objLIZJ18 instanceof C0CYO) && (c0cyo = (C0CYO) objLIZJ18) != null) {
                    strLIZIZ = c0cyo.LIZIZ();
                    if (strLIZIZ != null) {
                        strLIZIZ = Uri.parse(strLIZIZ).buildUpon().appendQueryParameter("enable_light", String.valueOf(num)).build().toString();
                    }
                } else {
                    strLIZIZ = null;
                }
                LJIIJJI(pageKey, sectionName, strLIZIZ, context);
                return;
            }
            if (iLJII == PadChannelCardDataType.LIVE_ROOM.getValue()) {
                C10CE c10ce10 = LIZ;
                int iLJII11 = c19244810Ap.LJII();
                String str20 = pageKey.LIZ;
                Object objLIZJ19 = c19244810Ap.LIZJ();
                if (!(objLIZJ19 instanceof Room) || (room2 = (Room) objLIZJ19) == null || (idStr = room2.getIdStr()) == null) {
                    idStr = "";
                }
                c10ce10.getClass();
                LJIIL(iLJII11, str20, idStr);
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ20 = c19244810Ap.LIZJ();
                if (!(objLIZJ20 instanceof Room) || (room = (Room) objLIZJ20) == null) {
                    return;
                }
                String idStr2 = room.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr2, "<get-idStr>(...)");
                Uri.Builder builderAppendQueryParameter2 = Uri.parse("sslocal://webcast_room").buildUpon().appendQueryParameter("room_id", idStr2).appendQueryParameter("enter_from_merge", strLIZ6).appendQueryParameter("room_id_list", LIZIZ.toString());
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("{\"sub_tab_type\":\"");
                sb5.append(sectionName);
                sb5.append("\"}");
                String string2 = builderAppendQueryParameter2.appendQueryParameter("extra_params", StringBuilderCache.release(sb5)).appendQueryParameter("enter_method", "live_cover").build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                String str21 = pageKey.LIZ;
                SmartRoute smartRouteBuildRoute6 = SmartRouter.buildRoute(context, string2);
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute6, "buildRoute(...)");
                C0IIG.LIZIZ(str21, sectionName, string2, smartRouteBuildRoute6, null);
                return;
            }
            PadChannelCardDataType padChannelCardDataType = PadChannelCardDataType.LONG_VIDEO;
            if (iLJII == padChannelCardDataType.getValue()) {
                C10CE c10ce11 = LIZ;
                int iLJII12 = c19244810Ap.LJII();
                String str22 = pageKey.LIZ;
                Object objLIZJ21 = c19244810Ap.LIZJ();
                if ((objLIZJ21 instanceof C10CG) && (c10cg4 = (C10CG) objLIZJ21) != null && (strLIZ3 = c10cg4.LIZ()) != null) {
                    str4 = strLIZ3;
                }
                c10ce11.getClass();
                LJIIL(iLJII12, str22, str4);
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ22 = c19244810Ap.LIZJ();
                if ((objLIZJ22 instanceof C10CG) && (c10cg3 = (C10CG) objLIZJ22) != null && (strLJIIIZ = c10cg3.LJIIIZ()) != null) {
                    LJIIJJI(pageKey, sectionName, strLJIIIZ, context);
                    return;
                }
                Object objLIZJ23 = c19244810Ap.LIZJ();
                if (objLIZJ23 instanceof C10CG) {
                    c10cg = (C10CG) objLIZJ23;
                } else {
                    c10cg = null;
                }
                Object objLIZJ24 = c19244810Ap.LIZJ();
                if ((objLIZJ24 instanceof C10CG) && (c10cg2 = (C10CG) objLIZJ24) != null) {
                    strLIZ = c10cg2.LIZ();
                } else {
                    strLIZ = null;
                }
                Bundle bundleLIZJ = LIZJ(strLIZ, sectionName, padChannelSectionType, strLIZ6, pageKey, c10cj, c09h8);
                if (c10cg != null) {
                    strLIZ2 = c10cg.LIZ();
                } else {
                    strLIZ2 = null;
                }
                LJIIJ(context, strLIZ2, sectionName, strLIZ6, pageKey, c10cj, bundleLIZJ);
                return;
            }
            if (iLJII == PadChannelCardDataType.MINI_GAME.getValue()) {
                C10CE c10ce12 = LIZ;
                int iLJII13 = c19244810Ap.LJII();
                String str23 = pageKey.LIZ;
                Object objLIZJ25 = c19244810Ap.LIZJ();
                if ((objLIZJ25 instanceof C19245910Ba) && (c19245910Ba2 = (C19245910Ba) objLIZJ25) != null && (strLIZLLL = c19245910Ba2.LIZLLL()) != null) {
                    str4 = strLIZLLL;
                }
                c10ce12.getClass();
                LJIIL(iLJII13, str23, str4);
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ26 = c19244810Ap.LIZJ();
                if (!(objLIZJ26 instanceof C19245910Ba) || (c19245910Ba = (C19245910Ba) objLIZJ26) == null || (strLJFF = c19245910Ba.LJFF()) == null) {
                    return;
                }
                LJIIJJI(pageKey, sectionName, strLJFF, context);
                return;
            }
            if (iLJII == PadChannelCardDataType.HISTORY.getValue()) {
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ27 = c19244810Ap.LIZJ();
                if (!(objLIZJ27 instanceof C831120WcF) || (c831120WcF = (C831120WcF) objLIZJ27) == null) {
                    return;
                }
                C10CE c10ce13 = LIZ;
                int iLJII14 = c19244810Ap.LJII();
                String str24 = pageKey.LIZ;
                String strLIZIZ3 = c831120WcF.LIZIZ();
                if (strLIZIZ3 != null) {
                    str4 = strLIZIZ3;
                }
                c10ce13.getClass();
                LJIIL(iLJII14, str24, str4);
                if (c831120WcF.LJFF() == 1) {
                    LJIIJ(context, c831120WcF.LIZJ(), sectionName, strLIZ6, pageKey, c10cj, LIZJ(c831120WcF.LIZJ(), sectionName, padChannelSectionType, strLIZ6, pageKey, c10cj, c09h8));
                    return;
                }
                String strLIZJ5 = c831120WcF.LIZJ();
                if (strLIZJ5 == null) {
                    return;
                }
                LJIIJJI(pageKey, sectionName, strLIZJ5, context);
                return;
            }
            if (iLJII == PadChannelCardDataType.TEEN_ALBUM.getValue()) {
                C10CF.LIZ(pageKey, c10cj, sectionName, c19244810Ap);
                Object objLIZJ28 = c19244810Ap.LIZJ();
                if (!(objLIZJ28 instanceof C1315710kEY) || (c1315710kEY = (C1315710kEY) objLIZJ28) == null) {
                    return;
                }
                C10CE c10ce14 = LIZ;
                int iLJII15 = c19244810Ap.LJII();
                String str25 = pageKey.LIZ;
                String strLIZJ6 = c1315710kEY.LIZJ();
                if (strLIZJ6 != null) {
                    str4 = strLIZJ6;
                }
                c10ce14.getClass();
                LJIIL(iLJII15, str25, str4);
                TeenModeServiceProxy.INSTANCE.openTeenDetailPage(context, strLIZ6, c1315710kEY, strLIZ6, "pad_kids");
                return;
            }
            if (iLJII == PadChannelCardDataType.SKYLIGHT_GAME.getValue()) {
                Object objLIZJ29 = c19244810Ap.LIZJ();
                if (!(objLIZJ29 instanceof C19245710Ay) || (c19245710Ay = (C19245710Ay) objLIZJ29) == null) {
                    return;
                }
                C831450Wcm.LIZ(PadGameSLGameShowOrClick.MP_CLICK, c19245710Ay.LIZJ(), c19245710Ay.LJ());
                Lazy lazy2 = PadGameSkyLightController.LIZ;
                PadGameSkyLightController.LJ(context, "hot_item", c19245710Ay.LJII());
                return;
            }
            if (iLJII == PadChannelCardDataType.SKYLIGHT_LIVE.getValue()) {
                Object objLIZJ30 = c19244810Ap.LIZJ();
                if (!(objLIZJ30 instanceof C10B1) || (c10b1 = (C10B1) objLIZJ30) == null) {
                    return;
                }
                Lazy lazy3 = PadGameSkyLightController.LIZ;
                String strLJI = c10b1.LJI();
                String strLJII = c10b1.LJII();
                if (strLJII == null) {
                    strLJII = "";
                }
                String strLJ = c10b1.LJ();
                if (strLJ == null) {
                    strLJ = "";
                }
                if (strLJI == null) {
                    return;
                }
                Uri uri = Uri.parse(strLJI);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String string3 = PadGameSkyLightController.LIZ(uri, CollectionsKt__CollectionsKt.arrayListOf(new Pair("enter_from_merge", "homepage_pad_game"), new Pair("enter_method", "video_head"), new Pair("author_id", strLJII), new Pair("request_id", strLJ))).buildUpon().build().toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                SmartRoute smartRouteBuildRoute7 = SmartRouter.buildRoute(context, string3);
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute7, "buildRoute(...)");
                C0IIG.LIZIZ("homepage_pad_game", "live_item", string3, smartRouteBuildRoute7, null);
                return;
            }
            C10CI c10ciLJIIIZ = c19244810Ap.LJIIIZ();
            if (c10ciLJIIIZ == null || (strLIZJ = c10ciLJIIIZ.LIZJ()) == null) {
                return;
            }
            LIZ.getClass();
            LJIIJJI(pageKey, sectionName, strLIZJ, context);
            if (!C10CH.LIZIZ(pageKey, c10cj) || (queryParameter = Uri.parse(URLDecoder.decode(strLIZJ, "UTF-8")).getQueryParameter("album_id")) == null) {
                return;
            }
            LJIIL(padChannelCardDataType.getValue(), pageKey.LIZ, queryParameter);
        }
    }
}
