package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("music_recommend_with_zip_uri")
/* renamed from: X.0199, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0199 {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "music_recommend_with_zip_uri", 31744, true);
    }
}
