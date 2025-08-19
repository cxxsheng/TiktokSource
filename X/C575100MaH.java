package X;

import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C575100MaH extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C575170MaO> f1797O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C575170MaO> LJIJ() {
        return this.f1797O;
    }

    public AbstractC1705740uNd LJJLIIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MaM
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                AIPlogCellLogic aIPlogCellLogic = new AIPlogCellLogic(this.LIZJ.f1797O);
                aIPlogCellLogic.setClass(AIPlogState.class, AIPlogCellUI.class);
                ((ArrayList) this.LIZ).add(aIPlogCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(LJJLIIIJ());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        IMModuleTag iMModuleTag = IMModuleTag.CELL_LONG_CLICK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextCellInteract handleContentLongClick invoked, mLongClickListener=");
        sb.append(this.E);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return LJJJLL(v);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(baseContent, this, contextLJIILLIIL) { // from class: X.0MaI
            public final /* synthetic */ C575100MaH LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                AbsCellLogic absCellLogic;
                String strCatchAllText;
                C581680Mkt stateReference;
                AIPlogState aIPlogState;
                AIPlogMsgContent content;
                Intrinsics.checkNotNullParameter(v, "v");
                if ((c0mzq == null || (strCatchAllText = c0mzq.LIZ) == null || !IMExtensionsKt.isNonNullOrEmpty(strCatchAllText)) && ((absCellLogic = (AbsCellLogic) this.LJIIJ.LJIJI(AIPlogCellLogic.class)) == null || (stateReference = absCellLogic.getStateReference()) == null || (aIPlogState = (AIPlogState) stateReference.LIZ) == null || (content = aIPlogState.getContent()) == null || (strCatchAllText = content.catchAllText()) == null)) {
                    strCatchAllText = "";
                }
                if (IMExtensionsKt.isNonNullOrEmpty(strCatchAllText)) {
                    C205157159k.LIZ(strCatchAllText);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                String str;
                String strCatchAllText;
                C581680Mkt stateReference;
                AIPlogState aIPlogState;
                AIPlogMsgContent content;
                Intrinsics.checkNotNullParameter(v, "v");
                if (c0mzq != null) {
                    str = c0mzq.LIZ;
                } else {
                    str = null;
                }
                if (str != null && IMExtensionsKt.isNonNullOrEmpty(str)) {
                    IMMsgTextViewKt.LIZ(this.LIZ, str, "bpea-im_text_message_long_click_copy");
                } else {
                    AbsCellLogic absCellLogic = (AbsCellLogic) this.LJIIJ.LJIJI(AIPlogCellLogic.class);
                    if (absCellLogic == null || (stateReference = absCellLogic.getStateReference()) == null || (aIPlogState = (AIPlogState) stateReference.LIZ) == null || (content = aIPlogState.getContent()) == null || (strCatchAllText = content.catchAllText()) == null) {
                        strCatchAllText = "";
                    }
                    IMMsgTextViewKt.LIZ(this.LIZ, strCatchAllText, "bpea-im_text_message_long_click_copy");
                }
                EventBusWrapper.post(new C0MW9(this.LJIIIZ, this.LIZLLL));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(contextLJIILLIIL, this.LJIIIZ, baseContent);
                this.LJIIJ = this;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C575100MaH(InjectionAware injectionAware, C575170MaO data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1797O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zIsSelf = message.isSelf();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zIsSelf) { // from class: X.0MaF
            public final /* synthetic */ Message LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return LJJII();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                return LJJII();
            }

            public final boolean LJJII() {
                return C1708980uSr.LJIIJ(this.LJIIIZ);
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (super.LJFF() && LJJII()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJI() {
                if ((!(this instanceof C575090MaG)) && LJJII()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJII() {
                if ((!(this instanceof C575090MaG)) && LJJII()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean x0() {
                if (C574420MYb.LIZ(this) && LJJII()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (super.LJIL() && this.LJIIIZ.getMsgId() != 0) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJ() {
                if (!LJJII() && !CommonExtKt.LJJIJIIJIL(this.LJIIIZ)) {
                    return false;
                }
                return true;
            }

            {
                this.LJIIIZ = message;
            }
        };
    }
}
