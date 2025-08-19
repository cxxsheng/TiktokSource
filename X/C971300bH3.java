package X;

import com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bH3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971300bH3 {
    public final IUniversalBtnConfig LIZ;
    public final IUniversalBtnConfig LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C971300bH3)) {
            return false;
        }
        C971300bH3 c971300bH3 = (C971300bH3) obj;
        return Intrinsics.areEqual(this.LIZ, c971300bH3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c971300bH3.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        IUniversalBtnConfig iUniversalBtnConfig = this.LIZIZ;
        return iHashCode + (iUniversalBtnConfig == null ? 0 : iUniversalBtnConfig.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewBottomDetailDownloadViewPcStyle(supportStyle=");
        sb.append(this.LIZ);
        sb.append(", checkQualifiedPcStyle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C971300bH3(UniversalBtnConfig supportStyle, UniversalBtnConfig universalBtnConfig) {
        Intrinsics.checkNotNullParameter(supportStyle, "supportStyle");
        this.LIZ = supportStyle;
        this.LIZIZ = universalBtnConfig;
    }
}
