package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.sticker.longvideo.LVideoAppointmentApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411100FxR {
    public static final /* synthetic */ C411100FxR LIZ = new C411100FxR();

    public static LVideoAppointmentApi LIZ() {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LVideoAppointmentApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LVideoAppointmentApi) objCreate;
    }
}
