package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.model.ExtraInfoModel;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.ContextTargetAwemeManager;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.ContextTargetAwemeManager$Companion$observableAwemeMap$1;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Fc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20020913Fc {
    public static C20021113Fe LIZIZ(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        ContextTargetAwemeManager$Companion$observableAwemeMap$1 contextTargetAwemeManager$Companion$observableAwemeMap$1 = ContextTargetAwemeManager.LIZIZ;
        Object value = contextTargetAwemeManager$Companion$observableAwemeMap$1.get((Object) groupId);
        if (value == null) {
            Iterator it = new ArrayList(contextTargetAwemeManager$Companion$observableAwemeMap$1.entrySet()).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (Intrinsics.areEqual(((C20021113Fe) entry.getValue()).LIZIZ, groupId)) {
                    value = entry.getValue();
                }
            }
        }
        return (C20021113Fe) value;
    }

    public static JSONObject LIZ(String awemeId) throws JSONException {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        C20021113Fe c20021113Fe = (C20021113Fe) ContextTargetAwemeManager.LIZIZ.get((Object) awemeId);
        if (c20021113Fe == null || (aweme = c20021113Fe.LIZJ) == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("aweme_status", 3);
        jSONObject.put("slot_id", aweme.getAid());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(RecentFeedRecorderService.LIZ.LJIIIIZZ(aweme));
        List<Aweme> adCandidatesList = aweme.getAdCandidatesList();
        if (adCandidatesList != null) {
            for (Aweme aweme2 : adCandidatesList) {
                RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
                Intrinsics.checkNotNull(aweme2);
                jSONArray.put(recentFeedRecorderService.LJIIIIZZ(aweme2));
            }
        }
        jSONObject.put("aweme_candidate_data", jSONArray);
        return jSONObject;
    }

    public static Aweme LIZJ(String str) {
        String aid;
        String desc;
        String bindAwemeId;
        ExtraInfoModel extraInfoModel;
        Aweme aweme = (Aweme) TypeIntrinsics.asMutableMap(ContextTargetAwemeManager.LIZJ).remove(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已确立获取到广告 ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        sb.append(desc);
        StringBuilderCache.release(sb);
        if (aweme != null && (extraInfoModel = aweme.getExtraInfoModel()) != null) {
            bindAwemeId = extraInfoModel.getBindAwemeId();
        } else {
            bindAwemeId = null;
        }
        TypeIntrinsics.asMutableMap(ContextTargetAwemeManager.LIZIZ).remove(bindAwemeId);
        if (aweme != null) {
            AwemeAdRankPitayaService.LIZ.LJIILLIIL(5, "context_target_ad_pop", "有刷广告和绑定视频从客户端的缓存中弹出", null);
        }
        return aweme;
    }
}
