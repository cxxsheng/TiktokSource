package X;

import com.bytedance.android.anya.internal.MVIBindingImpl;
import com.bytedance.android.live.broadcastgame.openplatform.interacttools.DraggableComponentDataStore;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459510nyU {
    public final AbstractC1642780sk5 LIZ;
    public final DraggableComponentDataStore LIZIZ;
    public final C1642770sk4 LIZJ;
    public final InterfaceC1459600nyd LIZLLL;
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1459510nyU)) {
            return false;
        }
        C1459510nyU c1459510nyU = (C1459510nyU) obj;
        return Intrinsics.areEqual(this.LIZ, c1459510nyU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1459510nyU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1459510nyU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1459510nyU.LIZLLL) && Intrinsics.areEqual(this.LJ, c1459510nyU.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC1459600nyd interfaceC1459600nyd = this.LIZLLL;
        int iHashCode2 = (iHashCode + (interfaceC1459600nyd == null ? 0 : interfaceC1459600nyd.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraggableCard(draggableView=");
        sb.append(this.LIZ);
        sb.append(", dataStore=");
        sb.append(this.LIZIZ);
        sb.append(", facade=");
        sb.append(this.LIZJ);
        sb.append(", binding=");
        sb.append(this.LIZLLL);
        sb.append(", startId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1459510nyU(AbstractC1642780sk5 draggableView, DraggableComponentDataStore dataStore, C1642770sk4 facade, MVIBindingImpl mVIBindingImpl) {
        Intrinsics.checkNotNullParameter(draggableView, "draggableView");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(facade, "facade");
        this.LIZ = draggableView;
        this.LIZIZ = dataStore;
        this.LIZJ = facade;
        this.LIZLLL = mVIBindingImpl;
        this.LJ = null;
    }
}
