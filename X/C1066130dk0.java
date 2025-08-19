package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.ad.comment.fragment.api.AdCommentApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066130dk0 {
    public static final /* synthetic */ C1066130dk0 LIZ = new C1066130dk0();
    public static final AdCommentApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ad.zijieapi.com").build().create(AdCommentApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (AdCommentApi) objCreate;
    }
}
