package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X5C, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X5C {
    public static final /* synthetic */ C0X5C LIZ = new C0X5C();
    public static final SearchAiApi.RealApi LIZIZ;
    public static final SearchAiApi.RealApi LIZJ;

    static {
        Object objCreate = SearchApi.LJ().create(SearchAiApi.RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (SearchAiApi.RealApi) objCreate;
        Object objCreate2 = ((IRetrofit) SearchAiApi.LIZ.getValue()).create(SearchAiApi.RealApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate2, "create(...)");
        LIZJ = (SearchAiApi.RealApi) objCreate2;
    }
}
