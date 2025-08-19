package X;

import X.InterfaceC597130NNk;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NMR, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NMR<DTO, VO extends InterfaceC597130NNk> {
    public final int LIZ;
    public final Class<DTO> LIZIZ;
    public final Function2<DTO, String, VO> LIZJ;
    public final Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NOI> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0NMR(int i, Class<DTO> dtoClazz, Function2<? super DTO, ? super String, ? extends VO> transformer, Function5<? super Fragment, ? super ViewGroup, ? super C605070NhW, ? super ECShopHybridProductViewModel, ? super ECStoreViewModel, ? extends C0NOI> creator) {
        Intrinsics.checkNotNullParameter(dtoClazz, "dtoClazz");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = i;
        this.LIZIZ = dtoClazz;
        this.LIZJ = transformer;
        this.LIZLLL = creator;
    }
}
