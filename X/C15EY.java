package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15EY, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15EY extends XBaseParamModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final XReadableMap LIZJ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"permissionScene", "optionName", "extraParams"});
    }

    public C15EY(XReadableMap xReadableMap, String permissionScene, String optionName) {
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        Intrinsics.checkNotNullParameter(optionName, "optionName");
        this.LIZ = permissionScene;
        this.LIZIZ = optionName;
        this.LIZJ = xReadableMap;
    }
}
