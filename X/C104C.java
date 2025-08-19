package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api.TagDetailApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.104C, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C104C {
    public static final /* synthetic */ C104C LIZ = new C104C();
    public static final TagDetailApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").build().create(TagDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (TagDetailApi) objCreate;
    }
}
