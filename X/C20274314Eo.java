package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.ugc.aweme.LabelAction;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.StaticLabelInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Eo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20274314Eo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(C20274414Ep params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        final String eventType = params.LIZIZ.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        final Aweme aweme = params.LIZIZ.getAweme();
        final LabelCandidate labelCandidate = params.LIZJ;
        final Map<String, String> mapInvoke = params.LIZLLL.invoke();
        if (labelCandidate != null && aweme != null) {
            StaticLabelInfo staticLabelInfo = labelCandidate.staticLabel;
            if (staticLabelInfo != null) {
                str = staticLabelInfo.trackingInfo;
            } else {
                str = null;
            }
            final C440101gi c440101giLIZIZ = LIZIZ(str);
            Task.callInBackground(new Callable() { // from class: X.01gj
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C440001gh c440001ghLIZIZ;
                    Map<String, String> mapLIZ;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C440101gi c440101gi = c440101giLIZIZ;
                    Map<String, String> map = mapInvoke;
                    if (c440101gi != null && (mapLIZ = c440101gi.LIZ()) != null) {
                        linkedHashMap.putAll(mapLIZ);
                    }
                    if (map != null) {
                        linkedHashMap.putAll(map);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_label_click", (Map<String, String>) C20274314Eo.LIZ(eventType, aweme, labelCandidate, linkedHashMap), "com.ss.android.ugc.aweme.feed.tag.template.utils.TemplateTagTracker", "com.ss.android.ugc.aweme.feed.tag.template.utils.TemplateTagTracker$reportTagClick$1", "call", "()V", "0");
                    C440101gi c440101gi2 = c440101giLIZIZ;
                    if (c440101gi2 != null && (c440001ghLIZIZ = c440101gi2.LIZIZ()) != null) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3(c440001ghLIZIZ.LIZ(), c440001ghLIZIZ.LIZIZ(), "com.ss.android.ugc.aweme.feed.tag.template.utils.TemplateTagTracker", "com.ss.android.ugc.aweme.feed.tag.template.utils.TemplateTagTracker$reportTagClick$1", "call", "()V", "0");
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static C440101gi LIZIZ(String str) {
        Object objCreateFailure;
        Object obj = null;
        if (str == null) {
            return null;
        }
        try {
            objCreateFailure = (C440101gi) GsonProvider.CC.get().getGson().fromJson(str, C440101gi.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.tag.tem.ut.tem22", "patrai", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("TemplateTagTracker", "TemplateTagTracker parseTrackInfo fromJson error as " + thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (C440101gi) obj;
    }

    public static Map LIZ(String str, Aweme aweme, LabelCandidate labelCandidate, Map map) {
        String str2;
        String str3;
        StaticLabelInfo staticLabelInfo;
        List<LabelAction> list;
        String str4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    linkedHashMap.put(key, value);
                }
            }
        }
        linkedHashMap.put("enter_from", str);
        linkedHashMap.put("group_id", String.valueOf(aweme.getAid()));
        linkedHashMap.put("author_id", String.valueOf(aweme.authorUserId));
        linkedHashMap.put("label_position", "above_name");
        String str5 = null;
        if (labelCandidate != null) {
            str2 = labelCandidate.businessId;
        } else {
            str2 = null;
        }
        linkedHashMap.put("label_name", String.valueOf(str2));
        if (labelCandidate != null) {
            str5 = labelCandidate.labelGroup;
        }
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("label_group", str5);
        if (labelCandidate != null && (str4 = labelCandidate.labelType) != null) {
            str6 = str4;
        }
        linkedHashMap.put("label_type", str6);
        if (labelCandidate != null && (staticLabelInfo = labelCandidate.staticLabel) != null && (list = staticLabelInfo.actions) != null && !list.isEmpty()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("if_can_click", str3);
        return linkedHashMap;
    }
}
