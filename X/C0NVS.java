package X;

import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NVS, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NVS implements IECJsEventSubscriber {
    public final String LIZ;

    public C0NVS(String registerName) {
        Intrinsics.checkNotNullParameter(registerName, "registerName");
        this.LIZ = registerName;
    }
}
