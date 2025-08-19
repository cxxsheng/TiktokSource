package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1704480uLb extends C1704080uKx {
    @Override // X.C1704080uKx, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // X.C1704080uKx, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final int LJJIJIIJI() {
        return 4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704480uLb(InjectionAware injectionAware, C577040MdP<? extends EnterpriseIMCustomerServiceContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        new C1704980uMP(injectionAware, data, this);
    }
}
