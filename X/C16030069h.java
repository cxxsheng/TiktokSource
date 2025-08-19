package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16030069h {
    public final JsonObject LIZ;

    public C16030069h(String str) {
        this.LIZ = new JsonObject();
        if (str != null && str.length() > 0) {
            try {
                Object objFromJson = GsonHelper.get().fromJson(str, JsonObject.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                this.LIZ = (JsonObject) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.ut.gif39", "<i", "java/lang/Exception", ProfileManager.VERSION);
                C21223317um.LIZJ(4, "GiftExtraBuilder", "GiftExtraBuilder input is not jsonString", null);
            }
        }
    }
}
