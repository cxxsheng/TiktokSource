package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.detail_page_panel.api.DPPLongVideoApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411210Fxc {
    public static final /* synthetic */ C411210Fxc LIZ = new C411210Fxc();

    public static DPPLongVideoApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(DPPLongVideoApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (DPPLongVideoApi) objCreate;
    }
}
