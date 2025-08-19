package X;

import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.privacy.commonpanel.CommonPanelApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316330kFY {
    public static final /* synthetic */ C1316330kFY LIZ = new C1316330kFY();

    public static CommonPanelApi LIZ() {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(CommonPanelApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CommonPanelApi) objCreate;
    }
}
