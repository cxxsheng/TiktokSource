package X;

import android.content.Context;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Map;

/* renamed from: X.0gPE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168570gPE implements InterfaceC1168590gPG {
    @Override // X.InterfaceC1168590gPG
    public final Map<String, Object> LIZLLL(SearchEnterParam searchEnterParam) {
        return C1168540gPB.LIZ(searchEnterParam);
    }

    @Override // X.InterfaceC1168590gPG
    public final TemplateData LJ(SearchEnterParam searchEnterParam) {
        return C1168540gPB.LIZIZ(searchEnterParam);
    }

    @Override // X.InterfaceC893620Yur
    public final TemplateData LIZ(Context context, C893960YvP c893960YvP) {
        return C1168540gPB.LJ(this, context, c893960YvP);
    }

    @Override // X.InterfaceC893620Yur
    public final Map<String, Object> LIZIZ(Context context, C893960YvP c893960YvP) {
        return C1168540gPB.LIZJ(this, context, c893960YvP);
    }

    @Override // X.InterfaceC893620Yur
    public final Map<String, Object> LIZJ(DynamicCardContext dynamicCardContext, C893960YvP c893960YvP) {
        return C1168540gPB.LIZLLL(dynamicCardContext, c893960YvP);
    }
}
