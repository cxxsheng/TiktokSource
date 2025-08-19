package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileMyPager;
import com.ss.android.ugc.aweme.profile.panda.PandaProfileUserPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19291110Sk extends C10TV implements InterfaceC2263281DbX, InterfaceC565670M0k, InterfaceC19291210Sl {
    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaAbilityStore";
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return null;
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // X.InterfaceC2263281DbX
    public final C19290610Sf fh0() {
        return LJJIL();
    }

    @Override // X.InterfaceC2263281DbX
    public final Aweme FV0() {
        C10TZ c10tzLJJIZ = LJJIZ();
        c10tzLJJIZ.getClass();
        PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) c10tzLJJIZ.LIZLLL(PandaProfileUserPager.class);
        if (pandaProfileUserPager != null) {
            return pandaProfileUserPager.j;
        }
        return null;
    }

    @Override // X.InterfaceC2263281DbX
    public final void u00() {
        if (LJJJLIIL()) {
            return;
        }
        LJJJIL().AV("PostUnLoginGuideComponent_onUserLogin", false, null);
    }

    @Override // X.InterfaceC19291210Sl
    public final void oc1() {
        if (LJJJLIIL()) {
            PandaProfileMyPager pandaProfileMyPager = (PandaProfileMyPager) LJJIJ(PandaProfileMyPager.class);
            if (pandaProfileMyPager != null) {
                pandaProfileMyPager.oc1();
                return;
            }
            return;
        }
        PandaProfileUserPager pandaProfileUserPager = (PandaProfileUserPager) LJJIJ(PandaProfileUserPager.class);
        if (pandaProfileUserPager == null) {
            return;
        }
        pandaProfileUserPager.oc1();
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C565660M0j c565660M0jLJJJJI = LJJJJI();
        if (c565660M0jLJJJJI != null) {
            c565660M0jLJJJJI.LIZ(InterfaceC2263281DbX.class, this, LJJJIL());
        }
        C565660M0j c565660M0jLJJJJI2 = LJJJJI();
        if (c565660M0jLJJJJI2 != null) {
            c565660M0jLJJJJI2.LIZ(InterfaceC19291210Sl.class, this, LJJJIL());
            return null;
        }
        return null;
    }
}
