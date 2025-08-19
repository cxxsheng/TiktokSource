package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.commerce.sdk.verify.api.VerifyApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047060dFF {
    public static final VerifyApi LIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com/").create(VerifyApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (VerifyApi) objCreate;
    }
}
