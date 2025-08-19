package X;

import com.bytedance.ies.bullet.ui.common.view.TitleBarRightBtn;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545820qDh {
    public static TitleBarRightBtn LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        for (TitleBarRightBtn titleBarRightBtn : TitleBarRightBtn.values()) {
            if (Intrinsics.areEqual(titleBarRightBtn.getType(), type)) {
                return titleBarRightBtn;
            }
        }
        return null;
    }
}
