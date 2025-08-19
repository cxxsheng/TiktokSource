package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.comment.entertainment.EntertainmentCommentApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412190FzC {
    public static final /* synthetic */ C412190FzC LIZ = new C412190FzC();

    public static EntertainmentCommentApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(EntertainmentCommentApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (EntertainmentCommentApi) objCreate;
    }
}
