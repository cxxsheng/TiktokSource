package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C523920KZv extends XBaseParamModel {
    public static final /* synthetic */ int LIZJ = 0;
    public String LIZ;
    public long LIZIZ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"eventName", "timestamp"});
    }
}
