package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.api.PoiAwemeAddPoiApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103I, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103I {
    public static final /* synthetic */ C103I LIZ = new C103I();

    public static PoiAwemeAddPoiApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PoiAwemeAddPoiApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PoiAwemeAddPoiApi) objCreate;
    }
}
