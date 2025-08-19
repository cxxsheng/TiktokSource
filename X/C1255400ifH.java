package X;

import android.app.Activity;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ifH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255400ifH extends C1253270ibq implements InterfaceC1254380idd {
    public final AtomicBoolean a = new AtomicBoolean();
    public final List<String> b = new ArrayList();
    public String c = "";
    public long d;

    @Override // X.InterfaceC1254380idd
    public final boolean LIZLLL(String str) {
        return Intrinsics.areEqual("search", str);
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.c = name;
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String name = activity.getClass().getName();
        List<String> list = this.b;
        Intrinsics.checkNotNull(name);
        ((ArrayList) list).add(name);
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).W(name)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("interval_time_after_back_event", SystemClock.uptimeMillis() - this.d);
                jSONObject.put("page_record", this.b.toString());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.bac4.mob10", "oacsta7", "java/lang/Throwable", ProfileManager.VERSION);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_activity_create_after_back_event", jSONObject, "com.ss.android.ugc.aweme.deeplink.back.MobEventListener", "com.ss.android.ugc.aweme.deeplink.back.MobEventListener", "onActivityStarted", "(Landroid/app/Activity;)V", "0");
        }
    }

    @Override // X.InterfaceC1254380idd
    public void onEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (Intrinsics.areEqual(str, "search")) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                jSONObject3.put("stack_trace", CollectionsKt___CollectionsKt.joinToString$default(ArraysKt___ArraysKt.toList(stackTrace), "\n", null, null, 0, null, null, 62, null));
                jSONObject3.put("last_resume_page", this.c);
                jSONObject3.put("page_record", this.b.toString());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.bac4.mob10", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_event_after_back_event", jSONObject3, "com.ss.android.ugc.aweme.deeplink.back.MobEventListener", "com.ss.android.ugc.aweme.deeplink.back.MobEventListener", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "0");
        }
    }
}
