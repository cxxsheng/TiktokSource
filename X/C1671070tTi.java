package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671070tTi {
    public static final /* synthetic */ C1671070tTi LIZ = new C1671070tTi();

    public static SubtitleAndTranslationApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(SubtitleAndTranslationApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (SubtitleAndTranslationApi) objCreate;
    }
}
