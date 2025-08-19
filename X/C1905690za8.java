package X;

import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0za8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905690za8 extends BaseDitoModel<Object> {
    public final Map<String, Object> LJIIJ() {
        Object objLIZJ = LIZJ();
        if (objLIZJ instanceof Map) {
            return (Map) objLIZJ;
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.model.BaseDitoModel
    public final String LJFF() {
        Map<String, String> template;
        String str;
        DitoNode ditoNode = this.LIZIZ.LIZ;
        if (ditoNode == null || (template = ditoNode.getTemplate()) == null || (str = template.get("url")) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1905690za8(DitoViewModel viewModel, C1910330zhc treeNode) {
        super(viewModel, treeNode);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
    }
}
