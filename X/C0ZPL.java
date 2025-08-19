package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPL, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPL {
    public final C0ZPM LIZ;
    public C0ZPM LIZIZ;
    public final C0ZP7 LIZJ;
    public final C0ZP7 LIZLLL;
    public boolean LJ;
    public Rect LJFF;
    public boolean LJI;

    public C0ZPL() {
        this(null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZPL)) {
            return false;
        }
        C0ZPL c0zpl = (C0ZPL) obj;
        return Intrinsics.areEqual(this.LIZ, c0zpl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0zpl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0zpl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0zpl.LIZLLL) && this.LJ == c0zpl.LJ && Intrinsics.areEqual(this.LJFF, c0zpl.LJFF) && this.LJI == c0zpl.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Rect rect = this.LJFF;
        return ((iHashCode + (rect == null ? 0 : rect.hashCode())) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerGameExtraRenderInfo(initSeiInfo=");
        sb.append(this.LIZ);
        sb.append(", curSeiInfo=");
        sb.append(this.LIZIZ);
        sb.append(", mainViewInfo=");
        sb.append(this.LIZJ);
        sb.append(", extraViewInfo=");
        sb.append(this.LIZLLL);
        sb.append(", landStyle=");
        sb.append(this.LJ);
        sb.append(", cropRect=");
        sb.append(this.LJFF);
        sb.append(", extraEnable=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ZPL(C0ZPM initSeiInfo, int i) {
        C0ZPM curSeiInfo;
        C0ZP7 mainViewInfo;
        C0ZP7 extraViewInfo;
        initSeiInfo = (i & 1) != 0 ? new C0ZPM(0) : initSeiInfo;
        if ((i & 2) != 0) {
            curSeiInfo = initSeiInfo;
        } else {
            curSeiInfo = null;
        }
        if ((i & 4) != 0) {
            mainViewInfo = new C0ZP7(NitaOptAB.OPEN_ALL);
        } else {
            mainViewInfo = null;
        }
        if ((i & 8) != 0) {
            extraViewInfo = new C0ZP7(NitaOptAB.OPEN_ALL);
        } else {
            extraViewInfo = null;
        }
        Intrinsics.checkNotNullParameter(initSeiInfo, "initSeiInfo");
        Intrinsics.checkNotNullParameter(curSeiInfo, "curSeiInfo");
        Intrinsics.checkNotNullParameter(mainViewInfo, "mainViewInfo");
        Intrinsics.checkNotNullParameter(extraViewInfo, "extraViewInfo");
        this.LIZ = initSeiInfo;
        this.LIZIZ = curSeiInfo;
        this.LIZJ = mainViewInfo;
        this.LIZLLL = extraViewInfo;
        this.LJ = false;
        this.LJFF = null;
        this.LJI = false;
    }
}
