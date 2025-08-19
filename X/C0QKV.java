package X;

import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QKV, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QKV<T extends Widget> {
    public final String LIZ;
    public final Class<T> LIZIZ;

    public C0QKV(String name, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = name;
        this.LIZIZ = clazz;
    }
}
