package X;

import com.bytedance.android.xr.xrsdk_api.base.user.IXrUserQueryCallback;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1817840xIR implements IXrUserQueryCallback {
    public final WeakReference<InterfaceC1818620xJh> LIZ;

    public AbstractC1817840xIR(InterfaceC1818620xJh callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = new WeakReference<>(callback);
    }
}
