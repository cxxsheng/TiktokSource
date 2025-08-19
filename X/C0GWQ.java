package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rv.IPanel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GWQ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GWQ implements IPanel {
    public final List<Effect> LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GWQ)) {
            return false;
        }
        C0GWQ c0gwq = (C0GWQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0gwq.LIZ) && this.LIZIZ == c0gwq.LIZIZ;
    }

    public final int hashCode() {
        List<Effect> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreateEffectHistoryPanel(effects=");
        sb.append(this.LIZ);
        sb.append(", hasNext=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.rv.IPanel
    public final List<Effect> getEffects() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.rv.IPanel
    public final boolean getHasNext() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GWQ(List<? extends Effect> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
