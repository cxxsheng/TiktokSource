package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.io.FilesKt__FileReadWriteKt;
import org.json.JSONObject;

/* renamed from: X.0vit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757360vit {
    public static final C1766440vxX LIZ = new C1766440vxX();
    public static Boolean LIZIZ;
    public static final List<String> LIZJ;
    public static volatile boolean LIZLLL;

    static {
        Boolean boolValueOf;
        File file = new File("/data/local/tmp/ve/loadso_hook.json");
        if (file.exists()) {
            try {
                boolValueOf = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(new JSONObject(FilesKt__FileReadWriteKt.readText$default(file, null, 1, null)), "enable"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tecommonenvinitializer.diagnosis.LoadLibraryWrapper$Companion", "locon", "java/lang/Exception", ProfileManager.VERSION);
                boolValueOf = Boolean.FALSE;
            }
            LIZIZ = boolValueOf;
        }
        LIZJ = new ArrayList();
        LIZLLL = true;
    }
}
