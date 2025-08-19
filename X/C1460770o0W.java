package X;

import com.bytedance.android.live.core.arch.mvvm.MutableProperty;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o0W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460770o0W {
    public final DataCenter LIZ;
    public final MutableProperty<Boolean> LIZIZ;
    public final C1464610o6i LIZJ;

    public C1460770o0W(DataCenter dataCenter, PropertyOwner isInteractive, C1464610o6i env) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(isInteractive, "isInteractive");
        Intrinsics.checkNotNullParameter(env, "env");
        this.LIZ = dataCenter;
        this.LIZIZ = isInteractive;
        this.LIZJ = env;
    }
}
