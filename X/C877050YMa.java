package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877050YMa implements C0YK6 {
    public final RecommendListener LIZ;
    public final Integer LIZIZ;
    public final Lazy LIZJ;
    public C790910Uta LIZLLL;
    public boolean LJ;

    @Override // X.C0YK6
    public final View getContainerView() {
        return (View) this.LIZJ.getValue();
    }

    @Override // X.C0YK6
    public final boolean LIZ(ProductRecommendInfo recommendInfo) {
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        if (recommendInfo.getCommonInfo() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    @Override // X.C0YK6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo r19, int r20) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C877050YMa.LIZIZ(com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo, int):void");
    }

    public C877050YMa(ViewGroup container, CommodityContentRecommendListener host, Integer num) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        this.LIZIZ = num;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(container, 262));
    }
}
