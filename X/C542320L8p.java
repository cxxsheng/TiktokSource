package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542320L8p extends XBaseParamModel {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsJVMKt.listOf("shareVideoToStoryJsonStr");
    }

    public C542320L8p(String shareVideoToStoryJsonStr) {
        Intrinsics.checkNotNullParameter(shareVideoToStoryJsonStr, "shareVideoToStoryJsonStr");
        this.LIZ = shareVideoToStoryJsonStr;
    }
}
