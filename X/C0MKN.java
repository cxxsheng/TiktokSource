package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMFormatBrandAdEnableSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureState;
import com.ss.android.ugc.aweme.im.format.cell.content.root.formatphoto.FormatPhotoCellLogic;
import com.ss.android.ugc.aweme.im.format.cell.content.root.formatphoto.FormatPhotoCellUI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MKN extends C0MKM {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKN(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MKM, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        return IMFormatBrandAdEnableSetting.LIZ(C1723450uqC.LIZ().LJII(eachMsg.getConversationId()));
    }

    @Override // X.C0MKM, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100066)) {
            return new C0MKR(injectionAware, this) { // from class: X.0MKO
                @Override // X.C0MKR
                public final AbstractC1705740uNd LJJLIIIJ() {
                    return new AbstractC1705740uNd() { // from class: X.0MKP
                        @Override // X.AbstractC1705740uNd
                        public final void LIZ() {
                            FormatPhotoCellLogic formatPhotoCellLogic = new FormatPhotoCellLogic(this.LIZJ.f1691O);
                            formatPhotoCellLogic.setClass(StoryPictureState.class, FormatPhotoCellUI.class);
                            ((ArrayList) this.LIZ).add(formatPhotoCellLogic);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(injectionAware, this);
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    Intrinsics.checkNotNullParameter(this, "data");
                }
            };
        }
        return LJFF(injectionAware);
    }
}
