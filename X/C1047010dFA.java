package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.net.ECVideoMallApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047010dFA {
    public static final /* synthetic */ C1047010dFA LIZ = new C1047010dFA();

    public static ECVideoMallApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://ecom.ecombdapi.com").build().create(ECVideoMallApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ECVideoMallApi) objCreate;
    }
}
