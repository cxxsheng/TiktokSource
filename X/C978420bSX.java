package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.bizmodule.common.tabnotice.TabNoticeApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978420bSX {
    public static TabNoticeApi.ITabNoticeRetrofitApi LIZ() {
        List<Interceptor> list = TabNoticeApi.LIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(TabNoticeApi.LIZ);
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptors(arrayList).build().create(TabNoticeApi.ITabNoticeRetrofitApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (TabNoticeApi.ITabNoticeRetrofitApi) objCreate;
    }
}
