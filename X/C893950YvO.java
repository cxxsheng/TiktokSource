package X;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893950YvO {
    public final AnnieXLynxView LIZ;
    public final AnnieXLynxModel LIZIZ;
    public IAnnieXLifeCycle LIZJ;
    public final C893570Yum LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C893950YvO)) {
            return false;
        }
        C893950YvO c893950YvO = (C893950YvO) obj;
        return Intrinsics.areEqual(this.LIZ, c893950YvO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c893950YvO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c893950YvO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c893950YvO.LIZLLL) && this.LJ == c893950YvO.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        IAnnieXLifeCycle iAnnieXLifeCycle = this.LIZJ;
        return ((((iHashCode + (iAnnieXLifeCycle == null ? 0 : iAnnieXLifeCycle.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderLoaderData(annieXLynxView=");
        sb.append(this.LIZ);
        sb.append(", annieXLynxModel=");
        sb.append(this.LIZIZ);
        sb.append(", lifecycleObserver=");
        sb.append(this.LIZJ);
        sb.append(", config=");
        sb.append(this.LIZLLL);
        sb.append(", isFromPreload=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C893950YvO(AnnieXLynxView annieXLynxView, AnnieXLynxModel annieXLynxModel, IAnnieXLifeCycle iAnnieXLifeCycle, C893570Yum config, boolean z) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "annieXLynxView");
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = annieXLynxView;
        this.LIZIZ = annieXLynxModel;
        this.LIZJ = iAnnieXLifeCycle;
        this.LIZLLL = config;
        this.LJ = z;
    }
}
