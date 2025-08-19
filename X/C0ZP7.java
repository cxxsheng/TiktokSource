package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZP7, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZP7 {
    public C0ZPO LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public Rect LJFF;
    public boolean LJI;

    public C0ZP7() {
        this(NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZP7) {
            return CheckNpe.checkEqual(((C0ZP7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RenderViewInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0ZP7(int i) {
        C0ZPO videoAreaInfo;
        boolean z;
        if ((i & 1) != 0) {
            videoAreaInfo = new C0ZPO(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            videoAreaInfo = null;
        }
        Rect margin = (i & 32) != 0 ? new Rect() : null;
        if ((i & 64) != 0) {
            z = true;
        } else {
            z = false;
        }
        Intrinsics.checkNotNullParameter(videoAreaInfo, "videoAreaInfo");
        Intrinsics.checkNotNullParameter(margin, "margin");
        this.LIZ = videoAreaInfo;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = margin;
        this.LJI = z;
    }
}
