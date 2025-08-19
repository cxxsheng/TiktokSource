package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21304218Ir extends XBaseParamModel {
    public static final /* synthetic */ int LIZIZ = 0;
    public String LIZ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsJVMKt.listOf("identifier");
    }

    public final String LIZ() {
        String str = this.LIZ;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identifier");
        return null;
    }
}
