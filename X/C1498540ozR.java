package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0ozR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1498540ozR extends XBaseParamModel {
    public static final /* synthetic */ int LJ = 0;
    public String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public XReadableMap LIZLLL;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"schema", "replace", "useSysBrowser", MiPushMessage.KEY_EXTRA});
    }
}
