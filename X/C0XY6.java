package X;

import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.popguide.TabPopGuideTrigger;
import com.ss.android.ugc.aweme.homepage.popguide.TabPopGuideVerifyResult;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XY6, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XY6 extends SimpleCustomPopViewTask {
    public boolean a;
    public C856600XcF b;
    public final C0XY7 c = new DialogShowingManager.OnGuideShowingListener() { // from class: X.0XY7
        @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
        public final void onGuideHide() {
            C1AS3.LIZIZ.LIZLLL("TabPopGuideTask", "onGuideHide or no show.");
            C856600XcF c856600XcF = this.a.b;
            if (c856600XcF != null) {
                c856600XcF.LIZIZ();
            }
        }

        @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
        public final void onGuideShow() {
            C1AS3.LIZIZ.LIZLLL("TabPopGuideTask", "onGuideShow");
            C856600XcF c856600XcF = this.a.b;
            if (c856600XcF != null) {
                c856600XcF.LJ();
            }
        }
    };

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.b = wrapper;
        if (!this.a) {
            DialogShowingManager.Companion.getInstance(context.LIZ).addHomePageControllerGuidePanelShowingListener(this.c);
            this.a = true;
        }
        TabPopGuideTrigger tabPopGuideTrigger = TabPopGuideTrigger.LIZ;
        tabPopGuideTrigger.getClass();
        C0XY4 c0xy4 = (C0XY4) PopViewManager.LIZLLL(C0LNW.LIZ(tabPopGuideTrigger));
        if (c0xy4 == null) {
            wrapper.LIZIZ();
        } else {
            c0xy4.LIZ.LIZ(wrapper);
        }
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        C1AS3 c1as3 = C1AS3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPopViewStateChanged ");
        sb.append(fromState);
        sb.append(" -> ");
        sb.append(toState);
        sb.append('.');
        c1as3.LIZLLL("TabPopGuideTask", StringBuilderCache.release(sb));
        TabPopGuideTrigger tabPopGuideTrigger = TabPopGuideTrigger.LIZ;
        tabPopGuideTrigger.getClass();
        C0XY4 c0xy4 = (C0XY4) PopViewManager.LIZLLL(C0LNW.LIZ(tabPopGuideTrigger));
        if (c0xy4 == null) {
            return;
        }
        int i = C0XYG.LIZ[toState.ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        c0xy4.LIZIZ.LIZIZ(TabPopGuideVerifyResult.INTERCEPT_BY_POPVIEW);
    }
}
