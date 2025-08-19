package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPPlayletApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411230Fxe {
    public static final /* synthetic */ C411230Fxe LIZ = new C411230Fxe();

    public static DPPPlayletApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(DPPPlayletApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (DPPPlayletApi) objCreate;
    }
}
