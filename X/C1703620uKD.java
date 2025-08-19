package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1703620uKD extends CellInteract {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uKE
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703620uKD(InjectionAware injectionAware, C577040MdP<? extends FlamePetSynopsisContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        new C1704980uMP(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0uJ8
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }
        };
    }
}
