package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C800102xg {
    public static final /* synthetic */ C800102xg LIZ = new C800102xg();

    public static Set LIZ() {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_familiar_service_ISocialCommonBusinessInnerService = MonsterSingleTon.com_ss_android_ugc_aweme_familiar_service_ISocialCommonBusinessInnerService(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_familiar_service_ISocialCommonBusinessInnerService, "getServices(...)");
        return setCom_ss_android_ugc_aweme_familiar_service_ISocialCommonBusinessInnerService;
    }
}
