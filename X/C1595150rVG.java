package X;

import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rVG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1595150rVG<T> {
    public final PinType LIZ;
    public final T LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;

    public /* synthetic */ C1595150rVG(PinType pinType, Object obj, long j) {
        this(pinType, obj, j, String.valueOf(j));
    }

    public C1595150rVG(PinType pinType, T data, long j, String str) {
        Intrinsics.checkNotNullParameter(pinType, "pinType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = pinType;
        this.LIZIZ = data;
        this.LIZJ = j;
        this.LIZLLL = str;
    }
}
