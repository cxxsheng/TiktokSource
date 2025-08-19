package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZ1, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0XZ1 {
    public boolean a;
    public PandaMoles b;
    public User c;
    public C0XVG d;

    public abstract boolean LIZ();

    public abstract MoleInfo LJ();

    public abstract View LJIIIZ();

    public Integer LJIIJ() {
        return null;
    }

    public void LJIIL() {
    }

    public abstract void LJIILIIL();

    public void LJIILLIIL(PandaEventViewModel.PageVisibleChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJIIZILJ(float f, int i, int i2) {
    }

    public abstract void LJIJ();

    public void LJIJI(float f, int i) {
    }

    public final FragmentActivity LIZJ() {
        return LJFF().LJJIJIIJI();
    }

    public final User LIZLLL() {
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        return curUser;
    }

    public final PandaMoles LJFF() {
        PandaMoles pandaMoles = this.b;
        if (pandaMoles != null) {
            return pandaMoles;
        }
        Intrinsics.throwUninitializedPropertyAccessException("panda");
        return null;
    }

    public final C10TZ LJI() {
        return LJFF().LJJIZ();
    }

    public final BasePandaFragment LJII() {
        return LJI().LJIIL();
    }

    public final ProfileBubbleManager LJIIIIZZ() {
        return LJFF().LJJJJIZL();
    }

    public final C19348710g6 LJIIJJI() {
        return LJI().LJIJJ();
    }

    public final boolean LJIILJJIL() {
        return LJFF().LJJJLIIL();
    }

    public final boolean LJIILL() {
        return LJFF().LJJJLL();
    }

    public final <T extends C10TV> T LIZIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) LJFF().LJJIJ(clazz);
    }

    public void onEvent(TitleBarEvent event, User user) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C0XVI.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.c = null;
                    return;
                }
                return;
            }
            this.c = user;
            return;
        }
        this.c = user;
    }
}
