package X;

import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291400BNn {
    public final TuningButtonType LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;
    public float LJ;
    public final int LJFF;

    public C291400BNn(TuningButtonType type, String title, boolean z, boolean z2, float f, int i) {
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? true : z2;
        f = (i & 16) != 0 ? 1.0f : f;
        int i2 = (i & 32) != 0 ? 1 : 0;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = type;
        this.LIZIZ = title;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = f;
        this.LJFF = i2;
    }
}
