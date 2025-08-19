package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.poi.api.PoiCommentApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05mL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1494205mL {
    public static final /* synthetic */ C1494205mL LIZ = new C1494205mL();

    public static PoiCommentApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(PoiCommentApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (PoiCommentApi) objCreate;
    }
}
