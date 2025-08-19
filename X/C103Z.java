package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.playlet.api.PlayletTabFeedApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103Z, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103Z {
    public static final /* synthetic */ C103Z LIZ = new C103Z();
    public static final PlayletTabFeedApi LIZIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PlayletTabFeedApi.class);
        Intrinsics.checkNotNull(objCreate);
        LIZIZ = (PlayletTabFeedApi) objCreate;
    }
}
