package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import com.bytedance.android.livesdk.common.BottomConfirmAlertDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07EX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07EX {
    public static BottomConfirmAlertDialog LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b350);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        BottomConfirmAlertDialog bottomConfirmAlertDialog = new BottomConfirmAlertDialog(context, "确定要退出放映吗？", "立即退出", strLJJIII);
        bottomConfirmAlertDialog.setClickConfirmListener(new ACListenerS41S0100000_3(bottomConfirmAlertDialog, 27));
        return bottomConfirmAlertDialog;
    }
}
