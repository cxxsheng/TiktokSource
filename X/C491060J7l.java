package X;

import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;

/* renamed from: X.0J7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C491060J7l implements InterfaceC491170J7w {
    public final /* synthetic */ InnerService.ICallbackResult LIZ;

    public C491060J7l(InnerService.ICallbackResult iCallbackResult) {
        this.LIZ = iCallbackResult;
    }

    public final void LIZ(boolean z) {
        if (z) {
            this.LIZ.onSuccess(null);
        } else {
            this.LIZ.onFail(1002, "invalid webview id");
        }
    }
}
