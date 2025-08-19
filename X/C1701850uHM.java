package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import com.ss.ugc.aweme.RelatedVideoExtraStruct;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701850uHM {
    @JvmStatic
    public static final void LIZ(Aweme aweme, Map<String, String> extraMap) {
        String str;
        String str2;
        String str3;
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        RecallReasonStruct recallReasonStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        String str4 = "";
        if (chanFeedVideoStruct == null || (recallReasonStruct = chanFeedVideoStruct.recallReason) == null || (str = recallReasonStruct.type) == null) {
            str = "";
        }
        extraMap.put("recall_reason", str);
        ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
        if (chanFeedVideoStruct2 == null || (str2 = chanFeedVideoStruct2.source) == null) {
            str2 = "";
        }
        extraMap.put("provider", str2);
        String strValueOf = String.valueOf(aweme.getAwemeType());
        if (strValueOf == null) {
            strValueOf = "";
        }
        extraMap.put("aweme_type", strValueOf);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        extraMap.put("item_id", aid);
        extraMap.put("enter_from", "homepage_mediumvideo");
        RelatedVideoExtraStruct relatedVideoExtraStruct = aweme.relatedVideoExtra;
        if (relatedVideoExtraStruct != null && (str3 = relatedVideoExtraStruct.tags) != null) {
            try {
                AhaUtil.Companion.getClass();
                C1701860uHN c1701860uHN = (C1701860uHN) Json.INSTANCE.fromJson(str3, C1701860uHN.class);
                C1220580hl7 c1220580hl7LIZ = c1701860uHN.LIZ();
                if (c1220580hl7LIZ == null || (strLIZ = c1220580hl7LIZ.LIZ()) == null) {
                    strLIZ = "";
                }
                extraMap.put("tag_name1", strLIZ);
                C1220580hl7 c1220580hl7LIZIZ = c1701860uHN.LIZIZ();
                if (c1220580hl7LIZIZ == null || (strLIZ2 = c1220580hl7LIZIZ.LIZ()) == null) {
                    strLIZ2 = "";
                }
                extraMap.put("tag_name2", strLIZ2);
                C1220580hl7 c1220580hl7LIZJ = c1701860uHN.LIZJ();
                if (c1220580hl7LIZJ != null && (strLIZ3 = c1220580hl7LIZJ.LIZ()) != null) {
                    str4 = strLIZ3;
                }
                extraMap.put("tag_name3", str4);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ut.mlc6", "m", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
