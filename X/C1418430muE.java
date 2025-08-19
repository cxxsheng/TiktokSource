package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0muE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418430muE implements C07VH, InterfaceC1418440muF {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1418440muF
    public final Map<String, String> M2(String str) {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(InterfaceC1429040nBL.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return ((InterfaceC1429040nBL) iServiceLJIIJ).M2(str);
    }
}
