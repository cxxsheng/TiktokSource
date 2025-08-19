package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.commerce.service.models.ShopAnchorInfoExtra;

/* renamed from: X.0cjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027340cjR {
    public static final C1027160cj9 LIZ(ShopAnchorInfoExtra shopAnchorInfoExtra) {
        String strLIZ;
        if (shopAnchorInfoExtra != null && (strLIZ = shopAnchorInfoExtra.LIZ()) != null) {
            try {
                return (C1027160cj9) GsonProtectorUtils.fromJson(new Gson(), strLIZ, new TypeToken<C1027160cj9>() { // from class: X.0cjS
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.ext1.ecs60", "ganccon2", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        return null;
    }
}
