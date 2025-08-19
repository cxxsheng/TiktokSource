package X;

import android.text.TextUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureC2FeedTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19949412un extends C19948612uf implements InterfaceC19936012sd {
    public static final C19949412un b = new C19949412un();
    public static boolean c = true;
    public static boolean d = true;

    /* JADX WARN: Removed duplicated region for block: B:112:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x075b A[LOOP:5: B:128:0x0755->B:130:0x075b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02d8 A[LOOP:1: B:51:0x02d2->B:53:0x02d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0517 A[LOOP:3: B:88:0x0511->B:90:0x0517, LOOP_END] */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    @Override // X.C19948612uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig r40, com.ss.ugc.clientai.core.api.SmartInputData r41) {
        /*
            Method dump skipped, instructions count: 3200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19949412un.LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig, com.ss.ugc.clientai.core.api.SmartInputData):void");
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureC2FeedTypeConfig fTypeC2Feed;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeC2Feed = features.getFTypeC2Feed()) != null && fTypeC2Feed.getEnable() && c) {
            c = false;
            C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.12uo
                public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"enter_homepage_square", "exit_homepage_square", "feed_client_click", "feed_client_show", "bar_stay_time", "inner_back", "double_column_card_refresh", "double_column_2colorball_show", "video_play", "play_time", "sys_status", "video_play_finish", "like", "favourite_video", "follow", "share_video", "click_comment_button", "dislike", "click_report"});
                public static final Set<String> c = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "favourite_video", "follow", "share_video", "click_comment_button"});
                public static final Set<String> d = SetsKt__SetsKt.setOf((Object[]) new String[]{"dislike", "click_report"});

                @Override // X.InterfaceC594602Dl
                public final Set<String> LIZ() {
                    return b;
                }

                public static void LIZJ() {
                    if (!C19949912us.LJFF) {
                        C19949912us.LJFF = true;
                        C19949912us.LJI = System.currentTimeMillis();
                    }
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // X.InterfaceC594602Dl
                public final void LIZIZ(String event, C19948512ue params) {
                    Integer numLJ;
                    Integer numLJ2;
                    String str;
                    AbstractC19939812tF abstractC19939812tFLIZJ;
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (!b.contains(event)) {
                    }
                    if (c.contains(event) && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_square")) {
                        C19949712uq c19949712uq = C19949912us.LIZIZ;
                        C19949912us c19949912usLIZ = C19949712uq.LIZ();
                        if (c19949912usLIZ == null) {
                            return;
                        } else {
                            c19949912usLIZ.LIZ("square_pos_feedback", 1, false);
                        }
                    }
                    if (d.contains(event) && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_square")) {
                        C19949712uq c19949712uq2 = C19949912us.LIZIZ;
                        C19949912us c19949912usLIZ2 = C19949712uq.LIZ();
                        if (c19949912usLIZ2 == null) {
                            return;
                        } else {
                            c19949912usLIZ2.LIZ("square_neg_feedback", 1, false);
                        }
                    }
                    switch (event.hashCode()) {
                        case -2037970127:
                            if (event.equals("double_column_2colorball_show")) {
                                C19949712uq c19949712uq3 = C19949912us.LIZIZ;
                                C19949912us c19949912usLIZ3 = C19949712uq.LIZ();
                                if (c19949912usLIZ3 != null) {
                                    c19949912usLIZ3.LIZ("square_outer_loading_cnt", 1, false);
                                    c19949912usLIZ3.LIZ("square_outer_loading_duration", Long.valueOf(params.LJII("time_perceptible")), false);
                                    break;
                                }
                            }
                            break;
                        case -1877516040:
                            if (event.equals("play_time") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_square")) {
                                String strLJIIIZ = params.LJIIIZ("from_group_id");
                                String strLJIIIZ2 = params.LJIIIZ("group_id");
                                int iLJFF = params.LJFF("duration");
                                if (TextUtils.equals(strLJIIIZ, strLJIIIZ2)) {
                                    C19939712tE c19939712tE = AbstractC19939812tF.LJFF;
                                    AbstractC19939812tF abstractC19939812tFLIZJ2 = C19939912tG.LIZJ(strLJIIIZ2);
                                    if (abstractC19939812tFLIZJ2 != null) {
                                        abstractC19939812tFLIZJ2.LIZ("play_time", Integer.valueOf(iLJFF), false);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("aid:");
                                        sb.append(strLJIIIZ2);
                                        sb.append(" duration:");
                                        sb.append(C19948712ug.LJ(abstractC19939812tFLIZJ2, "play_time", 0));
                                        StringBuilderCache.release(sb);
                                    }
                                }
                                if (iLJFF <= 2000) {
                                    C19949712uq c19949712uq4 = C19949912us.LIZIZ;
                                    C19949912us c19949912usLIZ4 = C19949712uq.LIZ();
                                    if (c19949912usLIZ4 != null) {
                                        c19949912usLIZ4.LIZ("square_inner_skip_cnt", 1, false);
                                        break;
                                    }
                                }
                            }
                            break;
                        case -1617968008:
                            if (event.equals("video_play") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_square")) {
                                String strLJIIIZ3 = params.LJIIIZ("from_group_id");
                                C19939712tE c19939712tE2 = AbstractC19939812tF.LJFF;
                                AbstractC19939812tF abstractC19939812tFLIZJ3 = C19939912tG.LIZJ(strLJIIIZ3);
                                if (abstractC19939812tFLIZJ3 != null) {
                                    abstractC19939812tFLIZJ3.LIZ("inner_feed_cnt", Float.valueOf(1.0f), false);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("fromAid:");
                                    sb2.append(strLJIIIZ3);
                                    sb2.append(" InnerFeedCnt:");
                                    sb2.append(C19948712ug.LIZJ(abstractC19939812tFLIZJ3, "inner_feed_cnt", 0.0f));
                                    StringBuilderCache.release(sb2);
                                }
                                C19949712uq c19949712uq5 = C19949912us.LIZIZ;
                                C19949712uq.LIZIZ();
                                C19949912us c19949912usLIZ5 = C19949712uq.LIZ();
                                if (c19949912usLIZ5 != null) {
                                    c19949912usLIZ5.LIZ("square_inner_vv_cnt", 1, false);
                                    break;
                                }
                            }
                            break;
                        case -1443427545:
                            if (event.equals("enter_homepage_square")) {
                                C19949712uq c19949712uq6 = C19949912us.LIZIZ;
                                C19949712uq.LIZIZ();
                                C19949912us c19949912usLIZ6 = C19949712uq.LIZ();
                                if (c19949912usLIZ6 != null) {
                                    c19949912usLIZ6.LIZ("square_enter_cnt", 1, false);
                                    LIZJ();
                                    break;
                                }
                            }
                            break;
                        case -1182871609:
                            if (event.equals("bar_stay_time") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_square") && (abstractC19939812tFLIZJ = C19939912tG.LIZJ((str = AbstractC19939812tF.LJIIJJI))) != null) {
                                abstractC19939812tFLIZJ.LIZ("inner_stay_time", Long.valueOf(params.LJII("duration")), false);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("lastClickAid:");
                                sb3.append(str);
                                sb3.append(" InnerStayTime:");
                                sb3.append(C19948712ug.LJIIIIZZ(abstractC19939812tFLIZJ, "inner_stay_time", 0L));
                                StringBuilderCache.release(sb3);
                                break;
                            }
                            break;
                        case -432484985:
                            if (event.equals("double_column_card_refresh")) {
                                C19949712uq c19949712uq7 = C19949912us.LIZIZ;
                                C19949912us c19949912usLIZ7 = C19949712uq.LIZ();
                                if (c19949912usLIZ7 != null) {
                                    c19949912usLIZ7.LIZ("square_outer_refresh_cnt", 1, false);
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.onNotifyCommonEvent("square_outer_refresh", null);
                                    break;
                                }
                            }
                            break;
                        case -407159388:
                            if (event.equals("sys_status")) {
                                C19950012ut.LIZIZ.getClass();
                                if (Intrinsics.areEqual(C19950012ut.LIZJ, "square")) {
                                    C19949712uq c19949712uq8 = C19949912us.LIZIZ;
                                    C19949712uq.LIZIZ();
                                    C19949912us c19949912usLIZ8 = C19949712uq.LIZ();
                                    if (c19949912usLIZ8 != null) {
                                        c19949912usLIZ8.LIZ("square_enter_cnt", 1, false);
                                        LIZJ();
                                        break;
                                    }
                                }
                            }
                            break;
                        case -17674694:
                            if (event.equals("video_play_finish") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_square")) {
                                C19949712uq c19949712uq9 = C19949912us.LIZIZ;
                                C19949912us c19949912usLIZ9 = C19949712uq.LIZ();
                                if (c19949912usLIZ9 != null) {
                                    c19949912usLIZ9.LIZ("square_inner_finish_cnt", 1, false);
                                    break;
                                }
                            }
                            break;
                        case 288484629:
                            if (event.equals("feed_client_click") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_square")) {
                                String strLJIIIZ4 = params.LJIIIZ("group_id");
                                C19939712tE c19939712tE3 = AbstractC19939812tF.LJFF;
                                AbstractC19939812tF abstractC19939812tFLIZJ4 = C19939912tG.LIZJ(strLJIIIZ4);
                                if (abstractC19939812tFLIZJ4 != null) {
                                    abstractC19939812tFLIZJ4.LIZ("click", 1, false);
                                    AbstractC19939812tF.LJIILIIL++;
                                    AbstractC19939812tF.LJIIJJI = strLJIIIZ4;
                                    AbstractC19939812tF.LJIIL = C19949612up.LIZ(strLJIIIZ4);
                                    if (strLJIIIZ4 != null && !Intrinsics.areEqual(strLJIIIZ4, "")) {
                                        ArrayList arrayList = (ArrayList) C19949612up.LIZLLL;
                                        if (!arrayList.contains(strLJIIIZ4)) {
                                            arrayList.add(strLJIIIZ4);
                                        }
                                    }
                                    if (!abstractC19939812tFLIZJ4.LIZLLL) {
                                        int iLIZ = C19949612up.LIZ(strLJIIIZ4);
                                        abstractC19939812tFLIZJ4.LJI("feed_side", Integer.valueOf(iLIZ), false);
                                        if (iLIZ != -1) {
                                            abstractC19939812tFLIZJ4.LIZLLL = true;
                                        }
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("group_id:");
                                    sb4.append(strLJIIIZ4);
                                    sb4.append(" clicked");
                                    StringBuilderCache.release(sb4);
                                }
                                C19949712uq c19949712uq10 = C19949912us.LIZIZ;
                                C19949912us c19949912usLIZ10 = C19949712uq.LIZ();
                                if (c19949912usLIZ10 != null) {
                                    c19949912usLIZ10.LIZ("square_outer_card_click", 1, false);
                                    if (C19949912us.LJFF && C19949912us.LJI != 0) {
                                        C19949912us.LJFF = false;
                                        c19949912usLIZ10.LIZ("square_outer_stay_time", Long.valueOf(System.currentTimeMillis() - C19949912us.LJI), false);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 823063856:
                            if (event.equals("inner_back") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_square")) {
                                LIZJ();
                                break;
                            }
                            break;
                        case 1810894288:
                            if (event.equals("feed_client_show") && Intrinsics.areEqual(params.LJIIIZ("enter_from"), "homepage_square")) {
                                String strLJIIIZ5 = params.LJIIIZ("group_id");
                                C19939712tE c19939712tE4 = AbstractC19939812tF.LJFF;
                                AbstractC19939812tF abstractC19939812tFLIZJ5 = C19939912tG.LIZJ(strLJIIIZ5);
                                if (abstractC19939812tFLIZJ5 != null) {
                                    if (!abstractC19939812tFLIZJ5.LIZLLL) {
                                        int iLIZ2 = C19949612up.LIZ(strLJIIIZ5);
                                        abstractC19939812tFLIZJ5.LJI("feed_side", Integer.valueOf(iLIZ2), false);
                                        MLCommonService.Companion.getClass();
                                        InterfaceC19949812ur c2AwemeAdapter = C03W1.LIZ.getC2AwemeAdapter();
                                        if (c2AwemeAdapter != null) {
                                            numLJ2 = c2AwemeAdapter.LJ(strLJIIIZ5);
                                        } else {
                                            numLJ2 = null;
                                        }
                                        abstractC19939812tFLIZJ5.LJI("video_index", numLJ2, false);
                                        if (iLIZ2 != -1) {
                                            abstractC19939812tFLIZJ5.LIZLLL = true;
                                        }
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("group_id:");
                                        sb5.append(strLJIIIZ5);
                                        sb5.append(", feedSide:");
                                        sb5.append(C19948712ug.LJ(abstractC19939812tFLIZJ5, "feed_side", 0));
                                        sb5.append(" feedIndex:");
                                        sb5.append(C19948712ug.LJ(abstractC19939812tFLIZJ5, "video_index", 0));
                                        StringBuilderCache.release(sb5);
                                    }
                                    abstractC19939812tFLIZJ5.LIZJ = System.currentTimeMillis();
                                    MLCommonService.Companion.getClass();
                                    InterfaceC19949812ur c2AwemeAdapter2 = C03W1.LIZ.getC2AwemeAdapter();
                                    if (c2AwemeAdapter2 != null && (numLJ = c2AwemeAdapter2.LJ(strLJIIIZ5)) != null) {
                                        int iIntValue = numLJ.intValue();
                                        Intrinsics.checkNotNullParameter(c19939712tE4, "<this>");
                                        List<Integer> list = AbstractC19939812tF.LJIILJJIL;
                                        if (!list.contains(Integer.valueOf(iIntValue))) {
                                            list.add(Integer.valueOf(iIntValue));
                                        }
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("group_id:");
                                    sb6.append(strLJIIIZ5);
                                    sb6.append(", lastShowTimeStamp:");
                                    sb6.append(abstractC19939812tFLIZJ5.LIZJ);
                                    sb6.append(", showList:");
                                    sb6.append(AbstractC19939812tF.LJIILJJIL);
                                    StringBuilderCache.release(sb6);
                                }
                                C19949712uq c19949712uq11 = C19949912us.LIZIZ;
                                C19949712uq.LIZIZ();
                                C19949912us c19949912usLIZ11 = C19949712uq.LIZ();
                                if (c19949912usLIZ11 != null) {
                                    c19949912usLIZ11.LIZ("square_outer_card_show", 1, false);
                                    LIZJ();
                                    break;
                                }
                            }
                            break;
                        case 1999794541:
                            if (event.equals("exit_homepage_square")) {
                                C19949712uq c19949712uq12 = C19949912us.LIZIZ;
                                C19949912us.LJ = false;
                                C19949912us c19949912usLIZ12 = C19949712uq.LIZ();
                                if (c19949912usLIZ12 != null) {
                                    c19949912usLIZ12.LJI("square_exit_time", Long.valueOf(System.currentTimeMillis()), false);
                                    c19949912usLIZ12.LJFF(params.LJIIIZ("exit_method"), "square_exit_method");
                                    c19949912usLIZ12.LJI("square_stay_time", Long.valueOf(System.currentTimeMillis() - C19949912us.LIZLLL), false);
                                    if (C19949912us.LJFF && C19949912us.LJI != 0) {
                                        C19949912us.LJFF = false;
                                        c19949912usLIZ12.LIZ("square_outer_stay_time", Long.valueOf(System.currentTimeMillis() - C19949912us.LJI), false);
                                        break;
                                    }
                                }
                            }
                            break;
                    }
                }
            });
            MLCommonService.Companion.getClass();
            IMLCommonService iMLCommonService = C03W1.LIZ;
            C19949412un c19949412un = b;
            iMLCommonService.addCommonEventListener("c2_feed_scroll_idel", c19949412un);
            iMLCommonService.addCommonEventListener("c2_feed_scroll_dragging", c19949412un);
            iMLCommonService.addCommonEventListener("app_enter_background", c19949412un);
            if (fTypeC2Feed.containSubType("c2_square")) {
                C19950112uu.LIZJ = true;
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) throws JSONException {
        int iLIZ;
        Aweme awemeByIndex;
        String aid;
        long jCurrentTimeMillis;
        C0ISC c0isc;
        Intrinsics.checkNotNullParameter(event, "event");
        int iHashCode = event.hashCode();
        int i = 0;
        if (iHashCode != -851603472) {
            if (iHashCode != -842175965) {
                if (iHashCode == 424721235 && event.equals("app_enter_background") && C19950112uu.LIZIZ && C19950112uu.LIZJ) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    long j = C19950112uu.LIZ;
                    if (j > 0 && jCurrentTimeMillis2 - j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        return;
                    }
                    C19950112uu.LIZ = jCurrentTimeMillis2;
                    Intrinsics.checkNotNullParameter(C19949912us.LIZIZ, "<this>");
                    JSONArray jSONArray = new JSONArray();
                    int size = C19949912us.LIZJ.size();
                    do {
                        if (i < size && i >= 0) {
                            ConcurrentLinkedDeque<C19949912us> concurrentLinkedDeque = C19949912us.LIZJ;
                            if (i < concurrentLinkedDeque.size() && (c0isc = (C0ISC) CollectionsKt___CollectionsKt.elementAtOrNull(concurrentLinkedDeque, i)) != null) {
                                JSONObject jSONObjectLJIIIIZZ = c0isc.LJIIIIZZ();
                                if (jSONObjectLJIIIIZZ.length() > 0) {
                                    jSONArray.put(jSONObjectLJIIIIZZ);
                                }
                            }
                        }
                        i++;
                    } while (i < 10);
                    if (jSONArray.length() <= 0) {
                        return;
                    }
                    String string = jSONArray.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C199926134f.LJIILIIL("square_history_info", string);
                    return;
                }
                return;
            }
            if (!event.equals("c2_feed_scroll_idel")) {
                return;
            }
            int iLIZJ = C19949612up.LIZJ();
            MLCommonService.Companion.getClass();
            InterfaceC19949812ur c2AwemeAdapter = C03W1.LIZ.getC2AwemeAdapter();
            if (c2AwemeAdapter != null) {
                iLIZ = c2AwemeAdapter.LIZ();
            } else {
                iLIZ = -1;
            }
            List<Integer> list = AbstractC19939812tF.LJIILJJIL;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue < iLIZJ || iIntValue > iLIZ) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                MLCommonService.Companion.getClass();
                InterfaceC19949812ur c2AwemeAdapter2 = C03W1.LIZ.getC2AwemeAdapter();
                if (c2AwemeAdapter2 != null && (awemeByIndex = c2AwemeAdapter2.getAwemeByIndex(iIntValue2)) != null && (aid = awemeByIndex.getAid()) != null) {
                    C19939712tE c19939712tE = AbstractC19939812tF.LJFF;
                    AbstractC19939812tF abstractC19939812tFLIZJ = C19939912tG.LIZJ(aid);
                    if (abstractC19939812tFLIZJ != null) {
                        long j2 = abstractC19939812tFLIZJ.LIZJ;
                        if (j2 > -1) {
                            jCurrentTimeMillis = System.currentTimeMillis() - j2;
                        } else {
                            jCurrentTimeMillis = 0;
                        }
                        abstractC19939812tFLIZJ.LIZ("show_time", Long.valueOf(jCurrentTimeMillis), false);
                        AbstractC19939812tF.LJIILJJIL.remove(Integer.valueOf(iIntValue2));
                    }
                }
            }
            long j3 = C19949612up.LJ;
            int i2 = C19949612up.LJFF;
            if (d || j3 <= -1 || i2 == -1) {
                return;
            }
            d = true;
            long jCurrentTimeMillis3 = System.currentTimeMillis() - j3;
            if (jCurrentTimeMillis3 <= 0) {
                return;
            }
            int iLIZJ2 = C19949612up.LIZJ() - i2;
            ((ArrayList) C19949612up.LIZ).add(Float.valueOf((iLIZJ2 * 1000.0f) / jCurrentTimeMillis3));
            ((ArrayList) C19949612up.LIZIZ).add(Long.valueOf(jCurrentTimeMillis3));
            ((ArrayList) C19949612up.LIZJ).add(Integer.valueOf(iLIZJ2));
            return;
        }
        if (!event.equals("c2_feed_scroll_dragging") || !d) {
            return;
        }
        C19949612up.LJ = System.currentTimeMillis();
        C19949612up.LJFF = C19949612up.LIZJ();
        d = false;
    }
}
