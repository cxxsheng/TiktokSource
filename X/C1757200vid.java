package X;

import com.bytedance.android.xr.xrsdk_api.base.user.IXrUserActiveCallback;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757200vid implements InterfaceC1760750voM<Map<String, ? extends Long>> {
    public final /* synthetic */ IXrUserActiveCallback LIZ;

    public C1757200vid(IXrUserActiveCallback iXrUserActiveCallback) {
        this.LIZ = iXrUserActiveCallback;
    }

    @Override // X.InterfaceC1760750voM
    public final void onError(Throwable th) {
        this.LIZ.LIZ(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1760750voM
    public final void onResult(Map<String, ? extends Long> map) {
        Map<String, ? extends Long> result = map;
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.LIZIZ(result);
    }
}
