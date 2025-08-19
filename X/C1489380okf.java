package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0okf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489380okf {
    public static final /* synthetic */ C1489380okf LIZ = new C1489380okf();

    public static AlbumPageModel.PoiAlbumPageApi LIZ() {
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(AlbumPageModel.PoiAlbumPageApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (AlbumPageModel.PoiAlbumPageApi) objCreate;
    }
}
