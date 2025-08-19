package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;

@ABKey("show_create_group_chat")
/* renamed from: X.01U0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01U0 {
    @JvmStatic
    public static final boolean LIZ() {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "show_create_group_chat", 31744, true);
        CrashlyticsWrapper.log("ShareShowCreateGroupChatExp", "can show create group " + booleanValue);
        return booleanValue;
    }
}
