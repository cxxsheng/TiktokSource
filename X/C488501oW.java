package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01oW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C488501oW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Function2 putAction) {
        Intrinsics.checkNotNullParameter(putAction, "putAction");
        if (str != null && str.length() != 0) {
            try {
                for (Map.Entry<String, JsonElement> entry : ((JsonObject) GsonProvider.CC.get().getGson().fromJson(str, JsonObject.class)).entrySet()) {
                    Intrinsics.checkNotNull(entry);
                    String key = entry.getKey();
                    String asString = entry.getValue().getAsString();
                    Intrinsics.checkNotNull(key);
                    Intrinsics.checkNotNull(asString);
                    putAction.invoke(key, asString);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec23.RecUserMobUtil", "appenTrackInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
