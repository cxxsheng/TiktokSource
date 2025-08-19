package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.payment.request.ContentPayProductGetRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u2Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692590u2Q {
    public static final /* synthetic */ C1692590u2Q LIZ = new C1692590u2Q();
    public static final ContentPayProductGetRequest LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(ContentPayProductGetRequest.class);
        Intrinsics.checkNotNull(objCreate);
        LIZIZ = (ContentPayProductGetRequest) objCreate;
    }
}
