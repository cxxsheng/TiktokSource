package X;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15MR, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15MR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Double d, Double d2) {
        if (d != null && !Intrinsics.areEqual(d, 0.0d) && !Double.isNaN(d.doubleValue()) && d2 != null && !Intrinsics.areEqual(d2, 0.0d) && !Double.isNaN(d2.doubleValue())) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Context context, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(context, R.style.Theme_AppCompat_Light_Dialog).setMessage(R.string.__res_0x7f1135fb).setPositiveButton(R.string.__res_0x7f1169cf, onClickListener).setNegativeButton(R.string.__res_0x7f1169ce, onClickListener2)).setCanceledOnTouchOutside(false);
    }
}
