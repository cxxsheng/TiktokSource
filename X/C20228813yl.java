package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20228813yl {
    public final int LIZ;
    public final LandingPageMiniAppInfo LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20228813yl)) {
            return false;
        }
        C20228813yl c20228813yl = (C20228813yl) obj;
        return this.LIZ == c20228813yl.LIZ && Intrinsics.areEqual(this.LIZIZ, c20228813yl.LIZIZ) && this.LIZJ == c20228813yl.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        LandingPageMiniAppInfo landingPageMiniAppInfo = this.LIZIZ;
        return ((i + (landingPageMiniAppInfo == null ? 0 : landingPageMiniAppInfo.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppMorePageItem(itemType=");
        sb.append(this.LIZ);
        sb.append(", microAppInfo=");
        sb.append(this.LIZIZ);
        sb.append(", listType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20228813yl(int i, LandingPageMiniAppInfo landingPageMiniAppInfo, int i2) {
        this.LIZ = i;
        this.LIZIZ = landingPageMiniAppInfo;
        this.LIZJ = i2;
    }
}
