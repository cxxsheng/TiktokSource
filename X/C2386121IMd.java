package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386121IMd extends XBaseParamModel {
    public static final /* synthetic */ int LIZLLL = 0;
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    @Override // com.bytedance.ies.xbridge.model.params.XBaseParamModel
    public final List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"toState", "shouldDelayEffect", "enterFrom"});
    }

    public C2386121IMd(boolean z, boolean z2, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = enterFrom;
    }
}
