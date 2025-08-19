package X;

import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Dgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349770Dgi {
    public final ISkuLiveService LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final Function1<SkuShowAndDismissState, Unit> LIZJ;
    public final Function1<SkuProductDetailInfo, Unit> LIZLLL;

    public C349770Dgi(ISkuLiveService iSkuLiveService, Function1 function1, Function1 function12, Function1 function13) {
        this.LIZ = iSkuLiveService;
        this.LIZIZ = function1;
        this.LIZJ = function12;
        this.LIZLLL = function13;
    }
}
