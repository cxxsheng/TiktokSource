package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.15EZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15EZ extends XBaseResultModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"currentState", "delayEffectState", "data", "showState"});
    }
}
