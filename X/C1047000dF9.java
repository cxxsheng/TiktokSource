package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.net.ICommentListApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dF9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047000dF9 {
    public static final /* synthetic */ C1047000dF9 LIZ = new C1047000dF9();

    public static ICommentListApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ecom.snssdk.com").build().create(ICommentListApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ICommentListApi) objCreate;
    }
}
