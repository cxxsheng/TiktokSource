package X;

import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WXG, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0WXG {
    public final C993480bqp a;
    public final AbsElement<?> b;
    public final String c;

    public abstract void LIZIZ();

    public String LIZ() {
        return this.c;
    }

    public C0WXG(C993480bqp params, AbsElement<?> absElement) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = absElement;
        this.c = "none";
    }
}
