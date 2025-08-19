package X;

import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.profile.jedi.aweme.AwemeListApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264011Dci {
    public static final /* synthetic */ C2264011Dci LIZ = new C2264011Dci();

    public static AwemeListApi LIZ() {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(AwemeListApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (AwemeListApi) objCreate;
    }
}
