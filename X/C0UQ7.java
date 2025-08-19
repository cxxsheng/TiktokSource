package X;

import com.bytedance.android.livesdkapi.distribution.config.ShieldMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQ7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQ7 extends C0UQ1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public C0UQ7(int i) {
        boolean z;
        ShieldMode shieldMode;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            shieldMode = ShieldMode.NONE;
        } else {
            shieldMode = null;
        }
        Intrinsics.checkNotNullParameter(shieldMode, "shieldMode");
        super(z, shieldMode, null);
    }
}
