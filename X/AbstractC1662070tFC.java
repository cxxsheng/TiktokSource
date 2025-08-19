package X;

import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1662070tFC implements InterfaceC1661760tEh {
    public final CommonHorizonParams a;
    public final HorizonItemViewModel b;
    public String c;
    public long d;
    public long e;

    @Override // X.InterfaceC1661760tEh
    public long LLIILZL() {
        return 0L;
    }

    @Override // X.InterfaceC1661760tEh
    public boolean LLIIZ() {
        return !this.b.dl1();
    }

    public AbstractC1662070tFC(HorizonItemViewModel horizonItemViewModel, CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(horizonItemViewModel, "horizonItemViewModel");
        this.a = params;
        this.b = horizonItemViewModel;
        this.c = "";
        this.d = 600L;
        this.e = 1800L;
    }
}
