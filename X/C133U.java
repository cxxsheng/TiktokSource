package X;

import android.text.TextUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureFollowTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.133U, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C133U extends C19948612uf implements InterfaceC19936012sd {
    public static final C133U b = new C133U();
    public static boolean c = true;

    /* JADX WARN: Removed duplicated region for block: B:77:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0a47  */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    @Override // X.C19948612uf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig r46, com.ss.ugc.clientai.core.api.SmartInputData r47) {
        /*
            Method dump skipped, instructions count: 2636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C133U.LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig, com.ss.ugc.clientai.core.api.SmartInputData):void");
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureFollowTypeConfig fTypeFollow;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeFollow = features.getFTypeFollow()) != null && fTypeFollow.getEnable() && c) {
            c = false;
            C133X c133x = C133W.LIZIZ;
            C133W c133w = new C133W();
            c133w.LJI("create_time_ms", Long.valueOf(System.currentTimeMillis()), false);
            C133W.LIZJ.addFirst(c133w);
            C131N c131n = new C131N();
            c131n.LJI("create_time_ms", Long.valueOf(System.currentTimeMillis()), false);
            C131N.LIZJ.addFirst(c131n);
            C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.133V
                public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"enter_homepage_follow", "skylight_open", "skylight_close", "slide_skylight", "skylight_cell_click", "stay_time", "play_time", "video_play", "video_play_finish", "video_play_end", "click_comment_button", "like", "enter_personal_detail", "favourite_video", "click_more_button", "enter_music_detail", "enter_search", "refresh_homepage_follow", "livesdk_live_window_show", "livesdk_live_window_duration", "livesdk_live_window_cover_click", "livesdk_live_play", "livesdk_live_duration"});

                @Override // X.InterfaceC594602Dl
                public final Set<String> LIZ() {
                    return b;
                }

                public static boolean LIZJ(C19948512ue c19948512ue) {
                    if (TextUtils.equals("homepage_follow", c19948512ue.LJIIIZ("enter_from")) || TextUtils.equals("homepage_follow", c19948512ue.LJIIIZ("previous_page")) || TextUtils.equals("homepage_follow", c19948512ue.LJIIIZ("enter_from_merge")) || TextUtils.equals("follow", c19948512ue.LJIIIZ("enter_from"))) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Removed duplicated region for block: B:118:0x02ac  */
                /* JADX WARN: Removed duplicated region for block: B:153:0x0358  */
                @Override // X.InterfaceC594602Dl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(java.lang.String r13, X.C19948512ue r14) {
                    /*
                        Method dump skipped, instructions count: 990
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C133V.LIZIZ(java.lang.String, X.12ue):void");
                }
            });
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("app_enter_background", b);
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) throws JSONException {
        C0ISC c0isc;
        C0ISC c0isc2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_enter_background") && C133Y.LIZIZ) {
            C133X c133x = C133W.LIZIZ;
            if (C133W.LIZLLL) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = C133Y.LIZ;
                if (j > 0 && jCurrentTimeMillis - j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    return;
                }
                C133Y.LIZ = jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(c133x, "<this>");
                JSONArray jSONArray = new JSONArray();
                int size = C133W.LIZJ.size();
                for (int i = 0; i < 10; i++) {
                    if (i < size && i >= 0) {
                        ConcurrentLinkedDeque<C133W> concurrentLinkedDeque = C133W.LIZJ;
                        if (i < concurrentLinkedDeque.size() && (c0isc2 = (C0ISC) CollectionsKt___CollectionsKt.elementAtOrNull(concurrentLinkedDeque, i)) != null) {
                            JSONObject jSONObjectLJIIIIZZ = c0isc2.LJIIIIZZ();
                            if (jSONObjectLJIIIIZZ.length() > 0) {
                                jSONArray.put(jSONObjectLJIIIIZZ);
                            }
                        }
                    }
                }
                if (jSONArray.length() > 0) {
                    String string = jSONArray.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C199926134f.LJIILIIL("follow_tab_history_info", string);
                }
                Intrinsics.checkNotNullParameter(C131N.LIZIZ, "<this>");
                JSONArray jSONArray2 = new JSONArray();
                int size2 = C131N.LIZJ.size();
                int i2 = 0;
                do {
                    if (i2 < size2 && i2 >= 0) {
                        ConcurrentLinkedDeque<C131N> concurrentLinkedDeque2 = C131N.LIZJ;
                        if (i2 < concurrentLinkedDeque2.size() && (c0isc = (C0ISC) CollectionsKt___CollectionsKt.elementAtOrNull(concurrentLinkedDeque2, i2)) != null) {
                            JSONObject jSONObjectLJIIIIZZ2 = c0isc.LJIIIIZZ();
                            if (jSONObjectLJIIIIZZ2.length() > 0) {
                                jSONArray2.put(jSONObjectLJIIIIZZ2);
                            }
                        }
                    }
                    i2++;
                } while (i2 < 10);
                if (jSONArray2.length() > 0) {
                    String string2 = jSONArray2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    C199926134f.LJIILIIL("follow_app_tab_history_info", string2);
                }
                C133W.LIZLLL = false;
            }
        }
    }
}
