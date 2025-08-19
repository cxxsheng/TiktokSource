package X;

import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524220KaP extends XBaseParamModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public String LIZ;
    public XDynamic LIZIZ;
    public String LIZJ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"key", "data", "biz"});
    }
}
