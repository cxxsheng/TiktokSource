package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C523960KZz extends XBaseParamModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public String LIZ;
    public long LIZIZ;
    public XReadableMap LIZJ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"eventName", "timestamp", "params"});
    }
}
