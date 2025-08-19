package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1932307ao {
    public static final ToolbarButton LIZ(RevToolbarButton revToolbarButton) {
        int i = C1932707as.LIZIZ[revToolbarButton.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return ToolbarButton.FAST_GIFT;
        }
        return ToolbarButton.GIFT;
    }

    public static final NewToolbarButtonConstants LIZIZ(RevToolbarConstants revToolbarConstants) {
        Intrinsics.checkNotNullParameter(revToolbarConstants, "<this>");
        int i = C1932707as.LIZ[revToolbarConstants.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return AnonymousClass0785.LJ;
            }
            return AnonymousClass0785.LJ;
        }
        return C1814806wx.LJ;
    }
}
