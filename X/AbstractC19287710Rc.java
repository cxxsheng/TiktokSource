package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;

/* renamed from: X.10Rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19287710Rc extends AmeBaseFragment implements InterfaceC19282210Oz, InterfaceC1324000kRv, InterfaceC19287810Rd, LazyFragmentPagerAdapter.Laziable, InterfaceC19280110Oe, InterfaceC19287510Ra {
    public boolean c;
    public String d;
    public String e;
    public boolean g;
    public WeakReference<InterfaceC19287510Ra> k;
    public int f = -1;
    public String h = "";
    public String j = "";

    public boolean AV(int i) {
        return false;
    }

    public boolean BV(User user) {
        return false;
    }

    public void CV(int i) {
    }

    public void EV(boolean z) {
    }

    public void FV(boolean z) {
    }

    public void GV(boolean z) {
    }

    public void LLFF(int i, int i2, int i3, int i4) {
    }

    public abstract void LLLLZLL();

    public void LLZZZZ(int i) {
    }

    @Override // X.InterfaceC19280110Oe
    public void Mr() {
    }

    public void Od() {
    }

    @Override // X.InterfaceC19280110Oe
    public void Zs() {
    }

    public void cN() {
    }

    @Override // X.InterfaceC19280110Oe
    public void fe(C19290510Se c19290510Se) {
    }

    @Override // X.InterfaceC19280110Oe
    public void gG(Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileListFragment";
    }

    public void h9(C1050920dLT c1050920dLT) {
    }

    public void hh() {
    }

    public void i1(boolean z) {
    }

    public abstract boolean isEmpty();

    public /* synthetic */ int j7() {
        return 0;
    }

    public void kc1() {
        this.c = true;
    }

    public void qF0(String str, String str2) {
    }

    @Override // X.InterfaceC19280110Oe
    public void setAweme(Aweme aweme) {
    }

    public void vz(FollowStatus followStatus, User user) {
    }

    public void wV(int i, int i2) {
    }

    public void xV() {
    }

    @Override // X.InterfaceC19280110Oe
    public void xv(C19286210Qn c19286210Qn) {
    }

    public void zV(Boolean bool) {
    }

    public void clearData() {
        this.h = "";
        this.j = "";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.k = null;
    }

    @Override // X.InterfaceC19287510Ra
    public final C565660M0j qq() {
        WeakReference<InterfaceC19287510Ra> weakReference = this.k;
        if (weakReference != null && weakReference.get() != null) {
            return this.k.get().qq();
        }
        return null;
    }

    public void W(User user) {
        if (user != null) {
            this.h = user.getUid();
            this.j = user.getSecUid();
        }
    }

    public final <T extends IAbility> T uV(Class<T> cls) {
        C788130Up6.LIZ.getClass();
        return (T) C788130Up6.LJFF(cls, this);
    }

    public void updateAweme(Aweme aweme, boolean z) {
        if (!z) {
            clearData();
        }
    }

    public void vV(C10P5 c10p5, boolean z, int i) {
        this.f = i;
        this.g = c10p5.LIZ;
        User user = c10p5.LIZIZ;
        if (user != null) {
            this.h = user.getUid();
            this.j = user.getSecUid();
        }
    }
}
