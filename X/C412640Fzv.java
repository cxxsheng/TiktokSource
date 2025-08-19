package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.hotspot.feedconfig.medium.MediumApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412640Fzv {
    public static final /* synthetic */ C412640Fzv LIZ = new C412640Fzv();
    public static final MediumApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(MediumApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (MediumApi) objCreate;
    }
}
