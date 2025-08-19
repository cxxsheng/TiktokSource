package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0p6N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1502840p6N extends XBaseParamModel {
    public static final /* synthetic */ int LJI = 0;
    public String LIZ;
    public Integer LIZIZ;
    public Map<String, ? extends Object> LIZJ;
    public String LIZLLL;
    public Boolean LJ;
    public String LJFF;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mainUrl", "subRes", "containerType", "usePreloadJson", "processType"});
    }
}
