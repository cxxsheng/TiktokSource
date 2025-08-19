package X;

import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ter, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756300Ter {
    public static final C756300Ter LIZIZ = new C756300Ter();
    public final /* synthetic */ C756390Tf0 LIZ = new Object() { // from class: X.0Tf0
    };

    public final NLEVideoEncodeSettings LIZ(VEVideoEncodeSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        getClass();
        ToolsLogUtil.i(C0GHI.LIZIZ, "VESettings2NLESettings", "ByMediaPublic");
        return C1IBC.LJFF(settings);
    }
}
