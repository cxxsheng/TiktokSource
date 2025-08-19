package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("reuse_record_frames")
/* renamed from: X.019K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019K {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "reuse_record_frames", 31744, false);
    }
}
