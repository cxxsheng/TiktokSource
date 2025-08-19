package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qQ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553490qQ4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(ISchemaData iSchemaData, final String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(iSchemaData, eventMapBuilderNewBuilder);
        Task.call(new Callable() { // from class: X.02J4
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eventMapBuilderNewBuilder.appendParam("button_type", buttonType);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_page_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper", "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper$mobSearchPageClick$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LIZLLL(ISchemaData iSchemaData, final String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(iSchemaData, eventMapBuilderNewBuilder);
        Task.call(new Callable() { // from class: X.02J6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eventMapBuilderNewBuilder.appendParam("button_type", buttonType);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_page_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper", "com.ss.android.ugc.aweme.bullet.helper.SearchLandingPageMobHelper$mobSearchPagePanelClick$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    public static void LIZ(ISchemaData iSchemaData, EventMapBuilder eventMapBuilder) {
        if (iSchemaData != null) {
            eventMapBuilder.appendParam("url", iSchemaData.getUrl().getQueryParameter("url"));
            String value = new StringParam(iSchemaData, "track_duration_custom_params", "").getValue();
            if (value != null) {
                try {
                    JSONObject jSONObject = new JSONObject(value);
                    eventMapBuilder.appendParam("enter_from", jSONObject.optString("enter_from"));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("search_id", jSONObject.optString("search_id"));
                    eventMapBuilder.appendParam("search_id", jSONObject.optString("search_id"));
                    jSONObject2.put("search_keyword", jSONObject.optString("search_keyword"));
                    jSONObject2.put("search_result_id", jSONObject.optString("search_result_id"));
                    eventMapBuilder.appendParam("search_result_id", jSONObject.optString("search_result_id"));
                    jSONObject2.put("token_type", jSONObject.optString("token_type"));
                    eventMapBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.h.sea168", "buseapagcomp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static void LIZIZ(ISchemaData iSchemaData, EventMapBuilder eventMapBuilder) {
        if (iSchemaData != null) {
            eventMapBuilder.appendParam("url", iSchemaData.getUrl().getQueryParameter("url"));
            String value = new StringParam(iSchemaData, "track_duration_custom_params", "").getValue();
            if (value != null) {
                try {
                    eventMapBuilder.appendParam("enter_from", new JSONObject(value).optString("enter_from"));
                    eventMapBuilder.appendParam("is_search_button", ProfileManager.VERSION);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.h.sea168", "buseapagreup", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }
}
