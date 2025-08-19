package X;

import android.view.View;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.State;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333060Cur {
    public final View LIZ;
    public final IECLiveHybridComponent LIZIZ;
    public final String LIZJ;
    public final State LIZLLL;
    public boolean LJ = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C333060Cur)) {
            return false;
        }
        C333060Cur c333060Cur = (C333060Cur) obj;
        return Intrinsics.areEqual(this.LIZ, c333060Cur.LIZ) && Intrinsics.areEqual(this.LIZIZ, c333060Cur.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c333060Cur.LIZJ) && this.LIZLLL == c333060Cur.LIZLLL && this.LJ == c333060Cur.LJ;
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        IECLiveHybridComponent iECLiveHybridComponent = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iECLiveHybridComponent == null ? 0 : iECLiveHybridComponent.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        State state = this.LIZLLL;
        return ((iHashCode3 + (state != null ? state.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxComponent(lynxView=");
        sb.append(this.LIZ);
        sb.append(", component=");
        sb.append(this.LIZIZ);
        sb.append(", lynxId=");
        sb.append(this.LIZJ);
        sb.append(", state=");
        sb.append(this.LIZLLL);
        sb.append(", lastVisibleStatue=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C333060Cur(View view, IECLiveHybridComponent iECLiveHybridComponent, String str, State state) {
        this.LIZ = view;
        this.LIZIZ = iECLiveHybridComponent;
        this.LIZJ = str;
        this.LIZLLL = state;
    }
}
