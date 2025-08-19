package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0KYI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYI extends XBaseResultModel {
    public Integer LIZ;
    public Map<String, ? extends Object> LIZIZ;
    public Map<String, ? extends Object> LIZJ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("httpCode");
        arrayList.add("header");
        arrayList.add("response");
        return arrayList;
    }
}
