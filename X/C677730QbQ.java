package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0QbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677730QbQ {
    @JvmStatic
    public static final void LIZ(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext) {
        BizData bizData;
        Activity activity;
        BizData bizData2;
        Activity activity2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (shortVideoContext == null) {
            return;
        }
        String activityExtraJson = shortVideoContext.getEditReportModel().getActivityExtraJson();
        String activityMobJson = null;
        if (TextUtils.isEmpty(activityExtraJson)) {
            Creation creation = shortVideoContext.U6;
            if (creation != null && (bizData2 = creation.getBizData()) != null && (activity2 = bizData2.getActivity()) != null) {
                activityExtraJson = activity2.getActivityExtraJson();
            } else {
                activityExtraJson = null;
            }
        }
        if (!TextUtils.isEmpty(activityExtraJson)) {
            try {
                Intrinsics.checkNotNull(activityExtraJson);
                JSONObject jSONObject = new JSONObject(activityExtraJson);
                if (jSONObject.has("life_scene_type")) {
                    if (Intrinsics.areEqual("life_publish_tool", jSONObject.get("life_scene_type"))) {
                        String activityMobJson2 = shortVideoContext.getEditReportModel().getActivityMobJson();
                        if (TextUtils.isEmpty(activityMobJson2)) {
                            Creation creation2 = shortVideoContext.U6;
                            if (creation2 != null && (bizData = creation2.getBizData()) != null && (activity = bizData.getActivity()) != null) {
                                activityMobJson = activity.getActivityMobJson();
                            }
                            activityMobJson2 = activityMobJson;
                        }
                        if (!TextUtils.isEmpty(activityMobJson2)) {
                            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"material_source", "life_user_type", "template_name", "template_max_pic_cnt", "template_min_pic_cnt"});
                            try {
                                Intrinsics.checkNotNull(activityMobJson2);
                                for (Map.Entry entry : ((HashMap) C01ZR.LJ(new JSONObject(activityMobJson2))).entrySet()) {
                                    String str = (String) entry.getKey();
                                    Object value = entry.getValue();
                                    if (listListOf.contains(str)) {
                                        if (value instanceof String) {
                                            eventMapBuilder.appendParam(str, (String) value);
                                        } else {
                                            eventMapBuilder.appendParam(str, value);
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.loc38", "appubtoosce2p", "java/lang/Exception", ProfileManager.VERSION);
                                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                                CrashlyticsWrapper.logException(e);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.loc38", "isloclifpubtoosce2", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                CrashlyticsWrapper.logException(e2);
            }
        }
    }
}
