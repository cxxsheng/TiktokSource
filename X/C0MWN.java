package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text.TextOnlyState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formataitextstream.FormatTextStreamCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.formataitextstream.FormatTextStreamCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWN, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MWN extends C0MWV {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public boolean LJJIIJZLJL() {
        return true;
    }

    @Override // X.C0MWV, X.C0MW4
    public AbstractC1705740uNd LJJLIIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MWO
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                FormatTextStreamCellLogic formatTextStreamCellLogic = new FormatTextStreamCellLogic(this.LIZJ.f1777O);
                formatTextStreamCellLogic.setClass(TextOnlyState.class, FormatTextStreamCellUI.class);
                ((ArrayList) this.LIZ).add(formatTextStreamCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJIIJ() {
        if (super.LJJIIJ() && C1708980uSr.LJIIJ(LJJIL()) && this.P) {
            return true;
        }
        return false;
    }

    @Override // X.C0MW4, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final boolean LJJJJJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (LJJIIJ()) {
            super.LJJJJJ(v);
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MWN(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
