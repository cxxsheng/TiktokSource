package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.property.CreateEnableTemplate;
import kotlin.jvm.JvmStatic;

@ABKey("edit_page_generic_template_bottom_entrance")
/* renamed from: X.0QN4, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QN4 {
    @JvmStatic
    public static final boolean LIZ() {
        if (!CreateEnableTemplate.LIZ() || !ABManager.getInstance().getBooleanValue(true, "edit_page_generic_template_bottom_entrance", 31744, false)) {
            return false;
        }
        return true;
    }
}
