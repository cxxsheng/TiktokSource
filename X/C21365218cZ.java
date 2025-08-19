package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21365218cZ implements InterfaceC21371018dV {
    public static final /* synthetic */ int LJII = 0;
    public final C21342218Xh LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    @Override // X.InterfaceC21371018dV
    public final List<C20315714Um> LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342618Xl> LIZJ() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21365218cZ)) {
            return false;
        }
        C21365218cZ c21365218cZ = (C21365218cZ) obj;
        return Intrinsics.areEqual(this.LIZ, c21365218cZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21365218cZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21365218cZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21365218cZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c21365218cZ.LJ) && Intrinsics.areEqual(this.LJFF, c21365218cZ.LJFF) && Intrinsics.areEqual(this.LJI, c21365218cZ.LJI);
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342518Xk> getVideoInfoList() {
        return null;
    }

    public final int hashCode() {
        C21342218Xh c21342218Xh = this.LIZ;
        return ((((((((((((c21342218Xh == null ? 0 : c21342218Xh.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsCard(goodsImageInfo=");
        sb.append(this.LIZ);
        sb.append(", goodsTitle=");
        sb.append(this.LIZIZ);
        sb.append(", openUrl=");
        sb.append(this.LIZJ);
        sb.append(", mpUrl=");
        sb.append(this.LIZLLL);
        sb.append(", webUrl=");
        sb.append(this.LJ);
        sb.append(", webTitle=");
        sb.append(this.LJFF);
        sb.append(", weChatMpInfo=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342218Xh> LIZ() {
        C21342218Xh c21342218Xh = this.LIZ;
        if (c21342218Xh != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(c21342218Xh);
        }
        return null;
    }

    public C21365218cZ(C21342218Xh c21342218Xh, String goodsTitle, String openUrl, String mpUrl, String webUrl, String webTitle, String weChatMpInfo) {
        Intrinsics.checkNotNullParameter(goodsTitle, "goodsTitle");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(mpUrl, "mpUrl");
        Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        Intrinsics.checkNotNullParameter(webTitle, "webTitle");
        Intrinsics.checkNotNullParameter(weChatMpInfo, "weChatMpInfo");
        this.LIZ = c21342218Xh;
        this.LIZIZ = goodsTitle;
        this.LIZJ = openUrl;
        this.LIZLLL = mpUrl;
        this.LJ = webUrl;
        this.LJFF = webTitle;
        this.LJI = weChatMpInfo;
    }
}
