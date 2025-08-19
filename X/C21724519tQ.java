package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.ZlinkApi;
import org.json.JSONObject;

/* renamed from: X.19tQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21724519tQ {
    public static C21728119u0 LIZ;

    public static void LIZ() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_init", ZlinkApi.INSTANCE.isInited());
            C21727119tq.LIZJ("start to check clipboard", "clipboard_invoke", jSONObject, LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onClipBoardStart", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(int i, String str, C21728119u0 c21728119u0) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", i);
            jSONObject.put("scheme", str);
            C21727119tq.LIZJ("link invoke end", "link_invoke", jSONObject, c21728119u0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onLinkInvokeEnd", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(int i, String str, C21728119u0 c21728119u0) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", i);
            jSONObject.put("url", str);
            C462750HyY.LIZJ(new RunnableC21727219tr("link_invoke", "parse link fail", jSONObject, c21728119u0));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onLinkParseFail", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(int i, String str, C21728119u0 c21728119u0) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", i);
            jSONObject.put("scheme", str);
            C21727119tq.LIZJ("parse link success", "link_invoke", jSONObject, c21728119u0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onLinkParseSuccess", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
