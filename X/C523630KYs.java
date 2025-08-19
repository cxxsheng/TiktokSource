package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C523630KYs extends XBaseParamModel {
    public static final /* synthetic */ int LIZJ = 0;
    public XReadableMap LIZ;
    public boolean LIZIZ = true;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"context", "keepOpen"});
    }
}
