package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411020FxJ {
    public static final BrowseRecordApi LIZ;

    static {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(BrowseRecordApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (BrowseRecordApi) objCreate;
    }
}
