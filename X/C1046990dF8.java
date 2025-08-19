package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.feed.video.CommerceInnerVideoApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dF8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046990dF8 {
    public static final /* synthetic */ C1046990dF8 LIZ = new C1046990dF8();

    public static CommerceInnerVideoApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ecom.snssdk.com").build().create(CommerceInnerVideoApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CommerceInnerVideoApi) objCreate;
    }
}
