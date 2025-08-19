package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureRelatedTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.12tZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19941812tZ extends C19948612uf implements InterfaceC19936012sd {
    public static final C19941812tZ b = new C19941812tZ();
    public static boolean c = true;
    public static boolean d;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureRelatedTypeConfig fTypeRelated;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeRelated = features.getFTypeRelated()) != null && fTypeRelated.getEnable()) {
            d = true;
            if (c) {
                c = false;
                C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.12vj
                    public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"bottom_bar_show", "bottom_bar_click", "bar_stay_time", "related_video_tab_show", "related_video_tab_slide", "related_video_tab_click", "video_title", "video_title_click", "video_play", "video_play_end", "enter_search"});

                    @Override // X.InterfaceC594602Dl
                    public final Set<String> LIZ() {
                        return b;
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // X.InterfaceC594602Dl
                    public final void LIZIZ(String event, C19948512ue params) {
                        String strLJIIIZ;
                        String strLJIIIZ2;
                        AbstractC19939512tC abstractC19939512tCLJ;
                        String strLJIIIZ3;
                        AbstractC19939512tC abstractC19939512tCLJ2;
                        String strLJIIIZ4;
                        AbstractC19939512tC abstractC19939512tCLJ3;
                        AbstractC19939512tC abstractC19939512tCLJ4;
                        String strLJIIIZ5;
                        AbstractC19939512tC abstractC19939512tCLJ5;
                        String strLJIIIZ6;
                        AbstractC19939512tC abstractC19939512tCLJ6;
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (!b.contains(event)) {
                        }
                        switch (event.hashCode()) {
                            case -1617968008:
                                if (event.equals("video_play")) {
                                    String strLJIIIZ7 = params.LJIIIZ("enter_from");
                                    if (Intrinsics.areEqual(strLJIIIZ7, "related_video_page")) {
                                        AbstractC19939512tC abstractC19939512tCLJ7 = C19939612tD.LJ(params.LJIIIZ("ancestor_group_id"));
                                        if (abstractC19939512tCLJ7 != null) {
                                            if (Intrinsics.areEqual(params.LJIIIZ("ancestor_enter_method"), "video_title")) {
                                                abstractC19939512tCLJ7.LIZ("tile_play", 1, false);
                                                break;
                                            } else if (Intrinsics.areEqual(params.LJIIIZ("ancestor_enter_method"), "bottom_bar")) {
                                                abstractC19939512tCLJ7.LIZ("bar_play", 1, false);
                                                break;
                                            }
                                        }
                                    } else if (Intrinsics.areEqual(strLJIIIZ7, "recommend_page") && (abstractC19939512tCLJ6 = C19939612tD.LJ(params.LJIIIZ("from_group_id"))) != null) {
                                        abstractC19939512tCLJ6.LIZ("rec_play", 1, false);
                                        break;
                                    }
                                }
                                break;
                            case -1182871609:
                                if (event.equals("bar_stay_time") && (strLJIIIZ6 = params.LJIIIZ("bar_name")) != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ6, (CharSequence) "related_video", false, 2, (Object) null)) {
                                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("group_id")), "bar_time", Integer.valueOf(params.LJFF("duration")));
                                    break;
                                }
                                break;
                            case -514688785:
                                if (event.equals("enter_search")) {
                                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("group_id")), "enter_search", 1);
                                    break;
                                }
                                break;
                            case -485811591:
                                if (event.equals("title_toast_close")) {
                                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("group_id")), "rec_stay", Integer.valueOf(params.LJFF("toast_play_time")));
                                    break;
                                }
                                break;
                            case -471041486:
                                if (event.equals("title_toast_slide")) {
                                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("group_id")), "rec_slide", 1);
                                    break;
                                }
                                break;
                            case 282427540:
                                if (event.equals("video_play_end")) {
                                    String strLJIIIZ8 = params.LJIIIZ("enter_from");
                                    if (Intrinsics.areEqual(strLJIIIZ8, "related_video_page")) {
                                        AbstractC19939512tC abstractC19939512tCLJ8 = C19939612tD.LJ(params.LJIIIZ("ancestor_group_id"));
                                        if (abstractC19939512tCLJ8 != null) {
                                            int iLJFF = params.LJFF("play_duration");
                                            if (Intrinsics.areEqual(params.LJIIIZ("ancestor_enter_method"), "video_title")) {
                                                abstractC19939512tCLJ8.LIZ("tile_play_time", Integer.valueOf(iLJFF), false);
                                                break;
                                            } else if (Intrinsics.areEqual(params.LJIIIZ("ancestor_enter_method"), "bottom_bar")) {
                                                abstractC19939512tCLJ8.LIZ("bar_play_time", Integer.valueOf(iLJFF), false);
                                                break;
                                            }
                                        }
                                    } else if (Intrinsics.areEqual(strLJIIIZ8, "recommend_page") && (abstractC19939512tCLJ5 = C19939612tD.LJ(params.LJIIIZ("from_group_id"))) != null) {
                                        abstractC19939512tCLJ5.LIZ("rec_play_time", Integer.valueOf(params.LJFF("play_duration")), false);
                                        break;
                                    }
                                }
                                break;
                            case 339968829:
                                if (event.equals("bottom_bar_show") && (strLJIIIZ5 = params.LJIIIZ("bar_name")) != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ5, (CharSequence) "related_video", false, 2, (Object) null)) {
                                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("group_id")), "bar_show", 1);
                                    break;
                                }
                                break;
                            case 351555974:
                                if (event.equals("related_video_tab_click") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "related_video_page")) {
                                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("ancestor_group_id")), "tab_clk", 1);
                                    break;
                                }
                                break;
                            case 366332335:
                                if (event.equals("related_video_tab_slide") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "related_video_page") && (abstractC19939512tCLJ4 = C19939612tD.LJ(params.LJIIIZ("ancestor_group_id"))) != null) {
                                    abstractC19939512tCLJ4.LIZ("tab_slide", 1, false);
                                    break;
                                }
                                break;
                            case 954632796:
                                if (event.equals("title_toast_show")) {
                                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("group_id")), "rec_show", 1);
                                    break;
                                }
                                break;
                            case 1258739519:
                                if (event.equals("related_video_tab_show") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "related_video_page")) {
                                    C19948712ug.LIZ(C19939612tD.LJ(params.LJIIIZ("ancestor_group_id")), "tab_show", 1);
                                    break;
                                }
                                break;
                            case 1386221972:
                                if (event.equals("video_title") && Intrinsics.areEqual(params.LJIIIZ("action_type"), "enter_related_video") && (abstractC19939512tCLJ3 = C19939612tD.LJ((strLJIIIZ4 = params.LJIIIZ("group_id")))) != null) {
                                    abstractC19939512tCLJ3.LIZ("title_clk", 1, false);
                                    abstractC19939512tCLJ3.LJI("title_clk_ms", Long.valueOf(System.currentTimeMillis()), false);
                                    boolean zEquals = TextUtils.equals(params.LJIIIZ("click_region"), "spread");
                                    abstractC19939512tCLJ3.LIZ("title_sp_clk", Integer.valueOf(zEquals ? 1 : 0), false);
                                    C19948512ue c19948512ue = new C19948512ue();
                                    c19948512ue.LJIIJJI(strLJIIIZ4, "aweme_id");
                                    c19948512ue.LJIIJJI(Integer.valueOf(zEquals ? 1 : 0), "isSpread");
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.onNotifyCommonEvent("related_title_click", c19948512ue);
                                    break;
                                }
                                break;
                            case 1634450205:
                                if (event.equals("video_title_click") && (abstractC19939512tCLJ2 = C19939612tD.LJ((strLJIIIZ3 = params.LJIIIZ("group_id")))) != null) {
                                    abstractC19939512tCLJ2.LIZ("title_mask_clk", 1, false);
                                    abstractC19939512tCLJ2.LJI("title_mask_clk_ms", Long.valueOf(System.currentTimeMillis()), false);
                                    C19948512ue c19948512ue2 = new C19948512ue();
                                    abstractC19939512tCLJ2.LIZ("title_mask_clk_btn", Integer.valueOf(Intrinsics.areEqual(c19948512ue2.LJIIIZ("click_method"), "click_btn") ? 1 : 0), false);
                                    int iLJFF2 = c19948512ue2.LJFF("is_fold");
                                    c19948512ue2.LJIIJJI(strLJIIIZ3, "aweme_id");
                                    c19948512ue2.LJIIJJI(Integer.valueOf(iLJFF2), "is_fold");
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.onNotifyCommonEvent("related_title_mask_click", c19948512ue2);
                                    break;
                                }
                                break;
                            case 1934435656:
                                if (event.equals("bottom_bar_click") && (strLJIIIZ = params.LJIIIZ("bar_name")) != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ, (CharSequence) "related_video", false, 2, (Object) null) && (abstractC19939512tCLJ = C19939612tD.LJ((strLJIIIZ2 = params.LJIIIZ("group_id")))) != null) {
                                    abstractC19939512tCLJ.LIZ("bar_clk", 1, false);
                                    abstractC19939512tCLJ.LJI("bar_clk_ms", Long.valueOf(System.currentTimeMillis()), false);
                                    C19948512ue c19948512ue3 = new C19948512ue();
                                    c19948512ue3.LJIIJJI(strLJIIIZ2, "aweme_id");
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.onNotifyCommonEvent("related_bar_click", c19948512ue3);
                                    break;
                                }
                                break;
                        }
                    }
                });
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_enter_background", b);
            }
            C19939312tA c19939312tA = C19939312tA.LJIIL;
            if (!c19939312tA.LJI && fTypeRelated.containSubType("related_title")) {
                c19939312tA.LJI = true;
                if (fTypeRelated.getEnableSave()) {
                    c19939312tA.LJII = true;
                }
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("related_title_click", b);
            }
            C19941912ta c19941912ta = C19941912ta.LJIIL;
            if (!c19941912ta.LJI && fTypeRelated.containSubType("related_bar")) {
                c19941912ta.LJI = true;
                if (fTypeRelated.getEnableSave()) {
                    c19941912ta.LJII = true;
                }
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("related_bar_click", b);
            }
            C19939212t9 c19939212t9 = C19939212t9.LJIIL;
            if (!c19939212t9.LJI && fTypeRelated.containSubType("related_rec")) {
                c19939212t9.LJI = true;
                if (fTypeRelated.getEnableSave()) {
                    c19939212t9.LJII = true;
                }
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("related_title_mask_click", b);
            }
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureRelatedTypeConfig fTypeRelated;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeRelated = features.getFTypeRelated()) == null || !fTypeRelated.getEnable()) {
            return;
        }
        Aweme awemeLIZIZ = C19950212uv.LIZIZ(inputData);
        boolean zContainSubType = fTypeRelated.containSubType("related_title");
        boolean zContainSubType2 = fTypeRelated.containSubType("related_bar");
        boolean zContainSubType3 = fTypeRelated.containSubType("related_rec");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fillFeatures aid:");
        String nickname = null;
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (awemeLIZIZ != null && (author = awemeLIZIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append(" featureConfig:");
        sb.append(fTypeRelated);
        StringBuilderCache.release(sb);
        if (fTypeRelated.getRange() > 0 && zContainSubType) {
            C19939312tA.LJIIL.LIZ(fTypeRelated, config, awemeLIZIZ, inputData);
        }
        if (fTypeRelated.getRange() > 0 && zContainSubType2) {
            C19941912ta.LJIIL.LIZ(fTypeRelated, config, awemeLIZIZ, inputData);
        }
        if (fTypeRelated.getRange() > 0 && zContainSubType3) {
            C19939212t9.LJIIL.LIZ(fTypeRelated, config, awemeLIZIZ, inputData);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        String strLJIIIZ2;
        String strLJIIIZ3;
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -1448827064:
                if (type.equals("related_bar_click") && c19948512ue != null && (strLJIIIZ3 = c19948512ue.LJIIIZ("aweme_id")) != null && C19939612tD.LJ(strLJIIIZ3) != null) {
                    C19941912ta.LJIIL.LJI(strLJIIIZ3);
                    break;
                }
                break;
            case -1346553139:
                if (type.equals("related_title_click") && c19948512ue != null && (strLJIIIZ2 = c19948512ue.LJIIIZ("aweme_id")) != null && C19939612tD.LJ(strLJIIIZ2) != null) {
                    C19939312tA.LJIIL.LJI(strLJIIIZ2);
                    break;
                }
                break;
            case -933274544:
                if (type.equals("related_title_mask_click") && c19948512ue != null && (strLJIIIZ = c19948512ue.LJIIIZ("aweme_id")) != null && C19939612tD.LJ(strLJIIIZ) != null) {
                    C19939212t9.LJIIL.LJI(strLJIIIZ);
                    break;
                }
                break;
            case 424721235:
                if (type.equals("app_enter_background")) {
                    C19941912ta.LJIIL.LJII();
                    C19939312tA.LJIIL.LJII();
                    C19939212t9.LJIIL.LJII();
                    break;
                }
                break;
        }
    }
}
