package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E31, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0E31 {
    public final Context a;
    public final C361570Dzk b;
    public C362460E2v c;
    public C0E34 d;

    public final Object LIZIZ(Object obj, String str) {
        return this.b.LIZ(str, obj);
    }

    public C0E31(Context context, C361570Dzk config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = context;
        this.b = config;
    }
}
