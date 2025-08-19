package X;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.base.runtime.depend.DialogBuilder;
import com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543300q9d {
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static View LIZIZ(Context context) {
        View containerLoadingView;
        IHostStyleUIDepend iHostStyleUIDepend = C1544500qBZ.LJ;
        if (iHostStyleUIDepend != null && (containerLoadingView = iHostStyleUIDepend.getContainerLoadingView(context)) != null) {
            return containerLoadingView;
        }
        return new C043W(context);
    }

    public static Activity LIZ(Context context) {
        for (Context baseContext = context; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof Activity) {
                return (Activity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("find non-ContextWrapper in view: ");
                sb.append(context);
                StringBuilderCache.release(sb);
                C0KZV.LIZIZ("RifleViewUtils");
                return null;
            }
        }
        return null;
    }

    public static void LIZLLL(DialogBuilder dialogBuilder) {
        IHostStyleUIDepend iHostStyleUIDepend = C1544500qBZ.LJ;
        if (iHostStyleUIDepend != null && iHostStyleUIDepend.showDialog(dialogBuilder) != null) {
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(dialogBuilder.getContext()).setTitle(dialogBuilder.getTitle()).setMessage(dialogBuilder.getMessage()).setPositiveButton(dialogBuilder.getPositiveBtnText(), dialogBuilder.getPositiveClickListener()).setNegativeButton(dialogBuilder.getNegativeBtnText(), dialogBuilder.getNegativeClickListener()).setOnCancelListener(dialogBuilder.getCancelListener())), "AlertDialog.Builder(dial…)\n                .show()");
    }

    public static void LJFF(Context context, int i) {
        String string = context.getString(i);
        Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(messageResId)");
        LJ(context, string, 0);
    }

    public static void LIZJ(View view, int i) {
        if (view == null || view.getVisibility() == i) {
            return;
        }
        if (i == 0 && view.getAlpha() < FloatCompanionObject.INSTANCE.getMIN_VALUE()) {
            view.setAlpha(1.0f);
        }
        view.setVisibility(i);
    }

    public static void LJ(Context context, String str, int i) {
        IHostStyleUIDepend iHostStyleUIDepend = C1544500qBZ.LJ;
        if (iHostStyleUIDepend != null && iHostStyleUIDepend.showToast(context, str) != null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, i));
    }
}
