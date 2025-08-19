package X;

import com.bytedance.android.live.room.api.panel.ActionType;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596670rXi {
    public static final /* synthetic */ int LJ = 0;
    public final PanelName LIZ;
    public final int LIZIZ;
    public final ActionType LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1596670rXi)) {
            return false;
        }
        C1596670rXi c1596670rXi = (C1596670rXi) obj;
        return this.LIZ == c1596670rXi.LIZ && this.LIZIZ == c1596670rXi.LIZIZ && this.LIZJ == c1596670rXi.LIZJ && this.LIZLLL == c1596670rXi.LIZLLL;
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelInfo(panelName=");
        sb.append(this.LIZ);
        sb.append(", unionId=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ.getType());
        sb.append(", panelHeight=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1596670rXi(PanelName panelName, int i, ActionType actionType, int i2) {
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LIZ = panelName;
        this.LIZIZ = i;
        this.LIZJ = actionType;
        this.LIZLLL = i2;
    }
}
