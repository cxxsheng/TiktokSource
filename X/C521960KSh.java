package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0KSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521960KSh extends XBaseParamModel {
    public static final /* synthetic */ int LJFF = 0;
    public String LIZ;
    public String LIZIZ;
    public XReadableMap LIZJ;
    public XReadableMap LIZLLL;
    public List<C522000KSl> LJ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "filePath", "params", "header", "formDataBody"});
    }
}
