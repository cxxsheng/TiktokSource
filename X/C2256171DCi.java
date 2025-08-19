package X;

import Y.ADListenerS727S0100000_48;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DCi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256171DCi implements InterfaceC1237090iBk {
    public Boolean LIZ = Boolean.FALSE;
    public String LIZIZ;
    public Function1<? super String, Unit> LIZJ;
    public Function1<? super Boolean, Unit> LIZLLL;
    public Function0<Unit> LJ;
    public final String LJFF;
    public DuxAlertDialog LJI;
    public final /* synthetic */ Context LJII;

    @Override // X.InterfaceC1237080iBj
    public final int type() {
        return 3;
    }

    @Override // X.InterfaceC1237080iBj
    public final void dismiss() {
        DuxAlertDialog duxAlertDialog = this.LJI;
        if (duxAlertDialog != null) {
            duxAlertDialog.dismiss();
        }
    }

    @Override // X.InterfaceC1237090iBk
    public final void LIZ(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = listener;
    }

    @Override // X.InterfaceC1237080iBj
    public final void LIZIZ(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ = listener;
    }

    @Override // X.InterfaceC1237080iBj
    public final void setDismissListener(Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
    public C2256171DCi(Context context) {
        this.LJII = context;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = context.getString(R.string.__res_0x7f118519);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            String string = context.getString(R.string.__res_0x7f118518);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ?? r1 = String.format(string, Arrays.copyOf(new Object[]{AppContextManager.INSTANCE.getAppName()}, 1));
            Intrinsics.checkNotNullExpressionValue(r1, "format(...)");
            callResult.value = r1;
        }
        T t2 = callScope.getCallResult().value;
        Intrinsics.checkNotNullExpressionValue(t2, "call(...)");
        this.LJFF = (String) t2;
    }

    @Override // X.InterfaceC1237080iBj
    public final void show(Map params) {
        String string;
        String str;
        String string2;
        String string3;
        String string4;
        String string5;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show() called with: params = ");
        sb.append(params);
        StringBuilderCache.release(sb);
        DuxAlertDialog duxAlertDialog = this.LJI;
        if (duxAlertDialog != null && duxAlertDialog.isShowing()) {
            dismiss();
        }
        if (Intrinsics.areEqual(params.get("ui_style"), "search")) {
            Context context = this.LJII;
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
            Object obj = params.get("ui_title");
            if (!(obj instanceof String) || (string2 = (String) obj) == null) {
                string2 = context.getString(R.string.__res_0x7f11851d);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            duxAlertDialogBuilder.title(string2);
            Object obj2 = params.get("ui_body");
            if (!(obj2 instanceof String) || (string3 = (String) obj2) == null) {
                string3 = context.getString(R.string.__res_0x7f118518);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            }
            duxAlertDialogBuilder.message(string3);
            Object obj3 = params.get("ui_negative_btn");
            if (!(obj3 instanceof String) || (string4 = (String) obj3) == null) {
                string4 = context.getString(R.string.__res_0x7f11851f);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            }
            duxAlertDialogBuilder.negativeButton(string4, new ALambdaS984S0100000_48(this, 4));
            Object obj4 = params.get("ui_positive_btn");
            if (!(obj4 instanceof String) || (string5 = (String) obj4) == null) {
                string5 = context.getString(R.string.__res_0x7f11851e);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            }
            duxAlertDialogBuilder.positiveButton(string5, new ALambdaS984S0100000_48(this, 5));
            duxAlertDialogBuilder.onCancel(new DialogInterface.OnCancelListener() { // from class: X.1DCk
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C2256171DCi c2256171DCi = this.a;
                    c2256171DCi.LIZ = Boolean.FALSE;
                    if (!Intrinsics.areEqual(c2256171DCi.LIZIZ, "back")) {
                        this.a.LIZIZ = "mask";
                    }
                }
            });
            DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.1DCm
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    C2256171DCi c2256171DCi = this.a;
                    c2256171DCi.LIZIZ = null;
                    Function0<Unit> function0 = c2256171DCi.LJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            };
            duxAlertDialogBuilder.getClass();
            duxAlertDialogBuilder.LIZIZ = onShowListener;
            duxAlertDialogBuilder.onDismiss(new ADListenerS727S0100000_48(this, 2));
            duxAlertDialogBuilder.cancelable(true);
            this.LJI = duxAlertDialogBuilder.build();
        } else {
            Context context2 = this.LJII;
            DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(context2);
            Object obj5 = params.get("ui_title");
            if (!(obj5 instanceof String) || (string = (String) obj5) == null) {
                string = context2.getString(R.string.__res_0x7f11851d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            duxAlertDialogBuilder2.title(string);
            Object obj6 = params.get("ui_body");
            if (!(obj6 instanceof String) || (str = (String) obj6) == null) {
                str = this.LJFF;
            }
            duxAlertDialogBuilder2.message(str);
            duxAlertDialogBuilder2.LJIIIIZZ(R.string.__res_0x7f118517, new ALambdaS984S0100000_48(this, 2));
            duxAlertDialogBuilder2.LJIILIIL(R.string.__res_0x7f11851c, new ALambdaS984S0100000_48(this, 3));
            duxAlertDialogBuilder2.onCancel(new DialogInterface.OnCancelListener() { // from class: X.1DCj
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C2256171DCi c2256171DCi = this.a;
                    c2256171DCi.LIZ = Boolean.FALSE;
                    if (!Intrinsics.areEqual(c2256171DCi.LIZIZ, "back")) {
                        this.a.LIZIZ = "mask";
                    }
                }
            });
            DialogInterface.OnShowListener onShowListener2 = new DialogInterface.OnShowListener() { // from class: X.1DCl
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    C2256171DCi c2256171DCi = this.a;
                    c2256171DCi.LIZIZ = null;
                    Function0<Unit> function0 = c2256171DCi.LJ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            };
            duxAlertDialogBuilder2.getClass();
            duxAlertDialogBuilder2.LIZIZ = onShowListener2;
            duxAlertDialogBuilder2.onDismiss(new ADListenerS727S0100000_48(this, 1));
            duxAlertDialogBuilder2.cancelable(true);
            this.LJI = duxAlertDialogBuilder2.build();
        }
        DuxAlertDialog duxAlertDialog2 = this.LJI;
        if (duxAlertDialog2 != null) {
            duxAlertDialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.1DCn
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    this.a.LIZIZ = "back";
                    return false;
                }
            });
        }
        DuxAlertDialog duxAlertDialog3 = this.LJI;
        if (duxAlertDialog3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(duxAlertDialog3);
        }
    }
}
