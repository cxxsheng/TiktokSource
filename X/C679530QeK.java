package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.property.CreateEnableTemplate;
import kotlin.jvm.JvmStatic;

@ABKey("edit_page_support_slide_effect")
/* renamed from: X.0QeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679530QeK {
    @JvmStatic
    public static final boolean LIZ() {
        if (!CreateEnableTemplate.LIZ() || !ABManager.getInstance().getBooleanValue(true, "edit_page_support_slide_effect", 31744, false)) {
            return false;
        }
        return true;
    }
}
