package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.soloktv.fragment.PracticeSongFragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653390PdG {
    public final ViewGroup LIZ;
    public final Fragment LIZIZ;
    public final InterfaceC653090Pcm LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C653390PdG)) {
            return false;
        }
        C653390PdG c653390PdG = (C653390PdG) obj;
        return Intrinsics.areEqual(this.LIZ, c653390PdG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c653390PdG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c653390PdG.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC653090Pcm interfaceC653090Pcm = this.LIZJ;
        return iHashCode + (interfaceC653090Pcm == null ? 0 : interfaceC653090Pcm.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ControlUiParam(container=");
        sb.append(this.LIZ);
        sb.append(", fragment=");
        sb.append(this.LIZIZ);
        sb.append(", pageTranslator=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C653390PdG(ViewGroup container, PracticeSongFragment fragment, InterfaceC653090Pcm interfaceC653090Pcm) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = container;
        this.LIZIZ = fragment;
        this.LIZJ = interfaceC653090Pcm;
    }
}
