package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.comment.model.RelatedSearchViewStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.experiment.SearchEntrancePoiConfSettings;
import com.ss.android.ugc.aweme.experiment.SearchEntrancePoiConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.utils.NearbyPageSourceHelper;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0e19, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076760e19 {
    public static final void LIZIZ(String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (str == null) {
            str = "text";
        }
        map.put(Scene.SCENE_SERVICE, str);
    }

    public static final void LJI(String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (str == null) {
            str = "";
        }
        map.put("words_intent", str);
    }

    public static final void LIZJ(Map map, RelatedSearchViewStruct struct) {
        String strOptString;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(struct, "struct");
        String strLJI = struct.LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        map.put("impr_id", strLJI);
        JSONObject jSONObjectLJFF = struct.LJFF();
        if (jSONObjectLJFF != null && (strOptString = jSONObjectLJFF.optString("resp_from")) != null && strOptString.length() != 0) {
            map.put("resp_from", strOptString);
        }
    }

    public static final void LJFF(Aweme aweme, Map map) {
        AwemeStarAtlas starAtlasInfo;
        Map<String, String> mapLIZ;
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (aweme != null && (starAtlasInfo = aweme.getStarAtlasInfo()) != null && starAtlasInfo.getStarAtlasLogExtra() != null && (mapLIZ = AdAppendLogUtils.LJIIIIZZ().LIZ(aweme)) != null) {
            map.putAll(mapLIZ);
        }
    }

    public static final Map LIZLLL(String enterFrom, Map map) {
        SearchEntrancePoiConfig searchEntrancePoiConfig;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (NearbyPageSourceHelper.INSTANCE.isFromNearbyWithSingleStyle(enterFrom) || (searchEntrancePoiConfig = SearchEntrancePoiConfSettings.INSTANCE.getSearchEntrancePoiConfig(enterFrom)) == null) {
            return map;
        }
        String innerStreamSelfEnterFrom = searchEntrancePoiConfig.getInnerStreamSelfEnterFrom();
        if (innerStreamSelfEnterFrom == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(enterFrom);
            sb.append("_video_detail");
            innerStreamSelfEnterFrom = StringBuilderCache.release(sb);
        }
        String strLJIJI = C2401111IsM.LIZIZ.LJIJI();
        if (!searchEntrancePoiConfig.getInnerStreamShouldAppendEnterFromSecond() || strLJIJI == null || strLJIJI.length() == 0) {
            strLJIJI = "video_detail";
        }
        map.put("enter_from", innerStreamSelfEnterFrom);
        map.put("enter_from_second", strLJIJI);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(android.view.View r5, java.lang.String r6, java.util.Map r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "root"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils r0 = com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils.INSTANCE
            java.util.List r0 = r0.getChildren(r5)
            java.util.Iterator r2 = r0.iterator()
        L14:
            boolean r0 = r2.hasNext()
            r4 = 0
            r3 = 0
            if (r0 == 0) goto L6f
            java.lang.Object r5 = r2.next()
            r1 = r5
            android.view.View r1 = (android.view.View) r1
            boolean r0 = r1 instanceof X.C1076870e1K
            if (r0 == 0) goto L14
            X.0e1K r1 = (X.C1076870e1K) r1
            java.lang.String r1 = r1.getType()
            java.lang.String r0 = "content"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L14
        L35:
            boolean r0 = r5 instanceof X.C1076870e1K
            if (r0 == 0) goto L6b
            androidx.appcompat.widget.AppCompatTextView r5 = (androidx.appcompat.widget.AppCompatTextView) r5
            if (r5 == 0) goto L6b
            int r2 = r5.getWidth()
            android.text.TextPaint r0 = r5.getPaint()
            if (r6 != 0) goto L49
            java.lang.String r6 = ""
        L49:
            float r1 = r0.measureText(r6)
            float r0 = (float) r2
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L6c
            java.lang.CharSequence r2 = r5.getText()
            java.lang.String r0 = "getText(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1 = 2
            java.lang.String r0 = "…"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r2, r0, r4, r1, r3)
            if (r0 != 0) goto L6c
            java.lang.String r1 = "0"
        L66:
            java.lang.String r0 = "is_long"
            r7.put(r0, r1)
        L6b:
            return
        L6c:
            java.lang.String r1 = "1"
            goto L66
        L6f:
            r5 = r3
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1076760e19.LIZ(android.view.View, java.lang.String, java.util.Map):void");
    }

    public static final void LJ(VideoCommentPageParam videoCommentPageParam, Aweme aweme, Map map) {
        PlayProgressStruct playProgressStruct;
        JSONObject jSONObjectPut;
        String str;
        String aid;
        Intrinsics.checkNotNullParameter(map, "<this>");
        JSONObject jSONObject = new JSONObject();
        try {
            SearchServiceDelegate searchServiceDelegate = SearchServiceDelegate.LIZIZ;
            String strLLLI = searchServiceDelegate.LLLI();
            String str2 = "";
            if (strLLLI == null) {
                strLLLI = "";
            }
            jSONObject.put("search_id", strLLLI);
            if (aweme != null && (aid = aweme.getAid()) != null) {
                str2 = aid;
            }
            jSONObject.put("search_result_id", str2);
            jSONObject.put("search_keyword", searchServiceDelegate.E());
            if (videoCommentPageParam != null) {
                jSONObject.put("enter_from", videoCommentPageParam.getEventType());
                if (videoCommentPageParam.isEnterFullScreen()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject.put("is_fullscreen", str);
                jSONObjectPut = jSONObject.put("enter_from_second", videoCommentPageParam.getEnterMethod());
            } else {
                jSONObjectPut = null;
            }
            Result.m1866constructorimpl(jSONObjectPut);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com4.uti.CommentRsExtKt", "apseap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        map.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (aweme != null && (playProgressStruct = aweme.playProgress) != null) {
            map.put("video_play_duration", String.valueOf(playProgressStruct.playProgress));
        }
    }
}
