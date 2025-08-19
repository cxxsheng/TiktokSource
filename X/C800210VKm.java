package X;

import Y.ACListenerS252S0200000_19;
import Y.ADListenerS707S0100000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800210VKm {
    public static final C800210VKm LIZ = new C800210VKm();

    public static void LIZJ(C800210VKm c800210VKm, Context context, int i, JSONObject jSONObject) {
        String strOptString;
        c800210VKm.getClass();
        if (context == null) {
            AccountLog.LIZJ("AccountLockHelper", "show lock dialog by error code, context is null");
            return;
        }
        if (jSONObject == null || (strOptString = jSONObject.optString(MiPushMessage.KEY_DESC)) == null) {
            strOptString = "";
        }
        if (i != 2027 && i != 2028) {
            if (i != 2003 && i != 2004) {
                return;
            }
            LIZ.getClass();
            LIZIZ(context, strOptString, jSONObject, null);
            return;
        }
        LIZ.getClass();
        LIZ(context, strOptString, jSONObject, null);
    }

    public static void LIZ(Context context, String errorMsg, JSONObject jSONObject, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (errorMsg.length() == 0) {
            errorMsg = context.getString(R.string.__res_0x7f1154af);
        }
        StringBuilder sb = new StringBuilder(errorMsg);
        if (jSONObject != null) {
            long jOptLong = jSONObject.optLong("lock_until");
            if (jOptLong != 0) {
                sb.append("\n");
                sb.append(new SimpleDateFormat("锁定解除时间：yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date(jOptLong * 1000)));
            }
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setMessage(sb.toString());
        builder.setTitle(R.string.__res_0x7f110904);
        builder.setPositiveButton(R.string.__res_0x7f110888, new DialogInterface.OnClickListener() { // from class: X.0VKn
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(builder.create().showDmtDialog(), new ADListenerS707S0100000_19(function0, 5));
    }

    public static void LIZIZ(Context context, String errorMsg, JSONObject jSONObject, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        if (TextUtils.isEmpty(errorMsg)) {
            errorMsg = context.getString(R.string.__res_0x7f110902);
        }
        builder.setMessage(errorMsg);
        builder.setTitle(R.string.__res_0x7f110904);
        builder.setPositiveButton(R.string.__res_0x7f11b510, new ACListenerS252S0200000_19(jSONObject, context, 5));
        builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0VKo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(builder.create().showDmtDialog(), new ADListenerS707S0100000_19(function0, 6));
    }
}
