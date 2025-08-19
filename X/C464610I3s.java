package X;

import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0I3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464610I3s {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Object params, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof JSONObject) {
            if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
                WidgetProcessUtil.LJII(eventName, (JSONObject) params);
                return;
            } else {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, (JSONObject) params, "com.example.ug.explore.api.widget.template.WidgetBasicAbilityProxy", "com.example.ug.explore.api.widget.template.WidgetBasicAbilityProxy", "mobAppWidgetOnEventV3", "(Ljava/lang/String;Ljava/lang/Object;)V", "0");
                return;
            }
        }
        if (!(params instanceof Map)) {
            return;
        }
        if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            WidgetProcessUtil.LJII(eventName, new JSONObject((Map) params));
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, (Map<String, String>) params, "com.example.ug.explore.api.widget.template.WidgetBasicAbilityProxy", "com.example.ug.explore.api.widget.template.WidgetBasicAbilityProxy", "mobAppWidgetOnEventV3", "(Ljava/lang/String;Ljava/lang/Object;)V", "0");
        }
    }

    public static void LIZ(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (WidgetProcessUtil.INSTANCE.isWidgetProcess()) {
            WidgetProcessUtil.LJIIIIZZ(tag, msg);
        } else {
            CrashlyticsWrapper.log(i, tag, msg);
        }
    }
}
