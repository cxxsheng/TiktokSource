package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0p9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505060p9x extends XBaseResultModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public Boolean LIZ;
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public List<String> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"isAvailable", "params", "results"});
    }
}
