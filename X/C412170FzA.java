package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.PoiCollectPollingApi;
import com.ss.android.constants.CommonConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412170FzA {
    public static final /* synthetic */ C412170FzA LIZ = new C412170FzA();

    public static PoiCollectPollingApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(PoiCollectPollingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PoiCollectPollingApi) objCreate;
    }
}
