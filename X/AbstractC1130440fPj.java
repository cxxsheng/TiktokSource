package X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1130440fPj implements InterfaceC1133400fUV {
    public final ViewGroup a;
    public final InterfaceC1136760fZv b;

    public abstract View LIZLLL(ViewGroup viewGroup);

    public AbstractC1130440fPj(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        this.a = pendant;
        this.b = bContext;
    }
}
