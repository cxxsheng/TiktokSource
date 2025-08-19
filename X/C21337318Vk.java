package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21337318Vk {
    public final boolean LIZ;
    public final String LIZIZ;

    public C21337318Vk() {
        this(false, (String) null, 7);
    }

    public /* synthetic */ C21337318Vk(boolean z, String str, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "UnKnown" : str, (C18VI) null);
    }

    public C21337318Vk(boolean z, String splashType, C18VI c18vi) {
        Intrinsics.checkNotNullParameter(splashType, "splashType");
        this.LIZ = z;
        this.LIZIZ = splashType;
    }
}
