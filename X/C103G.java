package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.rate.api.PoiFTaskFeedApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103G {
    public static final /* synthetic */ C103G LIZ = new C103G();

    public static PoiFTaskFeedApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PoiFTaskFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PoiFTaskFeedApi) objCreate;
    }
}
