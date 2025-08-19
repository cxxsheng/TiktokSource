package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.aitextstream.AITextStreamCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWV, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MWV extends C0MW4 {
    public boolean P;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIJ() {
        return false;
    }

    @Override // X.C0MW4
    public AbstractC1705740uNd LJJLIIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MWU
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                AITextStreamCellLogic aITextStreamCellLogic = new AITextStreamCellLogic(this.LIZJ.f1777O);
                aITextStreamCellLogic.setClass(TextOnlyState.class, AITextStreamCellUI.class);
                ((ArrayList) this.LIZ).add(aITextStreamCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJII() {
        if (C1708980uSr.LJIIJ(LJJIL()) && this.P) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJL(Message message) {
        if (message == null) {
            return false;
        }
        int msgType = message.getMsgType();
        ChatRoomStateServiceLogic chatRoomStateServiceLogicLJJJJI = LJJJJI();
        if (chatRoomStateServiceLogicLJJJJI == null || !chatRoomStateServiceLogicLJJJJI.LJIJI(ChatRoomState.MULTI_CHOOSE)) {
            return true;
        }
        ChatRoomStateServiceLogic chatRoomStateServiceLogicLJJJJI2 = LJJJJI();
        if (chatRoomStateServiceLogicLJJJJI2 != null && chatRoomStateServiceLogicLJJJJI2.LJIJJ(LJJIL())) {
            return false;
        }
        String[] strArr = C0MWX.LIZ;
        if (strArr == null || strArr.length == 0) {
            return true;
        }
        return !ArraysKt___ArraysKt.contains(strArr, String.valueOf(msgType));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MWV(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.P = true;
    }

    @Override // X.C0MW4, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MWW
            public final /* synthetic */ Message LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJJLI() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return LJJII();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return LJJII();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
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
            public final boolean x0() {
                return LJJII();
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                if (super.LJFF() && LJJII()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJ() {
                if (!LJJII() && !CommonExtKt.LJJJJI(this.LJIIIZ)) {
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
