package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0p1V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1499820p1V extends XBaseResultModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public Boolean LIZ;
    public Long LIZIZ;
    public String LIZJ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"needUpdate", "totalSize", "version"});
    }
}
