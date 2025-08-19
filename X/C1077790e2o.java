package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorDetailPageInfo;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0e2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077790e2o {
    public static final /* synthetic */ int LIZ = 0;

    public static HunterDynamicData LIZ(Aweme aweme, String str) {
        String str2;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        AnchorDetailPageInfo anchorDetailPageInfo;
        String aid;
        long jLongValue;
        String str3;
        int i;
        String str4;
        String str5;
        String str6;
        String str7;
        AnchorAction anchorAction2;
        AnchorDetailPageInfo anchorDetailPageInfo2;
        String str8;
        AnchorAction anchorAction3;
        AnchorDetailPageInfo anchorDetailPageInfo3;
        AnchorTextInfo anchorTextInfo;
        AnchorTextInfo anchorTextInfo2;
        Long l;
        String str9;
        HashMap map;
        String string;
        CommonAnchorStruct commonAnchorStruct2;
        String str10 = str;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = null;
        HunterDynamicData hunterDynamicData = new HunterDynamicData(null, null, null, null, null, null, null, null, 1023);
        if (aweme != null && (commonAnchorStruct2 = aweme.commonAnchor) != null) {
            commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String str11 = "";
            if (commonAnchorBasicInfoStruct2 != null && (str9 = commonAnchorBasicInfoStruct2.tracerInfo) != null && (map = (HashMap) GsonUtil.fromJson(str9, (Class) new HashMap().getClass())) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str12 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value == null || (string = value.toString()) == null) {
                        string = "";
                    }
                    jSONObject2.put(str12, string);
                }
            }
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            jSONObject2.put("group_id", aid);
            if (aweme != null && (l = aweme.authorUserId) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            jSONObject2.put("author_id", jLongValue);
            if (commonAnchorBasicInfoStruct2 == null || (str3 = commonAnchorBasicInfoStruct2.id) == null) {
                str3 = "";
            }
            jSONObject2.put("anchor_id_real", str3);
            if (commonAnchorBasicInfoStruct2 != null) {
                i = commonAnchorBasicInfoStruct2.type;
            } else {
                i = 0;
            }
            jSONObject2.put("anchor_type_real", i);
            if (commonAnchorBasicInfoStruct2 == null || (str4 = commonAnchorBasicInfoStruct2.name) == null) {
                str4 = "";
            }
            jSONObject2.put("anchor_name", str4);
            if (str10 == null) {
                str10 = "";
            }
            jSONObject2.put("enter_from_real", str10);
            if (commonAnchorBasicInfoStruct2 == null || (anchorTextInfo2 = commonAnchorBasicInfoStruct2.title) == null || (str5 = anchorTextInfo2.content) == null) {
                str5 = "";
            }
            jSONObject2.put("anchor_title_tag", str5);
            if (commonAnchorBasicInfoStruct2 == null || (anchorTextInfo = commonAnchorBasicInfoStruct2.desc) == null || (str6 = anchorTextInfo.content) == null) {
                str6 = "";
            }
            jSONObject2.put("anchor_title", str6);
            if (commonAnchorBasicInfoStruct2 == null || (anchorAction3 = commonAnchorBasicInfoStruct2.action) == null || (anchorDetailPageInfo3 = anchorAction3.detailPageInfo) == null || (str7 = anchorDetailPageInfo3.detailPageTitle) == null) {
                str7 = "";
            }
            jSONObject2.put("detail_page_title", str7);
            if (commonAnchorBasicInfoStruct2 != null && (anchorAction2 = commonAnchorBasicInfoStruct2.action) != null && (anchorDetailPageInfo2 = anchorAction2.detailPageInfo) != null && (str8 = anchorDetailPageInfo2.detailPageDesc) != null) {
                str11 = str8;
            }
            jSONObject2.put("detail_page_desc", str11);
            Result.m1866constructorimpl(jSONObject.put("log_info", jSONObject2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.det41.hu.FeedAnchorDetailHunterUtil", "generateClientData", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        hunterDynamicData.LIZIZ = jSONObject;
        if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (anchorAction = commonAnchorBasicInfoStruct.action) == null || (anchorDetailPageInfo = anchorAction.detailPageInfo) == null || (str2 = anchorDetailPageInfo.lynxInfo) == null) {
            str2 = "{}";
        }
        hunterDynamicData.LIZ = str2;
        return hunterDynamicData;
    }
}
