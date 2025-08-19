package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.xr.fusion.feedshare.XrBaseFeedShareEventCallback;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x9Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812340x9Z {
    public final WeakReference<Fragment> LIZ;
    public final XrBaseFeedShareEventCallback.PendingOperation LIZIZ;

    public C1812340x9Z(WeakReference<Fragment> fragmentRef, XrBaseFeedShareEventCallback.PendingOperation operation) {
        Intrinsics.checkNotNullParameter(fragmentRef, "fragmentRef");
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.LIZ = fragmentRef;
        this.LIZIZ = operation;
    }
}
