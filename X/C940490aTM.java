package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.appointment.api.LiveAppointmentApi;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.services.RetrofitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aTM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940490aTM {
    public static final /* synthetic */ C940490aTM LIZ = new C940490aTM();

    public static LiveAppointmentApi LIZ() {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(LiveAppointmentApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (LiveAppointmentApi) objCreate;
    }
}
