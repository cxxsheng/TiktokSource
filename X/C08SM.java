package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import io.reactivex.functions.Consumer;

/* renamed from: X.08SM, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08SM<T> implements Consumer {
    public static final C08SM<T> a = new C08SM<>();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        ApiServerException apiServerException;
        String errorMsg;
        ApiServerException apiServerException2;
        Throwable th = (Throwable) obj;
        boolean z = th instanceof ApiServerException;
        String strLJIILJJIL = null;
        if (z && (apiServerException = (ApiServerException) th) != null && (errorMsg = apiServerException.getErrorMsg()) != null && errorMsg.length() != 0) {
            if (z && (apiServerException2 = (ApiServerException) th) != null) {
                strLJIILJJIL = apiServerException2.getErrorMsg();
            }
        } else {
            strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f);
        }
        DmtToast.makeNeutralToast(UiExtKt.LJI(), strLJIILJJIL).show();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
    }
}
