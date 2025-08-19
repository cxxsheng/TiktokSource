package X;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabDismissManager;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10MZ, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10MZ extends AbstractC2262411Da8 implements IProfileTabVisibleListener {
    public InterfaceC19288210Rh q;
    public IProfileTabManager r;

    @Override // X.AbstractC2262411Da8
    public final void HV(boolean z) {
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return false;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab/ui/ProfileTabMergeGuideFragment";
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileTabMergeGuideFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return true;
    }

    @Override // X.AbstractC19287710Rc
    public final int j7() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 320, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void IV() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_name", this.d);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tab_change_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.ui.ProfileTabMergeGuideFragment", "com.ss.android.ugc.aweme.profile.tab.ui.ProfileTabMergeGuideFragment", "mobProfileTabChangeGuideClick", "()V", "0");
        ConcurrentHashMap<String, Set<Integer>> concurrentHashMap = ProfileTabDismissManager.LIZ;
        String strLIZLLL = ProfileTabDismissManager.LIZLLL(this.f);
        if (strLIZLLL != null) {
            ProfileTabDismissManager.LIZIZ.put(strLIZLLL, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("tab_name", this.d);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("tab_change_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.ui.ProfileTabMergeGuideFragment", "com.ss.android.ugc.aweme.profile.tab.ui.ProfileTabMergeGuideFragment", "mobProfileTabChangeGuideShow", "()V", "0");
        }
    }

    @Override // X.AbstractC2262411Da8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f4742m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.upn);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.o = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapGridLayoutManager(getContext(), 3));
        }
        this.l = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), R.layout.__res_0x7f0d2ab2, viewGroup, false);
    }

    @Override // X.AbstractC2262411Da8, X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.d = data.LIZLLL;
        this.r = data.LJIJJ;
        this.q = data.LJIJI;
    }
}
