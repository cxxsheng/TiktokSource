package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0FW6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FW6 extends XBaseParamModel {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsJVMKt.listOf("serviceAccountId");
    }

    public C0FW6(String str) {
        this.LIZ = str;
    }
}
