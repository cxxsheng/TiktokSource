package X;

import android.content.ComponentCallbacks;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryUploadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class ComponentCallbacksC981340bXF extends AbstractC981210bX2 implements ComponentCallbacks {
    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        Lazy lazy = NearbyC2FeedMemoryUploadExp.LIZ;
        if (NearbyC2FeedMemoryUploadExp.LIZ(this.e)) {
            AppContextManager.INSTANCE.getApplicationContext().registerComponentCallbacks(this);
        }
        C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
        if (NearbyC2FeedMemoryDetailUploadExp.LIZ(this.e)) {
            InterfaceC973680bKt interfaceC973680bKt = this.a;
            InterfaceC980900bWX interfaceC980900bWXQy = this.b.Qy();
            C985260bdZ.LJFF = interfaceC973680bKt;
            C985260bdZ.LJ = interfaceC980900bWXQy;
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        Lazy lazy = NearbyC2FeedMemoryUploadExp.LIZ;
        if (NearbyC2FeedMemoryUploadExp.LIZ(this.e)) {
            AppContextManager.INSTANCE.getApplicationContext().unregisterComponentCallbacks(this);
        }
        C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
        if (NearbyC2FeedMemoryDetailUploadExp.LIZ(this.e)) {
            C985260bdZ.LJFF = null;
            C985260bdZ.LJ = null;
        }
        if (NearbyC2FeedMemoryDetailUploadExp.LIZIZ(this.e)) {
            C985260bdZ.LJI();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C981350bXG c981350bXG = new C981350bXG();
        Map<String, String> mapLIZ = C985230bdW.LIZ(this.a, this.b.Qy());
        NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
        c981350bXG.LIZLLL(mapLIZ, nearbyMonitorParameterType);
        c981350bXG.LIZJ("upload_type", "low_memory", nearbyMonitorParameterType);
        c981350bXG.report();
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onPause() {
        super.onPause();
        if (!this.c.isHidden() && this.c.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED) && this.f) {
            C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
            if (NearbyC2FeedMemoryDetailUploadExp.LIZIZ(this.e)) {
                C985260bdZ.LJI();
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onResume() {
        super.onResume();
        if (!this.c.isHidden() && this.c.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED) && this.f) {
            C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
            if (NearbyC2FeedMemoryDetailUploadExp.LIZIZ(this.e)) {
                C985260bdZ.LJFF();
            }
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP: ");
        Integer numValueOf = null;
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        super.handleResumeP(c1690660tzJ);
        C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
        if (NearbyC2FeedMemoryDetailUploadExp.LIZIZ(this.e) && c1690660tzJ != null && Integer.valueOf(c1690660tzJ.LIZ) != null && (i = c1690660tzJ.LIZ) != 1 && i != -1) {
            C985260bdZ.LJFF();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        boolean z;
        int i;
        int i2;
        int i3;
        super.handlePauseP(c1690660tzJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP: ");
        Integer numValueOf = null;
        if (c1690660tzJ != null) {
            numValueOf = Integer.valueOf(c1690660tzJ.LIZ);
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        Lazy lazy = NearbyC2FeedMemoryUploadExp.LIZ;
        if (this.e == NearbyPageType.TAB_GROUP_BUY && ((Number) NearbyC2FeedMemoryUploadExp.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z && c1690660tzJ != null && Integer.valueOf(c1690660tzJ.LIZ) != null && (i3 = c1690660tzJ.LIZ) != 1 && i3 != -1) {
            C981350bXG c981350bXG = new C981350bXG();
            Map<String, String> mapLIZ = C985230bdW.LIZ(this.a, this.b.Qy());
            NearbyMonitorParameterType nearbyMonitorParameterType = NearbyMonitorParameterType.CATEGORY;
            c981350bXG.LIZLLL(mapLIZ, nearbyMonitorParameterType);
            c981350bXG.LIZJ("upload_type", "change_tab", nearbyMonitorParameterType);
            c981350bXG.report();
        }
        C781130Udo c781130Udo = NearbyC2FeedMemoryDetailUploadExp.LIZ;
        if (NearbyC2FeedMemoryDetailUploadExp.LIZ(this.e) && c1690660tzJ != null && Integer.valueOf(c1690660tzJ.LIZ) != null && (i2 = c1690660tzJ.LIZ) != 1 && i2 != -1) {
            C985260bdZ.LJII("leave_tab");
        }
        if (NearbyC2FeedMemoryDetailUploadExp.LIZIZ(this.e) && c1690660tzJ != null && Integer.valueOf(c1690660tzJ.LIZ) != null && (i = c1690660tzJ.LIZ) != 1 && i != -1) {
            C985260bdZ.LJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentCallbacksC981340bXF(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
    }
}
