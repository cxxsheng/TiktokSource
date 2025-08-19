package X;

import com.bytedance.android.anniex.base.container.IContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1535700pxN {
    public abstract IContainer LIZ();

    public void LIZIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        LIZ().loadSchema(schema, null);
    }
}
