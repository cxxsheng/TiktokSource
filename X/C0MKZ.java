package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commonlinkcard.CommonLinkCardCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commonlinkcard.CommonLinkCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commonlinkcard.CommonLinkCardState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MKZ extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C570770MKa> f1694O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C570770MKa> LJIJ() {
        return this.f1694O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MKb
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                CommonLinkCardCellLogic commonLinkCardCellLogic = new CommonLinkCardCellLogic(this.LIZJ.f1694O);
                commonLinkCardCellLogic.setClass(CommonLinkCardState.class, CommonLinkCardCellUI.class);
                ((ArrayList) this.LIZ).add(commonLinkCardCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKZ(InjectionAware injectionAware, C570770MKa data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1694O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MFS
            public final /* synthetic */ BaseContent LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                Integer numValueOf;
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{10701, 10702, 10703, 10704});
                BaseContent baseContent2 = this.LJIIIZ;
                if (baseContent2 != null) {
                    numValueOf = Integer.valueOf(baseContent2.getType());
                } else {
                    numValueOf = null;
                }
                if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf) || !super.LJIL()) {
                    return false;
                }
                return true;
            }

            {
                this.LJIIIZ = baseContent;
            }
        };
    }
}
