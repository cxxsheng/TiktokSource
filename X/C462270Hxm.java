package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462270Hxm {
    public static View LIZ(String str, View view, Context context, int i) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("type=");
        sb2.append(view.getClass().getName());
        sb2.append("\n");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("id=");
        sb3.append(view.getId());
        sb3.append("\n");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("childCount=");
        sb4.append(((ViewGroup) view).getChildCount());
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append("isX2COpen=");
        sb5.append(C0IE6.LIZIZ);
        sb.append(StringBuilderCache.release(sb5));
        CrashlyticsWrapper.log(sb.toString());
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("x2c_error", sb.toString());
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        if (jSONObjectBuild == null) {
            jSONObjectBuild = new JSONObject();
        }
        try {
            if (!TextUtils.isEmpty("")) {
                jSONObjectBuild.put("service", "");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.inf4.x2c2", "mocoml", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        MonitorUtils.monitorCommonLog("x2c_error", jSONObjectBuild);
        if (i == 0) {
            return null;
        }
        return LayoutInflater.from(context).inflate(i, (ViewGroup) null);
    }
}
