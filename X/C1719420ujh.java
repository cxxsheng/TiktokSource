package X;

import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0ujh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719420ujh {
    public static void LIZ(InterfaceC1719440ujj interfaceC1719440ujj, Context context, Function0<Unit> function0) {
        if (interfaceC1719440ujj != null && context != null) {
            if (!interfaceC1719440ujj.draftContentIsEmpty()) {
                DmtDialog.Builder builder = new DmtDialog.Builder(context);
                builder.setTitle(R.string.__res_0x7f1142fd);
                builder.setPositiveButton(R.string.__res_0x7f11120a, new DialogInterfaceOnClickListenerC1719460ujl(interfaceC1719440ujj, function0));
                builder.setNegativeButton(R.string.__res_0x7f113bee, (DialogInterface.OnClickListener) null);
                builder.create().showDmtDialog();
                return;
            }
            function0.invoke();
        }
    }
}
