package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Enj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379600Enj {
    public final RequestSource LIZ;
    public final List<ApiTable> LIZIZ;
    public long LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C379600Enj(RequestSource source, List<? extends ApiTable> apiTableList) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(apiTableList, "apiTableList");
        this.LIZ = source;
        this.LIZIZ = apiTableList;
        this.LIZJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }
}
