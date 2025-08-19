package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05F3, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05F3 {
    public static final ViewOnClickListenerC1274604s1 LIZ(long j, Function1<? super View, Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new ViewOnClickListenerC1274604s1(onClick, j);
    }
}
