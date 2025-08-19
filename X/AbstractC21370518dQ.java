package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18dQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21370518dQ {
    public final Context LIZ;
    public final InterfaceC21373018dp LIZIZ;
    public final C21355518b0 LIZJ;
    public final InterfaceC21372918do LIZLLL;

    public AbstractC21370518dQ(Context context, InterfaceC21373018dp clickArea, C21355518b0 sensitivityInfo, InterfaceC21372918do callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(sensitivityInfo, "sensitivityInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = clickArea;
        this.LIZJ = sensitivityInfo;
        this.LIZLLL = callback;
    }
}
