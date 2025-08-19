package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.sharevideo.ShareAwemeContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.CoverCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C579320Mh5 extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C0MXR<? extends BaseContent> f1811O;
    public final C1704980uMP<C0MXR<? extends BaseContent>> P;
    public String Q;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0v4m
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:43:0x0161  */
            @Override // X.AbstractC1705740uNd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    Method dump skipped, instructions count: 392
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1732490v4m.LIZ():void");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1715820udt().LIZJ(new AbstractC1705730uNc() { // from class: X.0uO1
            @Override // X.AbstractC1705730uNc
            public final void LIZ() {
                AbstractC1710600uVT<ShareAwemeContainerUI> abstractC1710600uVT = new AbstractC1710600uVT<ShareAwemeContainerUI>() { // from class: X.0uO2
                };
                abstractC1710600uVT.LIZ(ShareAwemeContainerUI.class);
                ((ArrayList) this.LIZ).add(abstractC1710600uVT);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final void LJJ() {
        super.LJJ();
        if (!this.x.isGroupChat()) {
            String str = "";
            if (Intrinsics.areEqual(this.Q, "")) {
                String strLJIL = ConversationExtKt.LJIL(LJJIJLIJ());
                if (strLJIL != null) {
                    str = strLJIL;
                }
                this.Q = str;
            }
        }
    }

    public CoverCellLogic LJJLIIIJ(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new CoverCellLogic(param);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C579320Mh5(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1811O = data;
        this.P = new C1704980uMP<>(injectionAware, data, this);
        this.Q = "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final boolean zLJIIIIZZ = C1732790v5G.LJIIIIZZ(message);
        final boolean z = !message.disableReply().booleanValue();
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(message, baseContent, contextLJIILLIIL, zLJJJJJL) { // from class: X.0Mh6
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return zLJIIIIZZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (zLJIIIIZZ && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (zLJIIIIZZ && z) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (zLJIIIIZZ && super.LJIL()) {
                    return true;
                }
                return false;
            }
        };
    }
}
