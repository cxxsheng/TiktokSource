package X;

import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706030Rfy {
    public final JediUnitEvent LIZ;
    public final MutableLiveData<Triple<Integer, Integer, Intent>> LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C706030Rfy)) {
            return false;
        }
        C706030Rfy c706030Rfy = (C706030Rfy) obj;
        return Intrinsics.areEqual(this.LIZ, c706030Rfy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c706030Rfy.LIZIZ) && this.LIZJ == c706030Rfy.LIZJ;
    }

    public final int hashCode() {
        JediUnitEvent jediUnitEvent = this.LIZ;
        return ((((jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicPanelState(cleanSelectedMusic=");
        sb.append(this.LIZ);
        sb.append(", onActivityResult=");
        sb.append(this.LIZIZ);
        sb.append(", needHideImport=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C706030Rfy(JediUnitEvent jediUnitEvent, MutableLiveData<Triple<Integer, Integer, Intent>> onActivityResult, boolean z) {
        Intrinsics.checkNotNullParameter(onActivityResult, "onActivityResult");
        this.LIZ = jediUnitEvent;
        this.LIZIZ = onActivityResult;
        this.LIZJ = z;
    }
}
