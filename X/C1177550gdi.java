package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177550gdi {
    public WeakReference<FragmentActivity> LIZ;
    public BackgroundInfo LIZIZ;
    public SearchBackgroundConfig LIZJ;
    public TabInfo LIZLLL;
    public Boolean LJ;

    public C1177550gdi() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1177550gdi)) {
            return false;
        }
        C1177550gdi c1177550gdi = (C1177550gdi) obj;
        return Intrinsics.areEqual(this.LIZ, c1177550gdi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1177550gdi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1177550gdi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1177550gdi.LIZLLL) && Intrinsics.areEqual(this.LJ, c1177550gdi.LJ);
    }

    public final int hashCode() {
        WeakReference<FragmentActivity> weakReference = this.LIZ;
        int iHashCode = (weakReference == null ? 0 : weakReference.hashCode()) * 31;
        BackgroundInfo backgroundInfo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (backgroundInfo == null ? 0 : backgroundInfo.hashCode())) * 31;
        SearchBackgroundConfig searchBackgroundConfig = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (searchBackgroundConfig == null ? 0 : searchBackgroundConfig.hashCode())) * 31;
        TabInfo tabInfo = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (tabInfo == null ? 0 : tabInfo.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BindParams(fragmentActivityRef=");
        sb.append(this.LIZ);
        sb.append(", backgroundInfo=");
        sb.append(this.LIZIZ);
        sb.append(", searchBackgroundConfig=");
        sb.append(this.LIZJ);
        sb.append(", tabInfo=");
        sb.append(this.LIZLLL);
        sb.append(", resetHeight=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1177550gdi(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public final void LIZ(FragmentActivity context, BackgroundInfo backgroundInfo, SearchBackgroundConfig searchBackgroundConfig, TabInfo tabInfo, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        this.LIZ = new WeakReference<>(context);
        this.LIZIZ = backgroundInfo;
        this.LIZJ = searchBackgroundConfig;
        this.LIZLLL = tabInfo;
        this.LJ = Boolean.valueOf(z);
    }
}
