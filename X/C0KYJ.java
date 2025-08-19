package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0KYJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYJ extends XBaseParamModel {
    public static final /* synthetic */ int LJFF = 0;
    public String LIZ;
    public String LIZIZ;
    public Object LIZJ;
    public XReadableMap LIZLLL;
    public XReadableMap LJ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("url");
        arrayList.add("method");
        arrayList.add("body");
        arrayList.add("params");
        arrayList.add("header");
        return arrayList;
    }
}
