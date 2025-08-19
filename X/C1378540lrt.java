package X;

import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lrt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378540lrt {
    public final JediUnitEvent LIZ;
    public final boolean LIZIZ;
    public final JediUnitEvent LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1378540lrt)) {
            return false;
        }
        C1378540lrt c1378540lrt = (C1378540lrt) obj;
        return Intrinsics.areEqual(this.LIZ, c1378540lrt.LIZ) && this.LIZIZ == c1378540lrt.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1378540lrt.LIZJ);
    }

    public final int hashCode() {
        JediUnitEvent jediUnitEvent = this.LIZ;
        int iHashCode = (((jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        JediUnitEvent jediUnitEvent2 = this.LIZJ;
        return iHashCode + (jediUnitEvent2 != null ? jediUnitEvent2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniCutSameShowState(backPressed=");
        sb.append(this.LIZ);
        sb.append(", cutSamePanelShow=");
        sb.append(this.LIZIZ);
        sb.append(", saveData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1378540lrt(JediUnitEvent jediUnitEvent, boolean z, JediUnitEvent jediUnitEvent2) {
        this.LIZ = jediUnitEvent;
        this.LIZIZ = z;
        this.LIZJ = jediUnitEvent2;
    }
}
