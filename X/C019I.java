package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("images_pre_upload")
/* renamed from: X.019I, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019I {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "images_pre_upload", 31744, true);
    }
}
