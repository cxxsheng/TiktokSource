package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395240FUx extends XBaseResultModel {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<String, Object> LIZ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsJVMKt.listOf("serviceSubscribeInfo");
    }

    public C395240FUx(Map<String, Object> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
    }
}
