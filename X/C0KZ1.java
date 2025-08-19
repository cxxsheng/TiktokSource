package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0KZ1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KZ1 extends XBaseResultModel {
    public static final /* synthetic */ int LJ = 0;
    public Integer LIZ;
    public Map<String, ? extends Object> LIZIZ;
    public Map<String, ? extends Object> LIZJ;
    public String LIZLLL;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("httpCode");
        arrayList.add("header");
        arrayList.add("response");
        arrayList.add("rawResponse");
        return arrayList;
    }
}
