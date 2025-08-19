package X;

import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.search.smart.common.utils.SearchSmartTools;
import com.ss.android.ugc.aweme.search.smart.rerank.strategy.SearchSmartTrigger;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212800hYZ {
    public String LIZ;
    public Lifecycle LIZIZ;
    public InterfaceC1213200hZD LIZJ;
    public List<? extends AbstractC1213220hZF<C1213000hYt>> LIZLLL;
    public List<? extends SearchSmartTrigger> LJ;
    public List<? extends SearchSmartTrigger> LJFF;

    public final C1212840hYd LIZ() {
        if (this.LIZ != null && this.LIZIZ != null && this.LIZJ != null && this.LIZLLL != null) {
            String str = this.LIZ;
            Intrinsics.checkNotNull(str);
            Lifecycle lifecycle = this.LIZIZ;
            Intrinsics.checkNotNull(lifecycle);
            InterfaceC1213200hZD interfaceC1213200hZD = this.LIZJ;
            Intrinsics.checkNotNull(interfaceC1213200hZD);
            List<? extends AbstractC1213220hZF<C1213000hYt>> list = this.LIZLLL;
            Intrinsics.checkNotNull(list);
            return new C1212840hYd(str, lifecycle, interfaceC1213200hZD, list, this.LJ, this.LJFF);
        }
        SearchSmartTools.LIZIZ("请检查端智能业务注册参数", false, false);
        return null;
    }
}
