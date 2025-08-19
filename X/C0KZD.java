package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KZD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KZD extends XBaseParamModel {
    public static final /* synthetic */ int LIZJ = 0;
    public String LIZ;
    public XReadableMap LIZIZ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"eventName", "params"});
    }
}
