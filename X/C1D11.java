package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D11, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D11 {
    public final User LIZ;
    public final InterfaceC1103520eiJ LIZIZ;
    public final InterfaceC2253161D0t LIZJ;
    public final C1D1F LIZLLL;
    public final InterfaceC789210Uqq LJ;
    public final InterfaceC2253141D0r LJFF;
    public final C1D1G LJI;
    public final InterfaceC2253181D0v LJII;
    public final C1D10 LJIIIIZZ;
    public final C2253221D0z LJIIIZ;
    public String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1D11)) {
            return false;
        }
        C1D11 c1d11 = (C1D11) obj;
        return Intrinsics.areEqual(this.LIZ, c1d11.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1d11.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1d11.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1d11.LIZLLL) && Intrinsics.areEqual(this.LJ, c1d11.LJ) && Intrinsics.areEqual(this.LJFF, c1d11.LJFF) && Intrinsics.areEqual(this.LJI, c1d11.LJI) && Intrinsics.areEqual(this.LJII, c1d11.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1d11.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1d11.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        C1D10 c1d10 = this.LJIIIIZZ;
        return ((iHashCode + (c1d10 == null ? 0 : c1d10.hashCode())) * 31) + this.LJIIIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialTabConfig(user=");
        sb.append(this.LIZ);
        sb.append(", repoFactory=");
        sb.append(this.LIZIZ);
        sb.append(", componentFactory=");
        sb.append(this.LIZJ);
        sb.append(", layoutFactory=");
        sb.append(this.LIZLLL);
        sb.append(", holderFactory=");
        sb.append(this.LJ);
        sb.append(", headerFooterFactory=");
        sb.append(this.LJFF);
        sb.append(", statusViewFactory=");
        sb.append(this.LJI);
        sb.append(", dataProcessorFactory=");
        sb.append(this.LJII);
        sb.append(", tabListView=");
        sb.append(this.LJIIIIZZ);
        sb.append(", featureConfig=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1D11(User user, InterfaceC1103520eiJ repoFactory, C2253151D0s componentFactory, C1D1F layoutFactory, C789200Uqp holderFactory, InterfaceC2253141D0r headerFooterFactory, C1D1G statusViewFactory, InterfaceC2253181D0v dataProcessorFactory, C1D10 c1d10, C2253221D0z featureConfig) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(repoFactory, "repoFactory");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(layoutFactory, "layoutFactory");
        Intrinsics.checkNotNullParameter(holderFactory, "holderFactory");
        Intrinsics.checkNotNullParameter(headerFooterFactory, "headerFooterFactory");
        Intrinsics.checkNotNullParameter(statusViewFactory, "statusViewFactory");
        Intrinsics.checkNotNullParameter(dataProcessorFactory, "dataProcessorFactory");
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        this.LIZ = user;
        this.LIZIZ = repoFactory;
        this.LIZJ = componentFactory;
        this.LIZLLL = layoutFactory;
        this.LJ = holderFactory;
        this.LJFF = headerFooterFactory;
        this.LJI = statusViewFactory;
        this.LJII = dataProcessorFactory;
        this.LJIIIIZZ = c1d10;
        this.LJIIIZ = featureConfig;
        this.LJIIJ = "";
    }
}
