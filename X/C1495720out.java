package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0out, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1495720out extends XBaseParamModel {
    public static final /* synthetic */ int LJII = 0;
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public XReadableMap LJI;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"label", "tag", "refer", "groupID", "creativeID", "logExtra", "extraParams"});
    }
}
