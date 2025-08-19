package X;

import android.content.Context;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578470r4M {
    public final IBaseLiveMessage LIZ;
    public Context LIZIZ;
    public final InterfaceC1578460r4L LIZJ;
    public AbstractC1586930rI0 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1578470r4M)) {
            return false;
        }
        C1578470r4M c1578470r4M = (C1578470r4M) obj;
        return Intrinsics.areEqual(this.LIZ, c1578470r4M.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1578470r4M.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1578470r4M.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC1578460r4L interfaceC1578460r4L = this.LIZJ;
        return iHashCode + (interfaceC1578460r4L == null ? 0 : interfaceC1578460r4L.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPSOperatePanelEvent(clickMessage=");
        sb.append(this.LIZ);
        sb.append(", context=");
        sb.append(this.LIZIZ);
        sb.append(", callback=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1578470r4M(IBaseLiveMessage clickMessage, Context context, InterfaceC1578460r4L interfaceC1578460r4L) {
        Intrinsics.checkNotNullParameter(clickMessage, "clickMessage");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = clickMessage;
        this.LIZIZ = context;
        this.LIZJ = interfaceC1578460r4L;
        ALogger.d("PSOperatePanel", "create an OpenPSOperatePanelEvent");
    }
}
