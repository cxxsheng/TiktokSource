package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.data.CommonFeedApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cFZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008820cFZ {
    public static final /* synthetic */ C1008820cFZ LIZ = new C1008820cFZ();
    public static final CommonFeedApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(CommonFeedApi.class);
        Intrinsics.checkNotNull(objCreate);
        LIZIZ = (CommonFeedApi) objCreate;
    }
}
