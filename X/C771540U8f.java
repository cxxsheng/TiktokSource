package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.gamora.editor.effectsticker.RetryFetchPanelName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U8f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771540U8f {
    public final List<String> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final C0UAQ LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C771540U8f)) {
            return false;
        }
        C771540U8f c771540U8f = (C771540U8f) obj;
        return Intrinsics.areEqual(this.LIZ, c771540U8f.LIZ) && this.LIZIZ == c771540U8f.LIZIZ && Intrinsics.areEqual(this.LIZJ, c771540U8f.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c771540U8f.LIZLLL) && this.LJ == c771540U8f.LJ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C0UAQ c0uaq = this.LIZLLL;
        return ((iHashCode2 + (c0uaq != null ? c0uaq.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryFetchConfig(paths=");
        sb.append(this.LIZ);
        sb.append(", needExtractFrame=");
        sb.append(this.LIZIZ);
        sb.append(", fetchPanelName=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(", needTemplate=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C771540U8f() {
        this(null, true, RetryFetchPanelName.SLIDE_BAR_MIX_SORT.getValue(), null, true);
    }

    public C771540U8f(List<String> list, boolean z, String str, C0UAQ c0uaq, boolean z2) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = c0uaq;
        this.LJ = z2;
    }
}
