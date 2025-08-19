package X;

import Y.AComparatorS55S0000000_1;
import com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C796402x5 {
    public static final List<IBizPlayControllerRegistry> LIZ;
    public static final /* synthetic */ C796402x5 LIZIZ = new C796402x5();

    static {
        ServiceManager.get();
        Set setCom_bytedance_android_horizon_presenter_playcontrol_IBizPlayControllerRegistry = MonsterSingleTon.com_bytedance_android_horizon_presenter_playcontrol_IBizPlayControllerRegistry(true);
        Intrinsics.checkNotNullExpressionValue(setCom_bytedance_android_horizon_presenter_playcontrol_IBizPlayControllerRegistry, "ServiceManager.get().get…gistry::class.java, true)");
        LIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(setCom_bytedance_android_horizon_presenter_playcontrol_IBizPlayControllerRegistry, new AComparatorS55S0000000_1(2)));
    }
}
