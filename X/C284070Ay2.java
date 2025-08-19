package X;

import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ay2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284070Ay2 {
    public final InterfaceC284080Ay3 LIZ;
    public long LIZIZ;

    public C284070Ay2(InterfaceC284080Ay3 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    public final void LIZ(String seiRaw) throws JSONException {
        Intrinsics.checkNotNullParameter(seiRaw, "seiRaw");
        if (TextUtils.isEmpty(seiRaw) || !StringsKt__StringsKt.contains$default((CharSequence) seiRaw, (CharSequence) "app_data", false, 2, (Object) null)) {
            return;
        }
        try {
            JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(seiRaw);
            if (rawSeiJsonObject.has("info") && rawSeiJsonObject.has("source") && TextUtils.equals(rawSeiJsonObject.optString("source"), "zego")) {
                Object obj = rawSeiJsonObject.get("info");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                rawSeiJsonObject = (JSONObject) obj;
            }
            if (rawSeiJsonObject.has("app_data")) {
                String string = JSONObjectProtectorUtils.getString(rawSeiJsonObject, "app_data");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                JSONObject jSONObject = new JSONObject(new Regex("\\\\").replace(string, ""));
                long jOptLong = jSONObject.optLong("timestamp");
                if (!jSONObject.has(MicroConstants.Key.VERSION)) {
                    return;
                }
                this.LIZ.LIZIZ(seiRaw);
                if (jOptLong > this.LIZIZ) {
                    this.LIZIZ = jOptLong;
                    this.LIZ.LIZJ(seiRaw);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.raw12", "usei", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
