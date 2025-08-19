package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704590uLm extends AbstractC1704790uM6<C1704650uLs> implements InterfaceC1704800uM7 {
    @Override // X.InterfaceC1704800uM7
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1704800uM7
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1953;
    }

    @Override // X.AbstractC578430Mfe
    public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewLIZLLL = LIZLLL(R.layout.__res_0x7f0d1953, parent);
        return new AbstractC1704500uLd<C1704680uLv>(viewLIZLLL) { // from class: X.0uLs
            @Override // X.AbstractC1704730uM0
            public final EnterpriseMessageCardType q4() {
                return EnterpriseMessageCardType.CUSTOM_INFORMATION_INPUT;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewLIZLLL);
                Intrinsics.checkNotNullParameter(viewLIZLLL, "itemView");
            }
        };
    }
}
