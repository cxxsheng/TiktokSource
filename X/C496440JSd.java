package X;

import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496440JSd implements InterfaceC841300Wsf {
    public final /* synthetic */ ResultCallback LIZ;

    @Override // X.InterfaceC841300Wsf
    public final void onSucceed() {
        this.LIZ.onSucceed();
    }

    public C496440JSd(ResultCallback resultCallback) {
        this.LIZ = resultCallback;
    }

    @Override // X.InterfaceC841300Wsf
    public final void onFailure(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.onFailed(msg);
    }
}
