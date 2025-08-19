package X;

import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19662611pd {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final ViewGroup.LayoutParams LIZLLL;
    public final ViewGroup.LayoutParams LJ;

    public /* synthetic */ C19662611pd(int i, boolean z, ViewGroup.LayoutParams layoutParams, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) == 0 ? 80 : 0, (i2 & 4) != 0 ? true : z, null, layoutParams);
    }

    public C19662611pd(int i, int i2, boolean z, ViewGroup.LayoutParams layoutParams, ViewGroup.LayoutParams bottomContainerParams) {
        Intrinsics.checkNotNullParameter(bottomContainerParams, "bottomContainerParams");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = layoutParams;
        this.LJ = bottomContainerParams;
    }
}
