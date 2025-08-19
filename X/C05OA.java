package X;

import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.05OA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05OA implements IRequestListener<Boolean> {
    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) {
        IMLog.i("batchAdd Failed");
        DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f113fe5);
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Boolean bool) {
        IMLog.i("batchAdd Success");
        DuxToast.showText(C1740710vI2.LIZJ(), R.string.__res_0x7f113fe9);
    }
}
