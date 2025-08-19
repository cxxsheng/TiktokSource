package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KRV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KRV extends XBaseResultModel {
    public static final /* synthetic */ int LJ = 0;
    public Integer LIZ;
    public Integer LIZIZ;
    public Map<String, ? extends Object> LIZJ;
    public String LIZLLL;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"httpCode", "header", "filePath", "clientCode"});
    }
}
