package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kK2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319110kK2 {
    public static final IDuxToastOperation LIZ(FragmentActivity activity, String toastContent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(toastContent, "toastContent");
        return DuxToastV2.INSTANCE.LJFF(activity, new DuxToastContent.DuxToastTextContent(toastContent), new C954403hT(DuxUnitExtensionKt.dp2px(56)), new DuxToastTopLocation(0, DuxUnitExtensionKt.dp2px(86)), 3000, true, false, false);
    }
}
