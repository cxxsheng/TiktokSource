package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322110kOs extends XBaseParamModel {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsJVMKt.listOf("sceneType");
    }

    public C1322110kOs(String sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.LIZ = sceneType;
    }
}
