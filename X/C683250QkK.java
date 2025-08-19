package X;

import androidx.collection.RenamedArrayMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683250QkK {
    public static final /* synthetic */ int LIZIZ = 0;
    public final RenamedArrayMap<String, Boolean> LIZ = new RenamedArrayMap<>();

    public final void LIZ(long j, String eventName, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (z && Intrinsics.areEqual(this.LIZ.get(eventName), Boolean.TRUE)) {
            return;
        }
        this.LIZ.put(eventName, Boolean.TRUE);
        C679850Qeq.LIZ(j, eventName);
    }
}
