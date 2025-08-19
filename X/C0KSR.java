package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KSR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KSR extends XBaseResultModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public String LIZ;
    public String LIZIZ;
    public Map<String, ? extends Object> LIZJ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "uri", "response", "base64"});
    }
}
