package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0pNK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513350pNK extends XBaseParamModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("schema");
        arrayList.add("replace");
        arrayList.add("useSysBrowser");
        return arrayList;
    }
}
