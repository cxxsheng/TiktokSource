package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Ka8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524050Ka8 extends XBaseParamModel {
    public static final /* synthetic */ int LJ = 0;
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public XReadableMap LIZLLL;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"logType", "service", "status", "value"});
    }
}
