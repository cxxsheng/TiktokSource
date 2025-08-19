package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureUserPageTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12wP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19959412wP extends C19948612uf implements InterfaceC19936012sd {
    public static final C19959412wP b = new C19959412wP();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0952  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0958  */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    @Override // X.C19948612uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig r23, com.ss.ugc.clientai.core.api.SmartInputData r24) {
        /*
            Method dump skipped, instructions count: 2497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19959412wP.LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig, com.ss.ugc.clientai.core.api.SmartInputData):void");
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureUserPageTypeConfig fTypeUserPage;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeUserPage = features.getFTypeUserPage()) != null && fTypeUserPage.getEnable()) {
            if (c) {
                c = false;
                C19960012wV.LJI = true;
                C595102Dq.LIZ().LJIIJ(C19959612wR.a);
                MLCommonService.Companion.getClass();
                IMLCommonService iMLCommonService = C03W1.LIZ;
                C19959412wP c19959412wP = b;
                iMLCommonService.addCommonEventListener("app_enter_background", c19959412wP);
                iMLCommonService.addCommonEventListener("enter_personal_detail", c19959412wP);
                iMLCommonService.addCommonEventListener("user_detail_slide", c19959412wP);
                iMLCommonService.addCommonEventListener("exit_user_detail", c19959412wP);
                iMLCommonService.addCommonEventListener("user_detail_info", c19959412wP);
                iMLCommonService.addCommonEventListener("user_detail_load_more", c19959412wP);
            }
            if (fTypeUserPage.containSubType("track")) {
                C19960012wV.LJII = true;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) throws JSONException {
        User user;
        C19960012wV c19960012wV;
        String strLJIIIZ;
        String strLJIIIZ2;
        Object objLJFF;
        Object objLJFF2;
        Object objLJFF3;
        Object objLJFF4;
        Object objLJFF5;
        Object objLJFF6;
        boolean zBooleanValue;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (c19948512ue == null) {
        }
        float f = 0.0f;
        String str = "";
        switch (type.hashCode()) {
            case -1941128796:
                if (type.equals("exit_user_detail")) {
                    int iLJFF = c19948512ue.LJFF("total_count");
                    int iLJFF2 = c19948512ue.LJFF("max_aweme_index");
                    int iLJFF3 = c19948512ue.LJFF("first_visible_pos");
                    int iLJFF4 = c19948512ue.LJFF("last_visible_pos");
                    String strLJIIIZ3 = c19948512ue.LJIIIZ("author_id");
                    if (strLJIIIZ3 != null) {
                        str = strLJIIIZ3;
                    }
                    C19959812wT c19959812wT = C19960012wV.LIZLLL;
                    C19960012wV c19960012wVLIZIZ = C19959812wT.LIZIZ(str);
                    if (c19960012wVLIZIZ != null) {
                        c19960012wVLIZIZ.LJI("load_total_cnt", Integer.valueOf(iLJFF), false);
                        c19960012wVLIZIZ.LJI("max_see_index", Integer.valueOf(iLJFF2), false);
                        c19960012wVLIZIZ.LJI("first_vis_pos", Integer.valueOf(iLJFF3), false);
                        c19960012wVLIZIZ.LJI("last_vis_pos", Integer.valueOf(iLJFF4), false);
                        if (C19960012wV.LJII) {
                            JSONObject jSONObjectLJII = C19948712ug.LJII(c19960012wVLIZIZ);
                            if (jSONObjectLJII == null) {
                                jSONObjectLJII = new JSONObject();
                            }
                            JSONArray jSONArrayOptJSONArray = jSONObjectLJII.optJSONArray("exit");
                            if (jSONArrayOptJSONArray == null) {
                                jSONArrayOptJSONArray = new JSONArray();
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("total_count", Integer.valueOf(iLJFF));
                            jSONObject.putOpt("max_aweme_index", Integer.valueOf(iLJFF2));
                            jSONObject.putOpt("first_visible_pos", Integer.valueOf(iLJFF3));
                            jSONObject.putOpt("last_visible_pos", Integer.valueOf(iLJFF4));
                            jSONArrayOptJSONArray.put(jSONObject);
                            jSONObjectLJII.putOpt("exit", jSONArrayOptJSONArray);
                            c19960012wVLIZIZ.LJFF(jSONObjectLJII, "real_track");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onEvent ");
                            sb.append(type);
                            sb.append(" userId:");
                            sb.append(str);
                            sb.append(" RealTrack:");
                            sb.append(C19948712ug.LJII(c19960012wVLIZIZ));
                            StringBuilderCache.release(sb);
                        }
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    C19960112wW.LIZLLL = z2;
                    C19960012wV.LJFF = z2;
                    break;
                }
                break;
            case -1494346092:
                if (type.equals("user_detail_load_more")) {
                    long jLJII = c19948512ue.LJII("duration");
                    int iLJFF5 = c19948512ue.LJFF("req_count");
                    int iLJFF6 = c19948512ue.LJFF("res_count");
                    Boolean boolLIZLLL = c19948512ue.LIZLLL("is_preload_data");
                    if (boolLIZLLL != null) {
                        zBooleanValue = boolLIZLLL.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    String strLJIIIZ4 = c19948512ue.LJIIIZ("author_id");
                    if (strLJIIIZ4 != null) {
                        str = strLJIIIZ4;
                    }
                    C19959812wT c19959812wT2 = C19960012wV.LIZLLL;
                    C19960012wV c19960012wVLIZIZ2 = C19959812wT.LIZIZ(str);
                    if (c19960012wVLIZIZ2 != null) {
                        if (zBooleanValue) {
                            z = false;
                            c19960012wVLIZIZ2.LIZ("preload_cnt", Float.valueOf(1.0f), false);
                        } else {
                            z = false;
                        }
                        c19960012wVLIZIZ2.LIZ("load_cnt", Float.valueOf(1.0f), z);
                        c19960012wVLIZIZ2.LIZ("load_time", Long.valueOf(jLJII), z);
                        c19960012wVLIZIZ2.LJI("last_load_time", Long.valueOf(jLJII), z);
                        c19960012wVLIZIZ2.LIZ("load_req_cnt", Integer.valueOf(iLJFF5), z);
                        c19960012wVLIZIZ2.LIZ("load_res_cnt", Integer.valueOf(iLJFF6), z);
                        if (C19960012wV.LJII) {
                            JSONObject jSONObjectLJII2 = C19948712ug.LJII(c19960012wVLIZIZ2);
                            if (jSONObjectLJII2 == null) {
                                jSONObjectLJII2 = new JSONObject();
                            }
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectLJII2.optJSONArray(TrackLoadSettingsAtom.TYPE);
                            if (jSONArrayOptJSONArray2 == null) {
                                jSONArrayOptJSONArray2 = new JSONArray();
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.putOpt("duration", Long.valueOf(jLJII));
                            jSONObject2.putOpt("req_count", Integer.valueOf(iLJFF5));
                            jSONObject2.putOpt("res_count", Integer.valueOf(iLJFF6));
                            jSONObject2.putOpt("is_preload_data", Boolean.valueOf(zBooleanValue));
                            jSONObject2.putOpt("reqCount", Integer.valueOf(iLJFF5));
                            jSONArrayOptJSONArray2.put(jSONObject2);
                            jSONObjectLJII2.putOpt(TrackLoadSettingsAtom.TYPE, jSONArrayOptJSONArray2);
                            c19960012wVLIZIZ2.LJFF(jSONObjectLJII2, "real_track");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onEvent ");
                            sb2.append(type);
                            sb2.append(" userId:");
                            sb2.append(str);
                            sb2.append(" RealTrack:");
                            sb2.append(C19948712ug.LJII(c19960012wVLIZIZ2));
                            StringBuilderCache.release(sb2);
                            break;
                        }
                    }
                }
                break;
            case -795864119:
                if (type.equals("enter_personal_detail") && (strLJIIIZ = c19948512ue.LJIIIZ("toUserId")) != null && (strLJIIIZ2 = c19948512ue.LJIIIZ("awemeId")) != null) {
                    String strLJIIIZ5 = c19948512ue.LJIIIZ("enterType");
                    C19959812wT c19959812wT3 = C19960012wV.LIZLLL;
                    C19960012wV c19960012wVLIZ = C19959812wT.LIZ(strLJIIIZ);
                    c19960012wVLIZ.LJI("update_time_ms", Long.valueOf(System.currentTimeMillis()), false);
                    c19960012wVLIZ.LIZ("open_cnt", Float.valueOf(1.0f), false);
                    c19960012wVLIZ.LJFF(strLJIIIZ2, "aweme_id");
                    if (strLJIIIZ5 != null) {
                        switch (strLJIIIZ5.hashCode()) {
                            case -1289597002:
                                if (strLJIIIZ5.equals("homepage_familiar")) {
                                    c19960012wVLIZ.LIZ("from_familiar", Float.valueOf(1.0f), false);
                                    break;
                                }
                                break;
                            case 954925063:
                                if (strLJIIIZ5.equals("message")) {
                                    c19960012wVLIZ.LIZ("from_msg", Float.valueOf(1.0f), false);
                                    break;
                                }
                                break;
                            case 998835423:
                                if (strLJIIIZ5.equals("general_search")) {
                                    c19960012wVLIZ.LIZ("from_search", Float.valueOf(1.0f), false);
                                    break;
                                }
                                break;
                            case 1691937916:
                                if (strLJIIIZ5.equals("homepage_hot")) {
                                    c19960012wVLIZ.LIZ("from_hot", Float.valueOf(1.0f), false);
                                    break;
                                }
                                break;
                        }
                    }
                    AbstractC19939512tC abstractC19939512tC = AbstractC19939512tC.LJIILJJIL;
                    if (abstractC19939512tC != null) {
                        c19960012wVLIZ.LJI("is_custom_verify", Float.valueOf(C19948712ug.LIZJ(abstractC19939512tC, "is_custom_verify", 0.0f)), false);
                        c19960012wVLIZ.LJI("is_star_account", Float.valueOf(C19948712ug.LIZJ(abstractC19939512tC, "is_star_account", 0.0f)), false);
                        c19960012wVLIZ.LJI("is_enterprise_verify", Float.valueOf(C19948712ug.LIZJ(abstractC19939512tC, "is_enterprise_verify", 0.0f)), false);
                        c19960012wVLIZ.LJI("follow_status", Float.valueOf(C19948712ug.LIZJ(abstractC19939512tC, "follow_status", 0.0f)), false);
                        c19960012wVLIZ.LJI("follow_status2", Float.valueOf(C19948712ug.LIZJ(abstractC19939512tC, "follow_status2", 0.0f)), false);
                    }
                    C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("feed_aweme");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.putOpt("awemeId", strLJIIIZ2);
                    jSONObject3.putOpt("type", "cloud");
                    if (c19948612ufLJIIL == null || (objLJFF = c19948612ufLJIIL.LJFF("tagv2_level1", jSONObject3)) == null) {
                        objLJFF = -1;
                    }
                    c19960012wVLIZ.LJFF(objLJFF, "tagv2_level1");
                    if (c19948612ufLJIIL == null || (objLJFF2 = c19948612ufLJIIL.LJFF("tagv2_level2", jSONObject3)) == null) {
                        objLJFF2 = -1;
                    }
                    c19960012wVLIZ.LJFF(objLJFF2, "tagv2_level2");
                    if (c19948612ufLJIIL == null || (objLJFF3 = c19948612ufLJIIL.LJFF("tagv2_level3", jSONObject3)) == null) {
                        objLJFF3 = -1;
                    }
                    c19960012wVLIZ.LJFF(objLJFF3, "tagv2_level3");
                    if (c19948612ufLJIIL == null || (objLJFF4 = c19948612ufLJIIL.LJFF("tag_lv1", jSONObject3)) == null) {
                        objLJFF4 = -1;
                    }
                    c19960012wVLIZ.LJFF(objLJFF4, "tag_lv1");
                    if (c19948612ufLJIIL == null || (objLJFF5 = c19948612ufLJIIL.LJFF("tag_lv2", jSONObject3)) == null) {
                        objLJFF5 = -1;
                    }
                    c19960012wVLIZ.LJFF(objLJFF5, "tag_lv2");
                    if (c19948612ufLJIIL == null || (objLJFF6 = c19948612ufLJIIL.LJFF("tag_lv3", jSONObject3)) == null) {
                        objLJFF6 = -1;
                    }
                    c19960012wVLIZ.LJFF(objLJFF6, "tag_lv3");
                    C19960012wV.LJFF = true;
                    break;
                }
                break;
            case -250496969:
                if (type.equals("user_detail_slide")) {
                    long jLJII2 = c19948512ue.LJII("distance");
                    long jLJII3 = c19948512ue.LJII("duration");
                    if (jLJII3 > 1) {
                        f = jLJII2 / jLJII3;
                    }
                    c19948512ue.LJIIIZ("enter_aweme_id");
                    String strLJIIIZ6 = c19948512ue.LJIIIZ("author_id");
                    if (strLJIIIZ6 != null) {
                        str = strLJIIIZ6;
                    }
                    C19959812wT c19959812wT4 = C19960012wV.LIZLLL;
                    C19960012wV c19960012wVLIZIZ3 = C19959812wT.LIZIZ(str);
                    if (c19960012wVLIZIZ3 != null) {
                        c19960012wVLIZIZ3.LIZ("slide_cnt", Float.valueOf(1.0f), false);
                        JSONArray jSONArrayLJI = C19948712ug.LJI(c19960012wVLIZIZ3, "slide_time");
                        if (jSONArrayLJI == null) {
                            jSONArrayLJI = new JSONArray();
                        }
                        jSONArrayLJI.put(jLJII3);
                        c19960012wVLIZIZ3.LJFF(jSONArrayLJI, "slide_time");
                        JSONArray jSONArrayLJI2 = C19948712ug.LJI(c19960012wVLIZIZ3, "slide_speed");
                        if (jSONArrayLJI2 == null) {
                            jSONArrayLJI2 = new JSONArray();
                        }
                        jSONArrayLJI2.put(Float.valueOf(f));
                        c19960012wVLIZIZ3.LJFF(jSONArrayLJI2, "slide_speed");
                        if (C19960012wV.LJII) {
                            JSONObject jSONObjectLJII3 = C19948712ug.LJII(c19960012wVLIZIZ3);
                            if (jSONObjectLJII3 == null) {
                                jSONObjectLJII3 = new JSONObject();
                            }
                            JSONArray jSONArrayOptJSONArray3 = jSONObjectLJII3.optJSONArray("slide");
                            if (jSONArrayOptJSONArray3 == null) {
                                jSONArrayOptJSONArray3 = new JSONArray();
                            }
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.putOpt("distance", Long.valueOf(jLJII2));
                            jSONObject4.putOpt("duration", Long.valueOf(jLJII3));
                            jSONArrayOptJSONArray3.put(jSONObject4);
                            jSONObjectLJII3.putOpt("slide", jSONArrayOptJSONArray3);
                            c19960012wVLIZIZ3.LJFF(jSONObjectLJII3, "real_track");
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onEvent ");
                            sb3.append(type);
                            sb3.append(" userId:");
                            sb3.append(str);
                            sb3.append(" RealTrack:");
                            sb3.append(C19948712ug.LJII(c19960012wVLIZIZ3));
                            StringBuilderCache.release(sb3);
                            break;
                        }
                    }
                }
                break;
            case 424721235:
                if (type.equals("app_enter_background") && C19960312wY.LIZIZ) {
                    C19959812wT c19959812wT5 = C19960012wV.LIZLLL;
                    if (C19960012wV.LJFF) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j = C19960312wY.LIZ;
                        if (j <= 0 || jCurrentTimeMillis - j >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                            Intrinsics.checkNotNullParameter(c19959812wT5, "<this>");
                            JSONArray jSONArray = new JSONArray();
                            int size = C19960012wV.LJ.size();
                            int i = 0;
                            do {
                                if (i < size && i >= 0) {
                                    ConcurrentLinkedDeque<C19960012wV> concurrentLinkedDeque = C19960012wV.LJ;
                                    if (i < concurrentLinkedDeque.size() && (c19960012wV = (C19960012wV) CollectionsKt___CollectionsKt.elementAtOrNull(concurrentLinkedDeque, i)) != null) {
                                        JSONObject jSONObjectLJIIIIZZ = c19960012wV.LJIIIIZZ();
                                        if (jSONObjectLJIIIIZZ.length() > 0) {
                                            jSONObjectLJIIIIZZ.putOpt("userId", c19960012wV.LIZIZ);
                                            jSONArray.put(jSONObjectLJIIIIZZ);
                                        }
                                    }
                                }
                                i++;
                            } while (i < 10);
                            if (jSONArray.length() > 0) {
                                String string = jSONArray.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                C199926134f.LJIILIIL("user_profile_history_info", string);
                            }
                            C19960012wV.LJFF = false;
                            C19960312wY.LIZ = jCurrentTimeMillis;
                            break;
                        }
                    }
                }
                break;
            case 684360040:
                if (type.equals("user_detail_info")) {
                    Object objLIZIZ = c19948512ue.LIZIZ("user");
                    if ((objLIZIZ instanceof User) && (user = (User) objLIZIZ) != null) {
                        C19959812wT c19959812wT6 = C19960012wV.LIZLLL;
                        C19960012wV c19960012wVLIZIZ4 = C19959812wT.LIZIZ(user.getUid());
                        if (c19960012wVLIZIZ4 != null) {
                            C19959712wS.LIZ(c19960012wVLIZIZ4, user, true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
