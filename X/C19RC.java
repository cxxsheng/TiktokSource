package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19RC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19RC {
    public final boolean LIZ;

    public C19RC() {
        this(false, false, "prod", "prod");
    }

    public C19RC(boolean z, boolean z2, String boeLane, String ppeLane) {
        Intrinsics.checkNotNullParameter(boeLane, "boeLane");
        Intrinsics.checkNotNullParameter(ppeLane, "ppeLane");
        this.LIZ = z;
    }
}
