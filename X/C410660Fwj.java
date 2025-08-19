package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.newmedia.eplatform.api.EPlatformApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410660Fwj {
    public static final EPlatformApi LIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(EPlatformApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (EPlatformApi) objCreate;
    }
}
