package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0FVH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FVH extends XBaseParamModel {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"popId", "enterFrom"});
    }

    public C0FVH(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
