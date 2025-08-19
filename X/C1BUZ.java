package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1BUZ, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BUZ extends ViewModel implements InterfaceC2209661BTl {
    public FragmentTabHost a;
    public String b;
    public String d;
    public final List<InterfaceC2209471BSs> c = new CopyOnWriteArrayList();
    public int e = 0;
    public Bundle f = null;
    public boolean g = false;

    @Override // X.InterfaceC2209661BTl
    public final Bundle kc() {
        return this.f;
    }

    @Override // X.InterfaceC2209661BTl
    public final boolean xO() {
        return this.g;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.a = null;
        ((CopyOnWriteArrayList) this.c).clear();
    }

    @Override // X.InterfaceC2209661BTl
    public final void IV0(FragmentTabHost fragmentTabHost) {
        this.a = fragmentTabHost;
    }

    @Override // X.InterfaceC2209661BTl
    public final void vh0(Bundle bundle) {
        this.f = bundle;
    }

    @Override // X.InterfaceC2209661BTl
    public final void Ii1(Bundle bundle, String str) {
        Sa0(bundle, str, false);
    }

    @Override // X.InterfaceC2209661BTl
    public final void GW(String str, TabRouteConfig tabRouteConfig) {
        Sa0(C1BQP.LJIIIZ(tabRouteConfig), str, false);
    }

    @Override // X.InterfaceC2209661BTl
    public final void pV0(Bundle bundle, String str) {
        this.a.updateTabFragmentArgs(HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getTagForCurrentTabInMainPageFragment(this.a.getCurrentTabTag(), str), bundle);
    }

    @Override // X.InterfaceC2209661BTl
    public final void Sa0(Bundle bundle, String str, boolean z) {
        int i = this.e + 1;
        this.e = i;
        Yk1(str, z, i, false, bundle);
    }

    public void Yk1(final String str, final boolean z, final int i, final boolean z2, final Bundle bundle) {
        String str2;
        if (!TextUtils.equals("HOME", str)) {
            boolean z3 = JankDataManager.LJFF;
            C819780Vz3.LIZ().getClass();
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJ = false;
            c1259950imc.LJII = false;
            C1289400jY7.LIZ();
        }
        if (this.a == null && TextUtils.equals("HOME", str) && (str2 = this.d) == null) {
            this.b = str2;
            this.d = str;
        }
        if (this.a != null) {
            if (this.e > i) {
                return;
            }
            this.a.setCurrentTabByTag(HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getTagForCurrentTabInMainPageFragment(this.a.getCurrentTabTag(), str));
            this.b = this.d;
            this.d = str;
            Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
            while (it.hasNext()) {
                ((InterfaceC2209471BSs) it.next()).LJJLJLI(this.d, this.b, z, z2, bundle);
            }
            HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).afterTabChangedInMainPageFragment(str);
            this.g = true;
            return;
        }
        Worker.postMain(new Runnable() { // from class: X.1BUa
            @Override // java.lang.Runnable
            public final void run() {
                this.a.Yk1(str, z, i, z2, bundle);
            }
        });
    }
}
