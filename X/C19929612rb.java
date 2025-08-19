package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.portrait.api.config.UploadPortraitConfig;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19929612rb {
    public static UploadPortraitConfig LIZ;
    public static final HashSet<String> LIZIZ = new HashSet<>();
    public static int LIZJ;
    public static long LIZLLL;

    public static void LIZ() {
        UploadPortraitConfig uploadPortraitConfigLJ;
        JsonObject portraits;
        try {
            InterfaceC19929512ra interfaceC19929512raLIZ = C19932912s8.LIZ();
            if (interfaceC19929512raLIZ != null) {
                uploadPortraitConfigLJ = interfaceC19929512raLIZ.LJ();
            } else {
                uploadPortraitConfigLJ = null;
            }
            LIZ = uploadPortraitConfigLJ;
            if (uploadPortraitConfigLJ != null && uploadPortraitConfigLJ.getEnable() && (portraits = uploadPortraitConfigLJ.getPortraits()) != null) {
                for (Map.Entry<String, JsonElement> entry : portraits.entrySet()) {
                    JsonElement value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "kv.value");
                    if (value.getAsInt() == 1) {
                        LIZIZ.add(entry.getKey());
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.por.api.up.UploadPortraitHelper", "checkAndInit", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
