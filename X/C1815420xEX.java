package X;

import com.bytedance.android.xr.xrsdk_api.model.XrParticipantFeature;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

/* renamed from: X.0xEX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815420xEX {
    public static XrParticipantFeature LIZ(String str) {
        String str2 = str;
        try {
            Gson gson = new Gson();
            if (str2 == null) {
                str2 = "";
            }
            XrParticipantFeature xrParticipantFeature = (XrParticipantFeature) GsonProtectorUtils.fromJson(gson, str2, XrParticipantFeature.class);
            if (xrParticipantFeature == null) {
                return new XrParticipantFeature(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            }
            return xrParticipantFeature;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.xrp4", "gmodfj", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return new XrParticipantFeature(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
    }
}
