package X;

import X.C158S;
import Y.AConsumerS123S0100000_36;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S0101000_41;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0yaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867510yaY {
    public static final C1867510yaY LIZ = new C1867510yaY();

    @JvmStatic
    public static final void LIZ(final int i, final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setMessage(context.getString(R.string.__res_0x7f113fe2));
        builder.setPositiveButton(R.string.__res_0x7f113fe4, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.notification.session.GeneralNoticeHelper$clickFoldOption$builder$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("fold_type", 1);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(i);
                jSONObject.put("fold_groups", jSONArray);
                C158S.b.dispatchActionByFoldNotice("fold", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS140S0101000_41(i, context, 2), 82), new AConsumerS123S0100000_36((Function1) new ALambdaS897S0100000_13(context, 596), 82));
            }
        });
        builder.setNegativeButton(R.string.__res_0x7f113fe3, new DialogInterface.OnClickListener() { // from class: X.0yaa
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                dialogInterface.dismiss();
            }
        });
        Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
        dialogShowDmtDialog.setCanceledOnTouchOutside(false);
        dialogShowDmtDialog.setCancelable(false);
        dialogShowDmtDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0yaZ
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                return i2 == 4;
            }
        });
    }
}
