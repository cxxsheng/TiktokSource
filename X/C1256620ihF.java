package X;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.AppLinkHandler;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ihF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256620ihF {
    public long LIZ = -1;
    public final DeepLinkImpl LIZIZ;
    public C1241180iIL LIZJ;

    public final String LIZIZ() {
        try {
            String str = (String) Reflect.on(this.LIZIZ.mActivity).field("mReferrer", String.class).get();
            if (str != null) {
                return str;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.tea.dee1.dee3", "gcal11pacna", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final String LJI() {
        if (this.LIZIZ.getContext() instanceof AppLinkHandler) {
            return "AppLinkHandlerActivity";
        }
        if (DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(this.LIZIZ.getContext())) {
            return this.LIZIZ.getContext().getClass().getSimpleName();
        }
        if (this.LIZIZ.getContext() instanceof Application) {
            return "Application";
        }
        return "unknown";
    }

    public final String LJ() {
        String stringExtra;
        Intent intent = this.LIZIZ.getIntent();
        if (intent == null) {
            return null;
        }
        try {
            Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.REFERRER");
            if (uri != null) {
                return uri.toString();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.tea.dee1.dee3", "gref11ur", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            Uri uri2 = (Uri) intent.getParcelableExtra("android.intent.extra.REFERRER_NAME");
            if (uri2 != null) {
                return uri2.toString();
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ap.tea.dee1.dee3", "gref11ur", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            String stringExtra2 = intent.getStringExtra("android.intent.extra.REFERRER");
            if (stringExtra2 != null) {
                return stringExtra2;
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ap.tea.dee1.dee3", "gref11ur", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ap.tea.dee1.dee3", "gref11ur", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (stringExtra == null) {
            return null;
        }
        return stringExtra;
    }

    public C1256620ihF(DeepLinkImpl deepLinkImpl) {
        this.LIZIZ = deepLinkImpl;
    }

    public static void LIZ(Intent intent) {
        if (intent == null) {
            return;
        }
        intent.removeExtra("key_d_calling_point");
        intent.removeExtra("key_d_calling_context");
        intent.removeExtra("key_d_calling_thread_name");
        intent.removeExtra("key_d_calling_startactivity_call_stack");
        intent.removeExtra("key_d_to_which_activity");
        intent.removeExtra("key_d_in_out");
    }

    public static String LIZJ(Intent intent) {
        String string;
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        StringBuilder sb = new StringBuilder(128);
        sb.append("Extras { ");
        if (extras != null) {
            string = extras.toString();
        } else {
            string = "Bundle[EMPTY]";
        }
        sb.append(string);
        sb.append(" }");
        return intent.toString() + ", \n" + ((CharSequence) sb);
    }

    public static String LIZLLL(Intent intent) throws JSONException {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : extras.keySet()) {
                jSONObject.put(str, extras.getString(str));
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.tea.dee1.dee3", "gint2exstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final void LJFF(Uri uri) {
        String string;
        int i;
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (uri == null) {
                string = "";
            } else {
                string = uri.toString();
            }
            eventMapBuilderNewBuilder.appendParam("uri", string);
            int i2 = 1;
            if (this.LIZIZ.mFromNotification) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("from_notification", i);
            if (!this.LIZIZ.mIsSmartRouterIntercepted) {
                i2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_intercepted", i2);
            eventMapBuilderNewBuilder.appendParam("bundle_extra", LIZLLL(this.LIZIZ.getIntent()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("deeplink_fallback", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.app.tea.deeplink_track.DeepLinkTrackTea", "com.ss.android.ugc.aweme.app.tea.deeplink_track.DeepLinkTrackTea", "logDeeplinkFallback", "(Landroid/net/Uri;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.tea.dee1.dee3", "ldee1fal", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
