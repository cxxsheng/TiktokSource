package X;

import com.bytedance.android.livesdkapi.distribution.config.ShieldMode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQ1, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0UQ1 {
    public final boolean LIZ;
    public final ShieldMode LIZIZ;
    public final List<String> LIZJ;

    public C0UQ1() {
        this(true, ShieldMode.NONE, null);
    }

    public C0UQ1(boolean z, ShieldMode shieldMode, List<String> list) {
        Intrinsics.checkNotNullParameter(shieldMode, "shieldMode");
        this.LIZ = z;
        this.LIZIZ = shieldMode;
        this.LIZJ = list;
    }
}
