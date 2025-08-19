package X;

import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SPS, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SPS {
    public final Function2<FrameLayout, C730180Sdp, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0SPS(Function2<? super FrameLayout, ? super C730180Sdp, Unit> onUIInitFinish) {
        Intrinsics.checkNotNullParameter(onUIInitFinish, "onUIInitFinish");
        this.LIZ = onUIInitFinish;
    }
}
