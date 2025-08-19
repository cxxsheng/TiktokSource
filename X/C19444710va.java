package X;

import Y.ACListenerS50S0200000_38;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19444710va extends FollowAndMessageBlock {
    public Function1<Object, Unit> L;

    @Override // com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock
    public final CharSequence LJIIZILJ() {
        if (!TextUtils.isEmpty("")) {
            return "";
        }
        return "发私信";
    }

    @Override // com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock, X.C19442610vF
    public final void LJ(User user) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(user, "user");
        if (this.d != null) {
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LIZIZ(this);
            Observer<C19312810aJ> mFollowerStatusChangedModelObserver = this.n;
            Intrinsics.checkNotNullExpressionValue(mFollowerStatusChangedModelObserver, "mFollowerStatusChangedModelObserver");
            iUserService.LJJJLL(mFollowerStatusChangedModelObserver);
        }
        this.d = user;
        int followStatus = user.getFollowStatus();
        int i = 1;
        if (this.d.getFollowerStatus() != 1) {
            i = 0;
        }
        LJIL(followStatus, i);
        this.a.setOnClickListener(new ACListenerS50S0200000_38(this, user, 18));
    }

    @Override // com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock, X.C19442610vF
    public final void LJIIJ(User user) throws Resources.NotFoundException {
        if (user != null && (user.getFollowStatus() == 2 || user.getFollowStatus() == 1)) {
            LJIIL();
            LJIJJLI(LJIJ(), "click");
        } else {
            super.LJIIJ(user);
        }
    }

    public C19444710va(FollowUserButton followUserButton, InterfaceC19442910vI interfaceC19442910vI) {
        super(followUserButton, interfaceC19442910vI);
    }

    @Override // com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock
    public final void LJIL(int i, int i2) throws Resources.NotFoundException {
        if (i != 1 && i != 2) {
            this.a.LJIIIZ(i, i2);
            return;
        }
        this.A = false;
        LJJI();
        LJIJJLI(LJIJ(), "show");
    }
}
