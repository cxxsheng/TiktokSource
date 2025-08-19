package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("extract_frame_upload_frame_size_experiment")
/* renamed from: X.0jgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294640jgZ {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "extract_frame_upload_frame_size_experiment", 31744, false);
    }
}
