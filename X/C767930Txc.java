package X;

import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767930Txc {
    public final boolean LIZ;
    public final List<AbsUnifyEditorFunctionalItem> LIZIZ;
    public final JediPairEvent<AbsUnifyEditorFunctionalItem, Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C767930Txc)) {
            return false;
        }
        C767930Txc c767930Txc = (C767930Txc) obj;
        return this.LIZ == c767930Txc.LIZ && Intrinsics.areEqual(this.LIZIZ, c767930Txc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c767930Txc.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        JediPairEvent<AbsUnifyEditorFunctionalItem, Integer> jediPairEvent = this.LIZJ;
        return iHashCode + (jediPairEvent == null ? 0 : jediPairEvent.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyEditorSidebarState(visibility=");
        sb.append(this.LIZ);
        sb.append(", currentShowingItems=");
        sb.append(this.LIZIZ);
        sb.append(", refreshItem=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C767930Txc(boolean z, List<? extends AbsUnifyEditorFunctionalItem> currentShowingItems, JediPairEvent<AbsUnifyEditorFunctionalItem, Integer> jediPairEvent) {
        Intrinsics.checkNotNullParameter(currentShowingItems, "currentShowingItems");
        this.LIZ = z;
        this.LIZIZ = currentShowingItems;
        this.LIZJ = jediPairEvent;
    }

    public static C767930Txc LIZ(C767930Txc c767930Txc, boolean z, List currentShowingItems, JediPairEvent jediPairEvent, int i) {
        if ((i & 1) != 0) {
            z = c767930Txc.LIZ;
        }
        if ((i & 2) != 0) {
            currentShowingItems = c767930Txc.LIZIZ;
        }
        if ((i & 4) != 0) {
            jediPairEvent = c767930Txc.LIZJ;
        }
        c767930Txc.getClass();
        Intrinsics.checkNotNullParameter(currentShowingItems, "currentShowingItems");
        return new C767930Txc(z, currentShowingItems, jediPairEvent);
    }
}
