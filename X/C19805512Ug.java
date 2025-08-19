package X;

import Y.ADListenerS720S0100000_39;
import android.content.Context;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.toast.ToastDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19805512Ug implements InterfaceC1237080iBj {
    public Function1<? super String, Unit> LIZ;
    public PopupToast LIZIZ;
    public final /* synthetic */ Context LIZJ;

    @Override // X.InterfaceC1237080iBj
    public final void LIZIZ(Function0<Unit> function0) {
    }

    @Override // X.InterfaceC1237080iBj
    public final int type() {
        return 2;
    }

    @Override // X.InterfaceC1237080iBj
    public final void dismiss() {
        PopupToast popupToast = this.LIZIZ;
        if (popupToast != null) {
            popupToast.dismiss();
        }
    }

    public C19805512Ug(Context context) {
        this.LIZJ = context;
    }

    @Override // X.InterfaceC1237080iBj
    public final void setDismissListener(Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
    }

    @Override // X.InterfaceC1237080iBj
    public final void show(Map params) {
        ToastDialog toastDialog;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show() called with: params = ");
        sb.append(params);
        StringBuilderCache.release(sb);
        PopupToast popupToast = this.LIZIZ;
        if (popupToast != null) {
            Window window = popupToast.LIZLLL.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
            }
            Window window2 = popupToast.LIZLLL.getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 16);
            }
            Window window3 = popupToast.LIZLLL.getWindow();
            if (window3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 32);
            }
        }
        PopupToast popupToast2 = this.LIZIZ;
        if (popupToast2 != null && (toastDialog = popupToast2.LIZLLL) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(toastDialog, new ADListenerS720S0100000_39(this, 3));
        }
        Context context = this.LIZJ;
        this.LIZIZ = DuxToast.showDoubleBallLoadingToast(context, context.getString(R.string.__res_0x7f118520));
    }
}
