package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.MusicAnchorType;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionSettingStruct;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionSettings;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.RelatedMusicAnchorStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0kqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339310kqc {
    public static boolean LIZIZ(String str) {
        boolean z;
        if (Intrinsics.areEqual(str, "high_follow") && MusicPromotionRepo.LIZ().LIZJ() < ((MusicPromotionSettingStruct) MusicPromotionSettings.LIZIZ.getValue()).getMaxShowCountPerDay()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !Intrinsics.areEqual(str, "high_follow");
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public static MusicAnchorType LIZJ(Aweme aweme) {
        RelatedMusicAnchorStruct relatedMusicAnchorStruct;
        String str;
        if (aweme == null || (relatedMusicAnchorStruct = aweme.relatedMusicAnchor) == null || (str = relatedMusicAnchorStruct.type) == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1456307005) {
            if (iHashCode != 1776408017 || !str.equals("promotion_anchor")) {
                return null;
            }
            return MusicAnchorType.MUSIC_PROMOTION;
        }
        if (!str.equals("luna_anchor_v2")) {
            return null;
        }
        return MusicAnchorType.QISHUI_MUSIC_V2;
    }

    public static Integer LJ(Aweme aweme) {
        RelatedMusicAnchorStruct relatedMusicAnchorStruct;
        String str;
        boolean z;
        String str2 = null;
        if (aweme == null || (relatedMusicAnchorStruct = aweme.relatedMusicAnchor) == null || (str = relatedMusicAnchorStruct.extra) == null) {
            return null;
        }
        int iOptInt = 0;
        try {
            if (StringsKt__StringsKt.trim((CharSequence) str).toString().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str2 = str;
            }
            if (str2 != null) {
                iOptInt = new JSONObject(str).optInt("hit_strategy");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.fee6.con2.dyn5", "gexhitstr3", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Integer.valueOf(iOptInt);
    }

    public static Long LJFF(Aweme aweme) {
        RelatedMusicAnchorStruct relatedMusicAnchorStruct;
        String str;
        long jOptLong;
        boolean z;
        String str2 = null;
        if (aweme == null || (relatedMusicAnchorStruct = aweme.relatedMusicAnchor) == null || (str = relatedMusicAnchorStruct.extra) == null) {
            return null;
        }
        try {
            if (StringsKt__StringsKt.trim((CharSequence) str).toString().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                str2 = str;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.fee6.con2.dyn5", "gexhitstr3v2", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (str2 != null) {
            jOptLong = new JSONObject(str).optLong("hit_strategy_v2");
        } else {
            jOptLong = 0;
        }
        return Long.valueOf(jOptLong);
    }

    public static HashMap LJI(Uri uri) {
        boolean z;
        try {
            String queryParameter = uri.getQueryParameter("ticker_track_params");
            if (queryParameter != null && queryParameter.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return null;
            }
            return (HashMap) GsonUtil.getGson().fromJson(queryParameter, new TypeToken<HashMap<String, String>>() { // from class: X.08AG
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.fee6.con2.dyn5", "gtrap", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PromotionAnchorController", "getTrackParams() failed");
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = 0
            if (r7 == 0) goto Lc
            com.ss.ugc.aweme.RelatedMusicAnchorStruct r0 = r7.relatedMusicAnchor
            if (r0 == 0) goto Lc
            java.lang.String r5 = r0.type
        L9:
            if (r7 == 0) goto Le
            goto L10
        Lc:
            r5 = r6
            goto L9
        Le:
            r1 = r6
            goto L1d
        L10:
            com.ss.ugc.aweme.RelatedMusicAnchorStruct r0 = r7.relatedMusicAnchor     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto Le
            java.lang.String r0 = r0.extra     // Catch: java.lang.Throwable -> L21
            if (r0 == 0) goto Le
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L21
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L21
        L1d:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L21
            goto L34
        L21:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.w.fee6.con2.dyn5"
            java.lang.String r2 = "genty"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L34:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L3b
            r1 = r6
        L3b:
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            if (r1 == 0) goto L86
            java.lang.String r0 = "promotion_anchor_type"
            java.lang.String r4 = r1.optString(r0)
            java.lang.String r0 = "promotion_anchor_landing_page_url"
            java.lang.String r3 = r1.optString(r0)
            java.lang.String r0 = "luna_sid"
            java.lang.String r6 = r1.optString(r0)
        L51:
            java.lang.String r0 = "luna_anchor_v2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            r2 = 1
            java.lang.String r1 = "promotion_anchor"
            if (r0 != 0) goto L6a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 == 0) goto L72
            if (r4 == 0) goto L6a
            int r0 = r4.length()
            if (r0 != 0) goto L72
        L6a:
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r6)
            if (r0 == 0) goto L72
            r2 = 0
        L71:
            return r2
        L72:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 == 0) goto L71
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r4)
            if (r0 == 0) goto L71
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto L71
            r2 = 2
            return r2
        L86:
            r4 = r6
            r3 = r6
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1339310kqc.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme):int");
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, HashMap map) {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str != null) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    eventMapBuilder.appendParam(str, str2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022a A[Catch: Exception -> 0x0249, TryCatch #0 {Exception -> 0x0249, blocks: (B:66:0x0134, B:68:0x0142, B:69:0x014a, B:77:0x0172, B:81:0x0184, B:84:0x018a, B:86:0x019f, B:88:0x01a5, B:89:0x01ad, B:91:0x01b6, B:92:0x01ba, B:94:0x01c3, B:100:0x01cf, B:105:0x01fb, B:108:0x020b, B:110:0x022a, B:111:0x0233), top: B:118:0x0134 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b6 A[Catch: Exception -> 0x0249, TryCatch #0 {Exception -> 0x0249, blocks: (B:66:0x0134, B:68:0x0142, B:69:0x014a, B:77:0x0172, B:81:0x0184, B:84:0x018a, B:86:0x019f, B:88:0x01a5, B:89:0x01ad, B:91:0x01b6, B:92:0x01ba, B:94:0x01c3, B:100:0x01cf, B:105:0x01fb, B:108:0x020b, B:110:0x022a, B:111:0x0233), top: B:118:0x0134 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(X.C780180UcH r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1339310kqc.LJII(X.0UcH, java.lang.String):void");
    }
}
