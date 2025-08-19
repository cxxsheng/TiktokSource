package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1932407ap extends C1940907cC {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1932407ap(C1932507aq rule) {
        ToolbarButton toolbarButtonLIZ;
        Intrinsics.checkNotNullParameter(rule, "rule");
        RevToolbarButton revToolbarButton = rule.LIZ;
        if (revToolbarButton != null) {
            toolbarButtonLIZ = C1932307ao.LIZ(revToolbarButton);
        } else {
            toolbarButtonLIZ = null;
        }
        super(toolbarButtonLIZ, null, null, null);
    }
}
