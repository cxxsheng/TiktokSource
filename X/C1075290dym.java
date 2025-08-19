package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.AdFeedAnchorUtil;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0dym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075290dym {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJIIIIZZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if ((aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getStock_type() == 1) || CommonAdDataBaseUtils.LJJJJ(aweme)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZJ(org.json.JSONObject r7) {
        /*
            java.lang.String r1 = "suffix_info"
            r6 = 0
            if (r7 == 0) goto Le
            org.json.JSONObject r5 = r7.optJSONObject(r1)
            if (r5 != 0) goto L46
        Lb:
            if (r7 == 0) goto L10
            goto L12
        Le:
            r5 = r6
            goto Lb
        L10:
            r1 = r6
            goto L1e
        L12:
            java.lang.String r0 = "extra"
            org.json.JSONObject r0 = r7.optJSONObject(r0)     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L10
            java.lang.String r1 = r0.optString(r1)     // Catch: java.lang.Throwable -> L30
        L1e:
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJIIZILJ(r1)     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L2a
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L30
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L30
            r5 = r0
        L2a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L30
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L30
            goto L43
        L30:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.anc2.f.ba.adf"
            java.lang.String r2 = "pasufi"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L43:
            if (r5 != 0) goto L46
            return r6
        L46:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r0 = "text"
            java.lang.String r1 = r5.optString(r0)
            java.lang.String r0 = "type"
            java.lang.String r0 = r5.optString(r0)
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1075290dym.LIZJ(org.json.JSONObject):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045 A[PHI: r7
      0x0045: PHI (r7v1 org.json.JSONArray) = (r7v4 org.json.JSONArray), (r7v7 org.json.JSONArray) binds: [B:19:0x0043, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ(org.json.JSONObject r8) {
        /*
            java.lang.String r1 = "sub_desc_info"
            r5 = 0
            if (r8 == 0) goto Le
            org.json.JSONArray r7 = r8.optJSONArray(r1)
            if (r7 != 0) goto L45
        Lb:
            if (r8 == 0) goto L10
            goto L12
        Le:
            r7 = r5
            goto Lb
        L10:
            r1 = r5
            goto L1e
        L12:
            java.lang.String r0 = "extra"
            org.json.JSONObject r0 = r8.optJSONObject(r0)     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L10
            java.lang.String r1 = r0.optString(r1)     // Catch: java.lang.Throwable -> L30
        L1e:
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJIIZILJ(r1)     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L2a
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L30
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L30
            r7 = r0
        L2a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L30
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L30
            goto L43
        L30:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.anc2.f.ba.adf"
            java.lang.String r2 = "pasubdes1i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L43:
            if (r7 == 0) goto L94
        L45:
            int r0 = r7.length()
            r6 = 0
            if (r0 <= 0) goto L94
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            int r3 = r7.length()
            r2 = 0
        L5b:
            if (r6 >= r3) goto L86
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r7, r6)
            java.lang.String r0 = "this.getJSONObject(i)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            if (r2 == 0) goto L70
            java.lang.String r0 = ","
            r5.append(r0)
            r4.append(r0)
        L70:
            java.lang.String r0 = "text"
            java.lang.String r0 = r1.optString(r0)
            r5.append(r0)
            java.lang.String r0 = "type"
            java.lang.String r0 = r1.optString(r0)
            r4.append(r0)
            int r6 = r6 + 1
            r2 = 1
            goto L5b
        L86:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r1 = r5.toString()
            java.lang.String r0 = r4.toString()
            r2.<init>(r1, r0)
            return r2
        L94:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1075290dym.LIZIZ(org.json.JSONObject):kotlin.Pair");
    }

    public static void LJFF(int i, long j, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        HashMap map = new HashMap();
        map.put("anchor_break_time", String.valueOf(System.currentTimeMillis() - j));
        LJ(i, "anchor_break", videoItemParams, anchorInfo, "anchor", "feed_anchor_ad", map);
        LJII("anchor_break", videoItemParams, anchorInfo, map);
    }

    public static void LJI(int i, long j, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo) {
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        HashMap map = new HashMap();
        map.put("double_line_time", String.valueOf(j));
        try {
            String str = anchorInfo.extra;
            if (str == null) {
                str = "[]";
            }
            JSONObject jSONObjectOptJSONObject = new JSONArray(str).optJSONObject(0);
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("tags")) != null) {
                strOptString = jSONArrayOptJSONArray.optString(0);
            } else {
                strOptString = null;
            }
            if (strOptString == null) {
                strOptString = "";
            }
            map.put("anchor_second_text", strOptString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.anc2.f.ba.adf", "sendAnchorSecondLineShow", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (LJIIIIZZ(videoItemParams.getAweme()) || i == AnchorBusinessType.SHOP.getTYPE()) {
            LJ(i, "othershow", videoItemParams, anchorInfo, "anchor", "second_text", map);
        }
        LJII("anchor_second_line_show", videoItemParams, anchorInfo, map);
    }

    public static void LIZ(int i, HashMap map, Aweme aweme, CommonAnchorBasicInfoStruct anchorInfo) {
        Object objCreateFailure;
        String str;
        String string;
        AwemeRawAd awemeRawAdLIZIZ;
        Object obj;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            boolean z = !awemeRawAdLIZIZ.isHardAd();
            boolean zIsDoubleStock = awemeRawAdLIZIZ.isDoubleStock();
            map.put("cid", awemeRawAdLIZIZ.getCreativeIdStr());
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            if (logExtra != null) {
                map.put("log_extra", logExtra);
            }
            String str2 = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_soft_ad", obj);
            if (zIsDoubleStock) {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_double_stock", str2);
            map.put("is_from_ad", ProfileManager.VERSION);
        }
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        try {
            String str3 = anchorInfo.extra;
            if (str3 != null) {
                objCreateFailure = new JSONObject(str3);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.anc2.f.ba.adf", "apusmcomp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        Pair pairLIZIZ = LIZIZ(jSONObject);
        if (pairLIZIZ != null) {
            map.put("anchor_second_text", pairLIZIZ.getFirst());
            map.put("anchor_second_text_type", pairLIZIZ.getSecond());
        }
        Pair pairLIZJ = LIZJ(jSONObject);
        if (pairLIZJ != null) {
            map.put("anchor_end_text", pairLIZJ.getFirst());
            map.put("anchor_end_text_type", pairLIZJ.getSecond());
        }
        if (aweme != null) {
            awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        }
        if (C193I.LJI(awemeRawAdLIZIZ2)) {
            str = "dou_plus";
        } else if (C193I.LJFF(aweme)) {
            str = "effective_ad";
        } else {
            str = "natural";
        }
        map.put("is_ad_channel", str);
        if (aweme == null || (string = Integer.valueOf(aweme.getAwemeType()).toString()) == null) {
            string = "";
        }
        map.put("aweme_type", string);
        if (AdFeedAnchorUtil.LIZJ(i)) {
            map.put("_param_for_special", "download_anchor");
        }
    }

    public static void LJII(String str, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, HashMap map) {
        Aweme aweme;
        Object objCreateFailure;
        String strOptString;
        String str2;
        String str3;
        String authorUid;
        Integer numValueOf;
        String creativeIdStr;
        String eventType;
        String str4;
        AwemeRawAd awemeRawAdLIZIZ;
        String str5;
        String groupIdForMob;
        AwemeRawAd awemeRawAdLIZIZ2;
        String str6 = ProfileManager.VERSION;
        AwemeRawAd awemeRawAdLIZIZ3 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        try {
            String str7 = commonAnchorBasicInfoStruct.extra;
            if (str7 != null) {
                objCreateFailure = new JSONObject(str7);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.anc2.f.ba.adf", "sennonlooanc2e", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        String str8 = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("anchor_type")) == null) {
            strOptString = "";
        }
        C1007470cDO c1007470cDO = new C1007470cDO();
        String str9 = commonAnchorBasicInfoStruct.id;
        if (str9 == null) {
            str9 = "";
        }
        c1007470cDO.LJFF("anchor_id", str9);
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.desc;
        if (anchorTextInfo == null || (str2 = anchorTextInfo.content) == null) {
            str2 = "";
        }
        c1007470cDO.LJFF("anchor_title", str2);
        AnchorTextInfo anchorTextInfo2 = commonAnchorBasicInfoStruct.title;
        if (anchorTextInfo2 == null || (str3 = anchorTextInfo2.content) == null) {
            str3 = "";
        }
        c1007470cDO.LJFF("anchor_title_tag", str3);
        c1007470cDO.LJFF("anchor_type", strOptString);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        c1007470cDO.LJFF("author_id", authorUid);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        c1007470cDO.LIZJ(numValueOf, "aweme_type");
        if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c1007470cDO.LJFF("cid", creativeIdStr);
        if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
            eventType = "";
        }
        c1007470cDO.LJFF("enter_from", eventType);
        c1007470cDO.LJFF("enter_method", "click_label");
        if (aweme != null && (groupIdForMob = aweme.getGroupIdForMob()) != null) {
            str8 = groupIdForMob;
        }
        c1007470cDO.LJFF("group_id", str8);
        if (aweme != null) {
            awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        }
        if (C193I.LJI(awemeRawAdLIZIZ3)) {
            str4 = "dou_plus";
        } else if (C193I.LJFF(aweme)) {
            str4 = "effective_ad";
        } else {
            str4 = "natural";
        }
        c1007470cDO.LJFF("is_ad_channel", str4);
        c1007470cDO.LJFF("is_from_ad", ProfileManager.VERSION);
        c1007470cDO.LJ(map);
        Pair pairLIZIZ = LIZIZ(jSONObject);
        if (pairLIZIZ != null) {
            c1007470cDO.LIZLLL("anchor_second_text", (String) pairLIZIZ.getFirst());
            c1007470cDO.LIZLLL("anchor_second_text_type", (String) pairLIZIZ.getSecond());
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            boolean z = !awemeRawAdLIZIZ.isHardAd();
            boolean zIsDoubleStock = awemeRawAdLIZIZ.isDoubleStock();
            if (!z) {
                str5 = "0";
            } else {
                str5 = ProfileManager.VERSION;
            }
            c1007470cDO.LJFF("is_soft_ad", str5);
            if (!zIsDoubleStock) {
                str6 = "0";
            }
            c1007470cDO.LIZLLL("is_double_stock", str6);
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map(str, c1007470cDO.LIZ);
        }
    }

    public static void LIZLLL(VideoItemParams videoItemParams, View anchorView, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z, long j, long j2) {
        AwemeRawAd awemeRawAdLIZIZ;
        AdEventData adEventData;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        CommonAnchorBasicInfoStruct anchorInfo = commonAnchorBasicInfoStruct;
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        String strLIZ = AdFeedAnchorUtil.LIZ(anchorView);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("click_position", strLIZ);
        linkedHashMap.put("is_double_line", Integer.valueOf(z ? 1 : 0));
        if (z) {
            linkedHashMap.put("double_line_time", Long.valueOf(j));
        }
        linkedHashMap.put("click_time", Long.valueOf(j2));
        int i = anchorInfo.type;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("click_position", AdFeedAnchorUtil.LIZ(anchorView));
        linkedHashMap2.put("is_double_line", Integer.valueOf(z ? 1 : 0));
        if (z) {
            linkedHashMap2.put("double_line_time", Long.valueOf(j));
        }
        linkedHashMap2.put("click_time", Long.valueOf(j2));
        LJ(i, "anchor_ad_entrance_click", videoItemParams, anchorInfo, "anchor", "feed_anchor_ad", linkedHashMap2);
        int i2 = anchorInfo.type;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && LJIIIIZZ(aweme)) {
            LJ(i2, "otherclick", videoItemParams, anchorInfo, "anchor", "anchor", linkedHashMap);
        }
        int i3 = anchorInfo.type;
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            if (awemeRawAdLIZIZ.getStock_type() == 1 || awemeRawAdLIZIZ.getAnchor_click_event_type() == 1 || ((adEventData = awemeRawAdLIZIZ.getAdEventData()) != null && adEventData.getBlindAd() == 1)) {
                anchorInfo = anchorInfo;
                LJ(i3, "click", videoItemParams, anchorInfo, "anchor", "feed_anchor_ad", linkedHashMap);
            } else if (CommonAdDataBaseUtils.LJJJJ(aweme2)) {
                anchorInfo = anchorInfo;
                LJ(i3, "click", videoItemParams, anchorInfo, "draw_ad", "feed_anchor_ad", linkedHashMap);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Anchor type : ");
        sb.append(anchorInfo.type);
        sb.append(", sendAdClickEvent");
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        AdALogHelper.LJIIIIZZ("ad_feed_anchor", msg);
    }

    public static void LJ(int i, String label, VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, String tag, String refer, Map map) {
        Object objCreateFailure;
        String strOptString;
        AwemeRawAd awemeRawAdLIZIZ;
        String authorUid;
        String groupIdForMob;
        Integer numValueOf;
        String hardtosoft;
        String str;
        String str2;
        HashMap map2;
        AwemeRawAd awemeRawAdLIZIZ2;
        AdEventData adEventData;
        AwemeRawAd awemeRawAdLIZIZ3;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(refer, "refer");
        Aweme aweme = videoItemParams.getAweme();
        Unit unit = null;
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            try {
                String str3 = anchorInfo.extra;
                if (str3 != null) {
                    objCreateFailure = new JSONObject(str3);
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.anc2.f.ba.adf", "senadm", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject == null || (strOptString = jSONObject.optString("anchor_type")) == null) {
                strOptString = "";
            }
            Aweme aweme2 = videoItemParams.getAweme();
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            if (aweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ(tag, awemeRawAdLIZIZ, label, null);
            c19818112ZcLJ.LIZLLL("click_label", "enter_method");
            c19818112ZcLJ.LIZJ(videoItemParams.getEventType(), "enter_from");
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            c19818112ZcLJ.LIZJ(authorUid, "author_id");
            c19818112ZcLJ.LIZJ(anchorInfo.id, "anchor_id");
            c19818112ZcLJ.LIZJ(Integer.valueOf(i), "original_anchor_type");
            if (aweme2 != null) {
                groupIdForMob = aweme2.getGroupIdForMob();
            } else {
                groupIdForMob = null;
            }
            c19818112ZcLJ.LIZJ(groupIdForMob, "group_id");
            c19818112ZcLJ.LIZJ(strOptString, "anchor_type");
            if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                numValueOf = Integer.valueOf(awemeRawAdLIZIZ3.getStock_type());
            } else {
                numValueOf = null;
            }
            c19818112ZcLJ.LIZJ(numValueOf, "stock_type");
            if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (adEventData = awemeRawAdLIZIZ2.getAdEventData()) != null) {
                hardtosoft = adEventData.getHardtosoft();
            } else {
                hardtosoft = null;
            }
            c19818112ZcLJ.LIZJ(hardtosoft, "hardtosoft");
            AnchorTextInfo anchorTextInfo = anchorInfo.desc;
            if (anchorTextInfo != null) {
                str = anchorTextInfo.content;
            } else {
                str = null;
            }
            c19818112ZcLJ.LIZJ(str, "anchor_title");
            AnchorTextInfo anchorTextInfo2 = anchorInfo.title;
            if (anchorTextInfo2 != null) {
                str2 = anchorTextInfo2.content;
            } else {
                str2 = null;
            }
            c19818112ZcLJ.LIZJ(str2, "anchor_title_tag");
            try {
                String str4 = anchorInfo.tracerInfo;
                if (str4 != null && (map2 = (HashMap) GsonUtil.fromJson(str4, (Class) new HashMap().getClass())) != null) {
                    for (Map.Entry entry : map2.entrySet()) {
                        c19818112ZcLJ.LIZJ(entry.getValue(), (String) entry.getKey());
                    }
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.anc2.f.ba.adf", "ccomadl", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            c19818112ZcLJ.LIZLLL(refer, "refer");
            c19818112ZcLJ.LIZ(map);
            Pair pairLIZIZ = LIZIZ(jSONObject);
            if (pairLIZIZ != null) {
                c19818112ZcLJ.LIZJ(pairLIZIZ.getFirst(), "anchor_second_text");
                c19818112ZcLJ.LIZJ(pairLIZIZ.getSecond(), "anchor_second_text_type");
            }
            Pair pairLIZJ = LIZJ(jSONObject);
            if (pairLIZJ != null) {
                c19818112ZcLJ.LIZJ(pairLIZJ.getFirst(), "anchor_end_text");
                c19818112ZcLJ.LIZJ(pairLIZJ.getSecond(), "anchor_end_text_type");
            }
            c19818112ZcLJ.LJIIIZ();
        }
    }
}
