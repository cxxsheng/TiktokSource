package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.horizon.presenter.IHorizonPresenterRegistry;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02vV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C786602vV {
    public static final /* synthetic */ C786602vV LIZ = new C786602vV();
    public static final Set<IHorizonPresenterRegistry> LIZIZ;

    static {
        ServiceManager.get();
        Set<IHorizonPresenterRegistry> setCom_ss_android_ugc_aweme_horizon_presenter_IHorizonPresenterRegistry = MonsterSingleTon.com_ss_android_ugc_aweme_horizon_presenter_IHorizonPresenterRegistry(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_horizon_presenter_IHorizonPresenterRegistry, "getServices(...)");
        LIZIZ = setCom_ss_android_ugc_aweme_horizon_presenter_IHorizonPresenterRegistry;
    }
}
