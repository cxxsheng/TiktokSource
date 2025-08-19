package X;

import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuSchemaModel;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348200DeB {
    public final FragmentManager LIZ;
    public final SkuParams LIZIZ;
    public final ISkuLiveService LIZJ;
    public final IBtmModel LIZLLL;
    public final Function0<String> LJ;
    public final Function2<SkuParams, Long, Unit> LJFF;
    public final Function1<String, Unit> LJI;
    public final Function1<SkuShowAndDismissState, Unit> LJII;
    public final Function1<SkuProductDetailInfo, Unit> LJIIIIZZ;
    public final Function1<SkuCartResult, Unit> LJIIIZ;
    public final Function1<SkuCheckResult, Unit> LJIIJ;
    public final int LJIIJJI;
    public final SkuSchemaModel LJIIL;
    public final Function0<Unit> LJIILIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C348200DeB(FragmentManager fragmentManager, SkuParams skuParams, ISkuLiveService iSkuLiveService, IBtmModel iBtmModel, Function0<String> function0, Function2<? super SkuParams, ? super Long, Unit> function2, Function1<? super String, Unit> function1, Function1<? super SkuShowAndDismissState, Unit> function12, Function1<? super SkuProductDetailInfo, Unit> function13, Function1<? super SkuCartResult, Unit> function14, Function1<? super SkuCheckResult, Unit> function15, int i, SkuSchemaModel skuSchemaModel, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = fragmentManager;
        this.LIZIZ = skuParams;
        this.LIZJ = iSkuLiveService;
        this.LIZLLL = iBtmModel;
        this.LJ = function0;
        this.LJFF = function2;
        this.LJI = function1;
        this.LJII = function12;
        this.LJIIIIZZ = function13;
        this.LJIIIZ = function14;
        this.LJIIJ = function15;
        this.LJIIJJI = i;
        this.LJIIL = skuSchemaModel;
        this.LJIILIIL = function02;
    }
}
