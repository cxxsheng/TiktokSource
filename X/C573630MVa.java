package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textonlyforref.TextOnlyForRefCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textonlyforref.TextOnlyForRefCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573630MVa extends C577040MdP<RefContent> {
    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573630MVa(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        TextContent textContentTransform2TextContent;
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            Message message = this.LIZ;
            RefContent refContent = (RefContent) this.LIZIZ;
            if (refContent != null) {
                textContentTransform2TextContent = refContent.transform2TextContent();
            } else {
                textContentTransform2TextContent = null;
            }
            final C573750MVm c573750MVm = new C573750MVm(message, textContentTransform2TextContent);
            return new C0MW4(injectionAware, c573750MVm) { // from class: X.0MVn
                @Override // X.C0MW4
                public final AbstractC1705740uNd LJJLIIIJ() {
                    return new AbstractC1705740uNd() { // from class: X.0MVo
                        @Override // X.AbstractC1705740uNd
                        public final void LIZ() {
                            TextOnlyForRefCellLogic textOnlyForRefCellLogic = new TextOnlyForRefCellLogic(this.LIZJ.f1777O);
                            textOnlyForRefCellLogic.setClass(TextOnlyState.class, TextOnlyForRefCellUI.class);
                            ((ArrayList) this.LIZ).add(textOnlyForRefCellLogic);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(injectionAware, c573750MVm);
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    Intrinsics.checkNotNullParameter(c573750MVm, "data");
                }
            };
        }
        return LJFF(injectionAware);
    }
}
