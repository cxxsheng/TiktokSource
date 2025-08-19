package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19807512Va {
    public static final /* synthetic */ int LJI = 0;
    public C11ZY LIZ;
    public InterfaceC19563611Zf LIZIZ;
    public final long LIZJ;
    public final C12VK LIZLLL;
    public final AppLinkEventConfig LJ;
    public long LJFF;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("cid", Long.valueOf(this.LIZJ));
            jSONObject.putOpt("applink_model", this.LIZLLL.LIZ());
            jSONObject.putOpt("applink_event_config", this.LJ.LIZ());
            jSONObject.putOpt("applink_time", Long.valueOf(this.LJFF));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.mo.NativeAppLinkModel", "tstr", "java/lang/Exception", ProfileManager.VERSION);
            C12W7.LIZIZ("NativeAppLinkModel toJson", e);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …       }\n    }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C19807512Va(C12VK appLinkModel, AppLinkEventConfig appLinkEventConfig) {
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "appLinkEventConfig");
        this.LIZJ = appLinkModel.LIZIZ;
        this.LIZLLL = appLinkModel;
        this.LJ = appLinkEventConfig;
    }
}
