package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.playlet.tab.ug.PlayletWidgetUgTaskApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412300FzN {
    public static final /* synthetic */ C412300FzN LIZ = new C412300FzN();

    public static PlayletWidgetUgTaskApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletWidgetUgTaskApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PlayletWidgetUgTaskApi) objCreate;
    }
}
