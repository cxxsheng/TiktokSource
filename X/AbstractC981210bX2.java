package X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2HalfScreenComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC981210bX2 implements InterfaceC988370bia {
    public final InterfaceC973680bKt a;
    public final InterfaceC980940bWb b;
    public final C1B2O c;
    public final C990460blx d;
    public final NearbyPageType e;
    public boolean f;
    public boolean g;
    public View h;

    @Override // X.InterfaceC988370bia
    public void LIZ(C987560bhH event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC989880bl1
    public void LJI(View view) {
    }

    public boolean LJIILL() {
        return this instanceof NearbyC2HalfScreenComponent;
    }

    @Override // X.InterfaceC988370bia
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC988370bia
    public void onCreate() {
    }

    @Override // X.InterfaceC988370bia
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }

    @Override // X.InterfaceC988370bia
    public void onDestroy() {
    }

    @Override // X.InterfaceC988370bia
    public final void onStart() {
    }

    public final Context LJIILIIL() {
        return this.c.getContext();
    }

    @Override // X.InterfaceC988370bia
    public void onDestroyView() {
        if (LJIILL()) {
            C1002590c5W.LIZ(this.e).register(this);
        }
    }

    @Override // X.InterfaceC988370bia
    public void onPause() {
        if (!this.c.isHidden() && this.c.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED) && this.f) {
            LIZIZ(new C981220bX3(NearbyPageLifecycleType.NORMAL));
        }
    }

    @Override // X.InterfaceC988370bia
    public void onResume() {
        if (!this.c.isHidden() && this.c.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED) && this.f) {
            LIZJ(new C981220bX3(NearbyPageLifecycleType.NORMAL));
        }
    }

    @Override // X.InterfaceC988370bia
    public void onStop() {
        if (!this.c.isHidden() && this.c.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED) && this.f) {
            LJIILJJIL(new C981220bX3(NearbyPageLifecycleType.NORMAL));
        }
    }

    @Override // X.InterfaceC988370bia
    public void handlePageResume(boolean z) {
        this.f = true;
    }

    @Override // X.InterfaceC988370bia
    public void handlePageStop(boolean z) {
        this.f = false;
    }

    @Override // X.InterfaceC988370bia
    public void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append(" handleNearbyPause fromType ");
        sb.append(params.LIZ);
        sb.append(' ');
        CrashlyticsWrapper.log("NearbyC2Component", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC988370bia
    public void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getName());
        sb.append(" handleNearbyResume fromType ");
        sb.append(params.LIZ);
        sb.append(' ');
        CrashlyticsWrapper.log("NearbyC2Component", StringBuilderCache.release(sb));
    }

    public void LJIILJJIL(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" handleNearbyStop fromType");
        sb.append(params.LIZ);
        sb.append(' ');
        CrashlyticsWrapper.log("NearbyC2Component", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    @Override // X.InterfaceC988370bia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handlePauseP(X.C1690660tzJ r4) {
        /*
            r3 = this;
            r0 = 0
            r3.f = r0
            X.1B2O r0 = r3.c
            boolean r0 = r0.isHidden()
            if (r0 != 0) goto L38
            X.1B2O r0 = r3.c
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.STARTED
            boolean r0 = r1.isAtLeast(r0)
            if (r0 == 0) goto L38
            if (r4 == 0) goto L43
            int r0 = r4.LIZ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L43
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L39
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r1 = com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType.TOP_TAB
        L30:
            X.0bX3 r0 = new X.0bX3
            r0.<init>(r1)
            r3.LIZIZ(r0)
        L38:
            return
        L39:
            int r1 = r2.intValue()
            r0 = 4
            if (r1 != r0) goto L43
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r1 = com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType.BOTTOM_TAB
            goto L30
        L43:
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r1 = com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType.UNKNOWN
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC981210bX2.handlePauseP(X.0tzJ):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    @Override // X.InterfaceC988370bia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleResumeP(X.C1690660tzJ r4) {
        /*
            r3 = this;
            r0 = 1
            r3.f = r0
            X.1B2O r0 = r3.c
            boolean r0 = r0.isHidden()
            if (r0 != 0) goto L40
            X.1B2O r0 = r3.c
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.STARTED
            boolean r0 = r1.isAtLeast(r0)
            if (r0 == 0) goto L40
            boolean r0 = r3.f
            if (r0 == 0) goto L40
            if (r4 == 0) goto L4b
            int r0 = r4.LIZ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L4b
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L41
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r1 = com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType.TOP_TAB
        L34:
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r0 = com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType.UNKNOWN
            if (r1 == r0) goto L40
            X.0bX3 r0 = new X.0bX3
            r0.<init>(r1)
            r3.LIZJ(r0)
        L40:
            return
        L41:
            int r1 = r2.intValue()
            r0 = 4
            if (r1 != r0) goto L4b
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r1 = com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType.BOTTOM_TAB
            goto L34
        L4b:
            com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType r1 = com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType.UNKNOWN
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC981210bX2.handleResumeP(X.0tzJ):void");
    }

    @Override // X.InterfaceC988370bia
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = view;
        if (LJIILL()) {
            C1002590c5W.LIZ(this.e).register(this);
        }
    }

    public AbstractC981210bX2(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.a = nearbyC2Context;
        this.b = pageAbility;
        this.c = nearbyC2Context.getFragment();
        this.d = nearbyC2Context.getLifecycleOwner();
        this.e = nearbyC2Context.getPageType();
    }
}
