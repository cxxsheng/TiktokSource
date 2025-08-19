package X;

import com.ss.android.ugc.aweme.discover.api.SearchComponentApi;
import com.ss.android.ugc.aweme.search.common.aisearch.ECAISugApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189360gwl {
    public static final /* synthetic */ C1189360gwl LIZ = new C1189360gwl();
    public static final ECAISugApi LIZIZ;

    static {
        Object objCreate = SearchComponentApi.LIZ("https://ecom.snssdk.com", null, true).create(ECAISugApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (ECAISugApi) objCreate;
    }
}
