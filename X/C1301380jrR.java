package X;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;

/* renamed from: X.0jrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301380jrR {
    public static final C1301380jrR LIZ = new C1301380jrR();

    public static void LIZ(Context context, String str, DialogInterface.OnClickListener onClickListener) {
        if (TextUtils.isEmpty(str)) {
            str = "网络异常，请稍后重试";
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setMessage(str);
        builder.setPositiveButton("退出", onClickListener);
        builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
    }
}
