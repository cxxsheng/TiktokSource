package X;

import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.api.PadMLVideoChannelApi;
import com.ss.android.ugc.core.fastloader.FastLoaderManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20293514Ly {
    public static final /* synthetic */ C20293514Ly LIZ = new C20293514Ly();
    public static final PadMLVideoChannelApi LIZIZ;

    static {
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ);
        FastLoaderManager fastLoaderManager = FastLoaderManager.INSTANCE;
        C20292914Ls c20292914Ls = new C20292914Ls();
        fastLoaderManager.getClass();
        Object objCreate = iBuilderCreateBuilder.addInterceptor(FastLoaderManager.LIZ(c20292914Ls)).build().create(PadMLVideoChannelApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (PadMLVideoChannelApi) objCreate;
    }
}
