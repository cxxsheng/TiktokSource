package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0p7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1503640p7f extends XBaseParamModel {
    public static final /* synthetic */ int LJI = 0;
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public String LJ;
    public boolean LJFF;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{MiPushMessage.KEY_TITLE, MiPushMessage.KEY_CONTENT, "showCancel", "cancelText", "confirmText", "tapMaskToDismiss"});
    }
}
