package X;

import android.view.View;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Oy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1388905Oy {
    public BasicPanelHeader LIZ;
    public View LIZIZ;
    public boolean LIZJ;

    public C1388905Oy() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1388905Oy)) {
            return false;
        }
        C1388905Oy c1388905Oy = (C1388905Oy) obj;
        return Intrinsics.areEqual(this.LIZ, c1388905Oy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1388905Oy.LIZIZ) && this.LIZJ == c1388905Oy.LIZJ;
    }

    public final int hashCode() {
        BasicPanelHeader basicPanelHeader = this.LIZ;
        int iHashCode = (basicPanelHeader == null ? 0 : basicPanelHeader.hashCode()) * 31;
        View view = this.LIZIZ;
        return ((iHashCode + (view != null ? view.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Builder(header=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", floatHeader=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1388905Oy(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = false;
    }
}
