package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627010sKe implements InterfaceC1627420sLJ {
    public final Context a;
    public final int b;

    @Override // X.InterfaceC1627420sLJ
    public final void onPause() throws JSONException {
        ALogger.d("CommonHybridComponent", "on pause");
        LIZJ(false);
    }

    @Override // X.InterfaceC1627420sLJ
    public final void onResume() throws JSONException {
        ALogger.d("CommonHybridComponent", "on resume");
        LIZJ(true);
    }

    public final void LIZJ(boolean z) throws JSONException {
        try {
            new JSONObject().put("visible", z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.sho11.com152", "senvisjse", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C1627010sKe(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i;
    }
}
