package X;

import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0xG9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1816420xG9<T> implements INetworkCallBack<T> {
    public final boolean LIZ;

    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
    public void onSuccess(T t2, List<? extends XQNameValuePair> list) {
    }

    public C1816420xG9(boolean z) {
        this.LIZ = z;
    }

    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
    public void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        if ((!StringsKt__StringsKt.isBlank(errorData.LIZJ)) && XQContextImpl.LJIIIIZZ().isAppForeground() && this.LIZ) {
            XrToast xrToast = XrToast.a;
            String str = errorData.LIZJ;
            ToastType toastType = ToastType.TYPE_NORMAL;
            xrToast.getClass();
            XrToast.LIZJ(null, str, toastType, null);
        }
    }
}
