package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.056O, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C056O {
    public final String LIZ;
    public final View.OnClickListener LIZIZ;

    public C056O(ACListenerS40S0100000_2 onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.LIZ = "";
        this.LIZ = "扫描";
        this.LIZIZ = onItemClickListener;
    }
}
