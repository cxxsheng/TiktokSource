package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0p9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504950p9m extends XBaseResultModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public Boolean LIZ;
    public List<String> LIZIZ;
    public List<String> LIZJ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("isAvailable");
        arrayList.add("params");
        arrayList.add("results");
        return arrayList;
    }
}
