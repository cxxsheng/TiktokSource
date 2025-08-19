package X;

import com.bytedance.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3B, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I3B extends C0I39 {
    public final BaseAppWidgetAction LIZ;
    public AsyncContext _async_context;

    @Override // X.C0I39
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZ;
    }

    public C0I3B() {
        C0I3H action = C0I3H.LIZJ;
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
