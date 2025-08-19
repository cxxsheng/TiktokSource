package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KSW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KSW extends XBaseResultModel {
    public static final /* synthetic */ int LJFF = 0;
    public String LIZ;
    public String LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public Map<String, ? extends Object> LJ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "uri", "response", "base64", "httpCode"});
    }
}
