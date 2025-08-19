package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0FW4, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FW4 extends XBaseResultModel {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<String, Object> LIZ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsJVMKt.listOf("responseObject");
    }

    public C0FW4(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
