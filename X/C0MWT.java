package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.GroupAssistantAITextCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.GroupAssistantAITextCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0MWT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MWT extends C573750MVm {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MWT(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C573750MVm, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        return C1717240ugB.LIZLLL(eachMsg);
    }

    @Override // X.C573750MVm, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C0MW4(injectionAware, this) { // from class: X.0MWS
            @Override // X.C0MW4
            public final AbstractC1705740uNd LJJLIIIJ() {
                return new AbstractC1705740uNd() { // from class: X.0MWR
                    @Override // X.AbstractC1705740uNd
                    public final void LIZ() {
                        GroupAssistantAITextCellLogic groupAssistantAITextCellLogic = new GroupAssistantAITextCellLogic(this.LIZJ.f1777O);
                        groupAssistantAITextCellLogic.setClass(TextOnlyState.class, GroupAssistantAITextCellUI.class);
                        ((ArrayList) this.LIZ).add(groupAssistantAITextCellLogic);
                    }
                };
            }

            @Override // X.C0MW4
            public final String LJJLIIIJILLIZJL(C0MZQ c0mzq) {
                String str;
                String strSubstringBeforeLast$default;
                if (c0mzq != null && (str = c0mzq.LIZ) != null && StringsKt__StringsJVMKt.endsWith$default(str, "...", false, 2, null) && (strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(str, "...", (String) null, 2, (Object) null)) != null) {
                    return strSubstringBeforeLast$default;
                }
                return super.LJJLIIIJILLIZJL(c0mzq);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(injectionAware, this);
                Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                Intrinsics.checkNotNullParameter(this, "data");
            }
        };
    }
}
