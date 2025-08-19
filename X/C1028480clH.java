package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0clH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028480clH {
    public static final C1028480clH LIZ = new C1028480clH();

    public static Long LIZJ(String str) {
        Object objCreateFailure;
        String strLJFF;
        if (str == null) {
            objCreateFailure = null;
        } else {
            try {
                objCreateFailure = Uri.parse(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.an.ut.MarkAnchorUtils", "getSpuId", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri == null || (strLJFF = C028B.LJFF(uri, "spu_id")) == null) {
            return null;
        }
        return StringsKt__StringNumberConversionsKt.toLongOrNull(strLJFF);
    }

    public static String LIZIZ(View view, String btm) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        if (view == null) {
            return "";
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(btm, pageFinderVia, null);
        if (strCreateJumpSourceBtmToken == null) {
            return "";
        }
        return strCreateJumpSourceBtmToken;
    }

    public static Map LIZ(String btm, View view) {
        Object objCreateFailure;
        boolean z;
        Intrinsics.checkNotNullParameter(btm, "btm");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (view == null) {
            return linkedHashMap;
        }
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(view);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            objCreateFailure = C399901aE.LIZ(FormatExtensionKtKt.toJSONObject(btmSDK.createReportParams(btm, pageFinderVia)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.an.ut.MarkAnchorUtils", "getBtmParams", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        HashMap map = (HashMap) objCreateFailure;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                boolean z2 = true;
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (str2.length() <= 0) {
                        z2 = false;
                    }
                    if (z2) {
                        linkedHashMap.put(str, str2);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static Map LIZLLL(String str, FeedParam feedParam, Aweme aweme, Map map) {
        String authorUid;
        String aid;
        String string;
        String string2;
        String string3;
        boolean z;
        boolean z2;
        String str2;
        String string4;
        String eventType;
        boolean z3;
        boolean z4;
        String eventType2;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        String str3 = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        linkedHashMap.put("author_id", authorUid);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        if (aweme == null || (string = Integer.valueOf(aweme.getFollowStatus()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("follow_status", string);
        LIZ.getClass();
        Long lLIZJ = LIZJ(str);
        if (lLIZJ == null || (string2 = lLIZJ.toString()) == null) {
            string2 = "";
        }
        linkedHashMap.put("spu_id", string2);
        String strLJFF = null;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            string3 = creativeId.toString();
        } else {
            string3 = null;
        }
        if (string3 != null && string3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!(!z)) {
            string3 = null;
        }
        if (string3 != null) {
            linkedHashMap.put("cid", string3);
        }
        if (aweme != null && aweme.isAd()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_ad", str2);
        if (aweme == null || (string4 = Integer.valueOf(aweme.getAnchorType()).toString()) == null) {
            string4 = "";
        }
        linkedHashMap.put("anchor_type", string4);
        if (feedParam == null || (eventType = feedParam.getEventType()) == null) {
            eventType = "";
        }
        linkedHashMap.put("enter_from", eventType);
        if (feedParam != null && (eventType2 = feedParam.getEventType()) != null) {
            str3 = eventType2;
        }
        linkedHashMap.put("source_page", str3);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                if (uri != null) {
                    strLJFF = C028B.LJFF(uri, "context_params");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.an.ut.MarkAnchorUtils", "gtrap", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return linkedHashMap;
            }
        }
        if (strLJFF != null && strLJFF.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            Object objFromJson = GsonUtil.fromJson(strLJFF, new TypeToken<Map<String, ? extends String>>() { // from class: X.01mv
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                String str4 = (String) entry.getKey();
                String str5 = (String) entry.getValue();
                if (str5.length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4 && !Intrinsics.areEqual(str5, "null")) {
                    linkedHashMap.put(str4, str5);
                }
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return linkedHashMap;
    }

    public static void LJ(String eventName, String str, FeedParam feedParam, Aweme aweme, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckH = new C1027860ckH();
        LIZ.getClass();
        c1027860ckH.LIZIZ = LIZLLL(str, feedParam, aweme, map);
        iCommerceServiceLIZIZ.logCommerceEvents(eventName, c1027860ckH);
    }
}
