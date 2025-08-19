package X;

import O.O;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

@ABKey("recommend_user_dialog_test_mode")
/* renamed from: X.0jtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302540jtJ {
    public static final C1302540jtJ LIZ = new C1302540jtJ();

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strC = O.C("推人弹窗测试模式toast: ", msg);
        if (ABManager.getInstance().getBooleanValue(true, "recommend_user_dialog_test_mode", 31744, false)) {
            DmtToast.makeNegativeToast(ActivityStack.getTopActivity(), strC, 1500).show();
        }
    }
}
