package X;

import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.collect.net.PoiFeedDetailCollectApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15qZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20687615qZ {
    @JvmStatic
    public static final PoiFeedDetailCollectApi LIZ() {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiFeedDetailCollectApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PoiFeedDetailCollectApi) objCreate;
    }
}
