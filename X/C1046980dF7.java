package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dF7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046980dF7 {
    public static final /* synthetic */ C1046980dF7 LIZ = new C1046980dF7();

    public static ECKolVideoListApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ecom.snssdk.com").build().create(ECKolVideoListApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ECKolVideoListApi) objCreate;
    }
}
