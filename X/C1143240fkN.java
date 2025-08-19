package X;

import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.goldbooster.api.LuckyCatApi;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143240fkN {
    public static final /* synthetic */ C1143240fkN LIZ = new C1143240fkN();

    public static LuckyCatApi LIZ(String str) {
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            Intrinsics.checkNotNull(str);
            Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.create(str).create(LuckyCatApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (LuckyCatApi) objCreate;
        }
        Object objCreate2 = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(GoldBoosterKtxKt.LIZ).create(LuckyCatApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate2, "create(...)");
        return (LuckyCatApi) objCreate2;
    }
}
