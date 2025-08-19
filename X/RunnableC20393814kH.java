package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import java.util.List;

/* renamed from: X.14kH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class RunnableC20393814kH implements Runnable {
    public final /* synthetic */ IRequestListener a;
    public final /* synthetic */ List b;

    public /* synthetic */ RunnableC20393814kH(List list, IRequestListener iRequestListener) {
        this.a = iRequestListener;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onSuccess(this.b);
    }
}
