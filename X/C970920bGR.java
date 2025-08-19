package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bGR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970920bGR {
    public final Function2<String, byte[], Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C970920bGR(Function2<? super String, ? super byte[], Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }
}
