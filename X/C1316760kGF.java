package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user.UserMaskScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kGF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316760kGF {
    public final UserMaskScene LIZ;
    public final LifecycleOwner LIZIZ;
    public final String LIZJ;
    public final Aweme LIZLLL;
    public final C1314580kCj LJ;
    public final C1316690kG8 LJFF;
    public final C1314590kCk LJI;
    public final C2160808Rv LJII;
    public final C1314650kCq LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1316760kGF)) {
            return false;
        }
        C1316760kGF c1316760kGF = (C1316760kGF) obj;
        return this.LIZ == c1316760kGF.LIZ && Intrinsics.areEqual(this.LIZIZ, c1316760kGF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1316760kGF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1316760kGF.LIZLLL) && Intrinsics.areEqual(this.LJ, c1316760kGF.LJ) && Intrinsics.areEqual(this.LJFF, c1316760kGF.LJFF) && Intrinsics.areEqual(this.LJI, c1316760kGF.LJI) && Intrinsics.areEqual(this.LJII, c1316760kGF.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1316760kGF.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Aweme aweme = this.LIZLLL;
        return ((((((((((iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserMaskModel(scene=");
        sb.append(this.LIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZIZ);
        sb.append(", aid=");
        sb.append(this.LIZJ);
        sb.append(", aweme=");
        sb.append(this.LIZLLL);
        sb.append(", styleConfig=");
        sb.append(this.LJ);
        sb.append(", titleConfig=");
        sb.append(this.LJFF);
        sb.append(", playerConfig=");
        sb.append(this.LJI);
        sb.append(", routeConfig=");
        sb.append(this.LJII);
        sb.append(", mobConfig=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1316760kGF(UserMaskScene scene, LifecycleOwner lifecycleOwner, String aid, Aweme aweme, C1314580kCj styleConfig, C1316690kG8 titleConfig, C1314590kCk playerConfig, C2160808Rv routeConfig, C1314650kCq mobConfig) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
        Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
        Intrinsics.checkNotNullParameter(playerConfig, "playerConfig");
        Intrinsics.checkNotNullParameter(routeConfig, "routeConfig");
        Intrinsics.checkNotNullParameter(mobConfig, "mobConfig");
        this.LIZ = scene;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = aid;
        this.LIZLLL = aweme;
        this.LJ = styleConfig;
        this.LJFF = titleConfig;
        this.LJI = playerConfig;
        this.LJII = routeConfig;
        this.LJIIIIZZ = mobConfig;
    }
}
