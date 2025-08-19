package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("album_ai_creation_show_recommend")
/* renamed from: X.0Ga0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422050Ga0 {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "album_ai_creation_show_recommend", 31744, false);
    }
}
