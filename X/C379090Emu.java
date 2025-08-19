package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Emu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379090Emu {
    public static final /* synthetic */ C379090Emu LIZ = new C379090Emu();

    public static CoCreateApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(CoCreateApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CoCreateApi) objCreate;
    }
}
