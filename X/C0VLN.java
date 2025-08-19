package X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.collection.RenamedArraySet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0VLN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VLN {
    public static final RenamedArraySet<Integer> LIZ;

    static {
        RenamedArraySet<Integer> renamedArraySet = new RenamedArraySet<>();
        LIZ = renamedArraySet;
        renamedArraySet.add(1039);
        renamedArraySet.add(1049);
        renamedArraySet.add(1050);
    }

    public static void LIZ(Context context, String str) {
        String string = context.getString(R.string.__res_0x7f110ec2);
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setMessage(str);
        builder.setPositiveButton(string, (DialogInterface.OnClickListener) null);
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        dialogShowDmtDialog.setCancelable(true);
        dialogShowDmtDialog.setCanceledOnTouchOutside(true);
    }
}
