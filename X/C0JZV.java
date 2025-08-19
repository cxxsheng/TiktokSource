package X;

import android.app.Activity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JZV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0JZV extends C0JZT {
    public final InterfaceC1094210eTI LIZ;

    public C0JZV(Activity activity, InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ = channel;
        new WeakReference(activity);
    }
}
