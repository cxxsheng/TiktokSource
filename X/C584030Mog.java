package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.homepage.ECMallFragment$firstScreenFetch$1;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584030Mog {
    public final Function0<HomePageDTO> LIZ;
    public final Function2<HomePageDTO, Boolean, Unit> LIZIZ;
    public final boolean LIZJ;
    public final DataEngineWrapper LIZLLL;
    public final Function0<ECHybridListEngine> LJ;
    public final Function4<String, ECHybridNetworkVO, String, HomePageDTO, Unit> LJFF;
    public final Function1<HomePageDTO, Unit> LJI;
    public final Function3<String, Throwable, ECHybridNetworkVO, Unit> LJII;
    public final Function1<HomePageDTO, Unit> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584030Mog)) {
            return false;
        }
        C584030Mog c584030Mog = (C584030Mog) obj;
        return Intrinsics.areEqual(this.LIZ, c584030Mog.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584030Mog.LIZIZ) && this.LIZJ == c584030Mog.LIZJ && Intrinsics.areEqual(this.LIZLLL, c584030Mog.LIZLLL) && Intrinsics.areEqual(this.LJ, c584030Mog.LJ) && Intrinsics.areEqual(this.LJFF, c584030Mog.LJFF) && Intrinsics.areEqual(this.LJI, c584030Mog.LJI) && Intrinsics.areEqual(this.LJII, c584030Mog.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c584030Mog.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        DataEngineWrapper dataEngineWrapper = this.LIZLLL;
        return ((((((((((iHashCode + (dataEngineWrapper == null ? 0 : dataEngineWrapper.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(cacheDataGetter=");
        sb.append(this.LIZ);
        sb.append(", checkHeaderCardType=");
        sb.append(this.LIZIZ);
        sb.append(", notifyProcessor=");
        sb.append(this.LIZJ);
        sb.append(", dataEngineWrapper=");
        sb.append(this.LIZLLL);
        sb.append(", listContainer=");
        sb.append(this.LJ);
        sb.append(", onRenderBack=");
        sb.append(this.LJFF);
        sb.append(", onRequestSuccess=");
        sb.append(this.LJI);
        sb.append(", onRequestError=");
        sb.append(this.LJII);
        sb.append(", updateCache=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C584030Mog(ECMallFragment$firstScreenFetch$1 cacheDataGetter, Function2 checkHeaderCardType, boolean z, DataEngineWrapper dataEngineWrapper, Function0 listContainer, Function4 onRenderBack, Function1 onRequestSuccess, Function3 onRequestError, Function1 updateCache) {
        Intrinsics.checkNotNullParameter(cacheDataGetter, "cacheDataGetter");
        Intrinsics.checkNotNullParameter(checkHeaderCardType, "checkHeaderCardType");
        Intrinsics.checkNotNullParameter(listContainer, "listContainer");
        Intrinsics.checkNotNullParameter(onRenderBack, "onRenderBack");
        Intrinsics.checkNotNullParameter(onRequestSuccess, "onRequestSuccess");
        Intrinsics.checkNotNullParameter(onRequestError, "onRequestError");
        Intrinsics.checkNotNullParameter(updateCache, "updateCache");
        this.LIZ = cacheDataGetter;
        this.LIZIZ = checkHeaderCardType;
        this.LIZJ = z;
        this.LIZLLL = dataEngineWrapper;
        this.LJ = listContainer;
        this.LJFF = onRenderBack;
        this.LJI = onRequestSuccess;
        this.LJII = onRequestError;
        this.LJIIIIZZ = updateCache;
    }
}
