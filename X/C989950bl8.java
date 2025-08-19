package X;

import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.common.preload.BasePreloadService;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.experiment.NearbyGeckoPreloadOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.PreloadDiamondTask;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.task.TriggerAction;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989950bl8 extends BasePreloadService {
    public static final C989950bl8 LIZLLL = new C989950bl8();
    public static boolean LJ;

    @Override // X.InterfaceC989970blA
    public final void LIZIZ(Fragment fragment, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final String name() {
        return "gecko_preload";
    }

    public C989950bl8() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.IColdStartPreloadService
    public final void LIZJ() {
        LJIIIZ(TriggerAction.COLD_START);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.BasePreloadService
    public final boolean LJFF() {
        if ((!this.LIZ) && ((Boolean) NearbyGeckoPreloadOptExperiment.LIZ.getValue()).booleanValue() && !LJ) {
            return true;
        }
        return false;
    }

    public static void LJIIIZ(TriggerAction triggerAction) {
        try {
            PreloadDiamondTask.a.getClass();
            C990330blk.LIZLLL(triggerAction);
            LJ = true;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.com.pre1.GeckoPreloadTask", "pretem", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC989970blA
    public final void LJ(Fragment fragment, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        LJIIIZ(TriggerAction.INPAGE);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.common.preload.BasePreloadService
    public final boolean LJI(Fragment fragment, NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
        if (super.LJI(fragment, nearbyPageType) && !LJ && ((Boolean) NearbyGeckoPreloadOptExperiment.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
