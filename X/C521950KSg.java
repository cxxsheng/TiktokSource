package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521950KSg extends XBaseParamModel {
    public static final /* synthetic */ int LJFF = 0;
    public String LIZ;
    public String LIZIZ;
    public XReadableMap LIZJ;
    public XReadableMap LIZLLL;
    public List<C521990KSk> LJ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "filePath", "params", "header", "formDataBody"});
    }
}
