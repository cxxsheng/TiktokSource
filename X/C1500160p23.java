package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0p23, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500160p23 extends XBaseParamModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"channel", "accessKey", "enableDownloadAutoRetry"});
    }
}
