package X;

import com.bytedance.android.xferrari.network.INetworkCallBack;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0xGI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1816510xGI<T> implements INetworkCallBack<T> {
    public final boolean LIZ;

    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
    public void onSuccess(T t2, List<? extends XQNameValuePair> list) {
    }

    public AbstractC1816510xGI(boolean z) {
        this.LIZ = z;
    }

    @Override // com.bytedance.android.xferrari.network.INetworkCallBack
    public void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
        int i;
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        if ((!StringsKt__StringsKt.isBlank(errorData.LIZJ)) && XQContextImpl.LJIIIIZZ().isAppForeground() && this.LIZ && (i = errorData.LIZ) >= 9000) {
            if (i > 9999) {
                if (i >= 16000) {
                    if (i > 16005) {
                        return;
                    }
                } else if (i < 13000 || i > 13999) {
                    return;
                }
            }
            XrToast xrToast = XrToast.a;
            String str = errorData.LIZJ;
            ToastType toastType = ToastType.TYPE_NORMAL;
            xrToast.getClass();
            XrToast.LIZJ(null, str, toastType, null);
        }
    }
}
