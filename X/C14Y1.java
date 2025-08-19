package X;

import com.bytedance.android.live.initialize.scheduler.WTOSchedulerNotify;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Y1, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14Y1<T> implements C14YA {
    public final Function1<T, Unit> LIZ;
    public final WeakReference<T> LIZIZ;

    public C14Y1(WTOSchedulerNotify wTOSchedulerNotify, Function1 onDispose) {
        Intrinsics.checkNotNullParameter(onDispose, "onDispose");
        this.LIZ = onDispose;
        this.LIZIZ = new WeakReference<>(wTOSchedulerNotify);
    }
}
