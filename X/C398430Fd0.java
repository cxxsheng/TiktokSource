package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fd0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398430Fd0 {
    public static final /* synthetic */ C398430Fd0 LIZ = new C398430Fd0();

    public static DanmakuApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(DanmakuApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (DanmakuApi) objCreate;
    }
}
