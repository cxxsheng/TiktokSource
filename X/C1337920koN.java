package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_meme_follow_auto_with_quick_flash_sticker")
/* renamed from: X.0koN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337920koN {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_meme_follow_auto_with_quick_flash_sticker", 31744, false);
    }
}
