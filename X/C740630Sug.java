package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740630Sug {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public List<Effect> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C740630Sug)) {
            return false;
        }
        C740630Sug c740630Sug = (C740630Sug) obj;
        return Intrinsics.areEqual(this.LIZ, c740630Sug.LIZ) && Intrinsics.areEqual(this.LIZIZ, c740630Sug.LIZIZ) && this.LIZJ == c740630Sug.LIZJ && Intrinsics.areEqual(this.LIZLLL, c740630Sug.LIZLLL) && Intrinsics.areEqual(this.LJ, c740630Sug.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        List<Effect> list = this.LJ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextTemplateTab(tabName=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append(", key=");
        sb.append(this.LIZLLL);
        sb.append(", effectList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C740630Sug(int i, String tabName, String tabId, String key) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = tabName;
        this.LIZIZ = tabId;
        this.LIZJ = i;
        this.LIZLLL = key;
        this.LJ = null;
    }
}
