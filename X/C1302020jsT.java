package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302020jsT {
    public static final /* synthetic */ C1302020jsT LIZ = new C1302020jsT();

    public static FlashMobDetailApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FlashMobDetailApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FlashMobDetailApi) objCreate;
    }
}
