package X;

import com.bytedance.android.xr.utils.XrBaseKevaUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xF0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815710xF0 extends XrBaseKevaUtils {
    public static final C1815710xF0 LIZJ = new C1815710xF0();

    public final void LJFF(String str, C1819710xLS obj) {
        String json;
        if (str == null) {
            return;
        }
        try {
            Gson gson = C1815290xEK.LIZ;
            Intrinsics.checkNotNullParameter(obj, "obj");
            json = GsonProtectorUtils.toJson(C1815290xEK.LIZ, obj);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.ut.xrk", "umis1calrem2i", "java/lang/Exception", ProfileManager.VERSION);
            json = "";
        }
        LJ().LIZ(json, "xr_miss_call_remind_last_room_info_".concat(str));
    }
}
