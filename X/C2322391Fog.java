package X;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322391Fog {
    public final String LIZ;
    public final AtomicInteger LIZIZ;

    public C2322391Fog(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = roomId;
        this.LIZIZ = new AtomicInteger(1);
    }
}
