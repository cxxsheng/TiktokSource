package X;

import Y.AObjectS163S0100000_25;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.homepage.api.IHomeTabService;
import com.ss.android.ugc.aweme.homepage.tab.HomeTabServiceImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BTA, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BTA implements IHomeTabService {
    public static final C1BTA LIZIZ = new C1BTA();
    public final /* synthetic */ IHomeTabService LIZ = HomeTabServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean A7() {
        return this.LIZ.A7();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final List<String> LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final C2307651FEi LIZLLL(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LIZLLL(tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJ(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ.LJ(task);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJFF(String businessId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ.LJFF(businessId, z, z2);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJI(Fragment owner, AObjectS163S0100000_25 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LJI(owner, observer);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJII(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZ.LJII(fragment);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIIIIZZ(String str) {
        return this.LIZ.LJIIIIZZ(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJIIIZ(FragmentActivity activity, String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJIIIZ(activity, businessId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIIJ(String tabId, String containerTabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(containerTabId, "containerTabId");
        return this.LIZ.LJIIJ(tabId, containerTabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJIIJJI(Fragment fragment, boolean z) {
        this.LIZ.LJIIJJI(fragment, z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJIILIIL(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ.LJIILIIL(task);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final Class<?> LJIILJJIL(Context context, String tabId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LJIILJJIL(context, tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJIILL(Boolean bool, String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ.LJIILL(bool, tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIILLIIL(String str) {
        return this.LIZ.LJIILLIIL(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJIIZILJ(String tabId, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LJIIZILJ(tabId, z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final int LJIJ(String containerTabId) {
        Intrinsics.checkNotNullParameter(containerTabId, "containerTabId");
        return this.LIZ.LJIJ(containerTabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final int LJIJI(String str) {
        return this.LIZ.LJIJI(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIJJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LJIJJ(tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJIJJLI(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LJIJJLI(tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJJ(LifecycleOwner owner, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LJJ(owner, observer);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJJI(String str) {
        return this.LIZ.LJJI(str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJJIFFI(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LJJIFFI(tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String LJJII(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LJJII(tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final void LJJIII() {
        this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final boolean LJJIIJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.LJJIIJ(tabId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final Fragment getFragment(Context context, String tabId, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.getFragment(context, tabId, str);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final String getTabId(int i) {
        return this.LIZ.getTabId(i);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeTabService
    public final int getTabPosition(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        return this.LIZ.getTabPosition(tabId);
    }
}
