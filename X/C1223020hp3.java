package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.ss.android.ugc.aweme.teen.api.ICommonSearchService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0hp3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223020hp3 implements ICommonSearchService {
    public static final C1223020hp3 LIZIZ = new C1223020hp3();
    public final /* synthetic */ ICommonSearchService LIZ = (ICommonSearchService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ICommonSearchService.class));

    @Override // com.ss.android.ugc.aweme.teen.api.ICommonSearchService
    public final Map<String, String> getSearchNetQualityParams(Request request, SsResponse<?> response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        return this.LIZ.getSearchNetQualityParams(request, response);
    }
}
