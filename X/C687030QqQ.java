package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687030QqQ {
    public final UIEvent<Pair<CameraShootMode, Integer>> LIZ;
    public final UIEvent<Boolean> LIZIZ;
    public final UIEvent<Pair<InterfaceC687120QqZ, Boolean>> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C687030QqQ)) {
            return false;
        }
        C687030QqQ c687030QqQ = (C687030QqQ) obj;
        return Intrinsics.areEqual(this.LIZ, c687030QqQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c687030QqQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c687030QqQ.LIZJ);
    }

    public final int hashCode() {
        UIEvent<Pair<CameraShootMode, Integer>> uIEvent = this.LIZ;
        int iHashCode = (uIEvent == null ? 0 : uIEvent.hashCode()) * 31;
        UIEvent<Boolean> uIEvent2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Pair<InterfaceC687120QqZ, Boolean>> uIEvent3 = this.LIZJ;
        return iHashCode2 + (uIEvent3 != null ? uIEvent3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewQuickShootTopTabSceneStates(landingShootMode=");
        sb.append(this.LIZ);
        sb.append(", swipeToNearbyPositionActual=");
        sb.append(this.LIZIZ);
        sb.append(", asyncRegisterShootModeUIEvent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C687030QqQ() {
        this(null, null, null);
    }

    public C687030QqQ(UIEvent<Pair<CameraShootMode, Integer>> uIEvent, UIEvent<Boolean> uIEvent2, UIEvent<Pair<InterfaceC687120QqZ, Boolean>> uIEvent3) {
        this.LIZ = uIEvent;
        this.LIZIZ = uIEvent2;
        this.LIZJ = uIEvent3;
    }
}
