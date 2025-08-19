package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19906512ns extends XBaseResultModel {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"result", "resultMsg"});
    }

    public C19906512ns(int i, String resultMsg) {
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        this.LIZ = i;
        this.LIZIZ = resultMsg;
    }
}
