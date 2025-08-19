package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialShareCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialShareCellUI;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MT4, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MT4 extends C577040MdP<FacialGuessContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MT4(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new AbstractC580810MjU(injectionAware, this) { // from class: X.0MjY
            @Override // X.AbstractC580810MjU
            public final AbstractC1705740uNd LJJLIIIJ() {
                return new AbstractC1705740uNd() { // from class: X.0Mjb
                    @Override // X.AbstractC1705740uNd
                    public final void LIZ() {
                        FacialShareCellLogic facialShareCellLogic = new FacialShareCellLogic(this.LIZJ.f1813O);
                        facialShareCellLogic.setClass(FacialState.class, FacialShareCellUI.class);
                        ((ArrayList) this.LIZ).add(facialShareCellLogic);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(injectionAware, this);
                Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                Intrinsics.checkNotNullParameter(this, "data");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
            public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
                Intrinsics.checkNotNullParameter(message, "message");
                final Context contextLJIILLIIL = LJIILLIIL();
                final boolean zLJJJJJL = LJJJJJL();
                return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0Mjd
                    @Override // X.C575070MaE, X.InterfaceC1709500uTh
                    public final boolean LJIIL() {
                        return true;
                    }

                    @Override // X.C575070MaE, X.InterfaceC1709500uTh
                    public final boolean LJIILIIL() {
                        return true;
                    }
                };
            }
        };
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 166 || (baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, FacialGuessContent.class, true)) == null || baseContent.getType() != 16600) {
            return false;
        }
        return true;
    }
}
