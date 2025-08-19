package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.SendStateCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.file.FileCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.file.FileCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.file.FileReadSendStatusCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.file.FileReadSendStatusCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.file.FileState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MSQ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MSQ extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1737O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1737O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MSR
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FileCellLogic fileCellLogic = new FileCellLogic(this.LIZJ.f1737O);
                fileCellLogic.setClass(FileState.class, FileCellUI.class);
                ((ArrayList) this.LIZ).add(fileCellLogic);
                if (!C581030Mjq.LIZ(this.LIZJ.f1737O.LIZIZ.LIZ)) {
                    FileReadSendStatusCellLogic fileReadSendStatusCellLogic = new FileReadSendStatusCellLogic(this.LIZJ.f1737O);
                    fileReadSendStatusCellLogic.setClass(SendState.class, FileReadSendStatusCellUI.class);
                    ((ArrayList) this.LIZ).add(fileReadSendStatusCellLogic);
                    ((ArrayList) this.LIZIZ).add(SendStateCellLogic.class);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MSQ(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1737O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        final boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        long jLIZIZ = C0L1D.LIZIZ(message);
        if (jLIZIZ != 0 && System.currentTimeMillis() + C1745330vPU.LIZ().LIZ() > jLIZIZ) {
            z = true;
        } else {
            z = false;
        }
        final boolean zLJFF = C0L1D.LJFF(message);
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(baseContent, z, zLJFF, contextLJIILLIIL, zLJJJJJL) { // from class: X.0MSS
            public final /* synthetic */ boolean LJIIJ;
            public final /* synthetic */ boolean LJIIJJI;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                if (!this.LJIIJ && !this.LJIIJJI) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                int msgStatus = this.LJIIIZ.getMsgStatus();
                if (msgStatus != 2 && msgStatus != 5) {
                    return false;
                }
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                int msgStatus = this.LJIIIZ.getMsgStatus();
                if (msgStatus != 0 && msgStatus != 1) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent, zLJJJJJL);
                this.LJIIJ = z;
                this.LJIIJJI = zLJFF;
            }
        };
    }
}
