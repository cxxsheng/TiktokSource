package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

/* renamed from: X.0xF6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815770xF6 {
    public static C1816910xGw LIZ(String str) {
        try {
            Gson gson = new Gson();
            if (str == null) {
                str = "";
            }
            C1816910xGw c1816910xGw = (C1816910xGw) GsonProtectorUtils.fromJson(gson, str, C1816910xGw.class);
            if (c1816910xGw == null) {
                return new C1816910xGw(null, null, null, null, null, null, null, null, null);
            }
            return c1816910xGw;
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs.mo.xrr5", "gmodfj", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return new C1816910xGw(null, null, null, null, null, null, null, null, null);
        }
    }
}
