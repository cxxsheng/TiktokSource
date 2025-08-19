package X;

import Y.AConsumerS136S0100000_49;
import Y.AObserverS275S0100000_49;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E7N, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1E7N extends C1B2O implements InterfaceC1161490gDo {
    public Disposable l;
    public boolean p;
    public boolean r;

    /* renamed from: m, reason: collision with root package name */
    public int f4769m = -1;
    public String n = "HOME";
    public int o = -1;
    public boolean q = true;

    public abstract void BV();

    public abstract void EV(int i, boolean z);

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/base/fragment/BaseContainerFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseContainerFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        CV(3, false);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        Disposable disposable;
        super.onDestroyView();
        Disposable disposable2 = this.l;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.l) != null) {
            disposable.dispose();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.o == -1) {
            this.o = C1E7Q.LIZIZ.LIZLLL(dc());
        }
        if (this.f4769m == this.o && Intrinsics.areEqual(this.n, "HOME") && !this.r) {
            CV(3, true);
        }
    }

    public final void CV(int i, boolean z) {
        if (z == this.p) {
            return;
        }
        this.p = z;
        String tabName = dc();
        if (!this.p) {
            Map<String, Boolean> map = FrameTabReporter.LIZ;
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            FrameTabReporter.LJIILJJIL(tabName);
        } else {
            Map<String, Boolean> map2 = FrameTabReporter.LIZ;
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            FrameTabReporter.LJIIJ.put(tabName, Long.valueOf(SystemClock.elapsedRealtime()));
            if (this.q) {
                this.q = false;
                BV();
            }
        }
        EV(i, z);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(activity).Cl1(activity, new AObserverS275S0100000_49(this, 12));
            C0M1D.LIZ(activity).x7(new InterfaceC2209471BSs() { // from class: X.1E7O
                public final void LIZ(String str, String str2, boolean z, boolean z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toFragmentTag = ");
                    sb.append(str);
                    sb.append(", lastFragmentTag = ");
                    sb.append(str2);
                    ALog.d("BaseContainerFragment", StringBuilderCache.release(sb));
                    C1E7N c1e7n = this.a;
                    Intrinsics.checkNotNull(str);
                    c1e7n.getClass();
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c1e7n.n = str;
                    if (Intrinsics.areEqual(str2, "HOME")) {
                        C1E7N c1e7n2 = this.a;
                        if (c1e7n2.o == -1) {
                            c1e7n2.o = C1E7Q.LIZIZ.LIZLLL(c1e7n2.dc());
                        }
                        if (c1e7n2.f4769m == c1e7n2.o) {
                            this.a.CV(2, false);
                            return;
                        }
                    }
                    if (!Intrinsics.areEqual(str, "HOME")) {
                        return;
                    }
                    C1E7N c1e7n3 = this.a;
                    if (c1e7n3.o == -1) {
                        c1e7n3.o = C1E7Q.LIZIZ.LIZLLL(c1e7n3.dc());
                    }
                    if (c1e7n3.f4769m != c1e7n3.o) {
                        return;
                    }
                    this.a.CV(2, true);
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle2) {
                    LIZ(str, str2, z, z2);
                }
            });
            this.l = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 140), 78));
        }
    }
}
