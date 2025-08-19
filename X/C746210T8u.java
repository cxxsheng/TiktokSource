package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_publish_auto_save_album_opt")
/* renamed from: X.0T8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746210T8u {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "studio_publish_auto_save_album_opt", 31744, false);
    }
}
