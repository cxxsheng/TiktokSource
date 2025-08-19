package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0acO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946090acO extends C946100acP {
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C946090acO(int i, boolean z, String text, int i2, int i3, int i4, int i5) {
        super(i);
        text = (i5 & 2) != 0 ? "" : text;
        i2 = (i5 & 4) != 0 ? UtilityKotlinExtentionsKt.LJIIJ(36) : i2;
        i3 = (i5 & 8) != 0 ? -1 : i3;
        i4 = (i5 & 16) != 0 ? -1 : i4;
        z = (i5 & 32) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZIZ = text;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = z;
    }
}
