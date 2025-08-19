package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "PopViewContext.build()", imports = {""}))
/* renamed from: X.112I, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C112I {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;

    public C112I(Context context, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = context;
        this.LIZIZ = owner;
    }
}
