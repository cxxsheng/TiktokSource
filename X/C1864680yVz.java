package X;

import android.content.Context;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.TabSessionRootUI;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1864680yVz extends AbstractC1718970uiy {
    public static final C1864680yVz LIZ = new C1864680yVz();
    public static final String LIZIZ = "TabSession-Degrade";

    @Override // X.AbstractC1718970uiy
    public final String LIZJ() {
        return LIZIZ;
    }

    @Override // X.AbstractC1718970uiy
    public final boolean LIZLLL(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (((Boolean) ripsContext.LJI().get(Boolean.class, "is_im_reduction")).booleanValue() || PlatformAbility.LIZIZ.getTeen().isChildrenMode()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1718970uiy
    public final void LIZIZ(Context context, InterfaceC1721500un3 ripsJoin, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        ripsJoin.bindInternal(new TabSessionRootUI(ripsContext), R.id.xv1, TabSessionRootUI.class, TabSessionRootLogic.class, C1708080uRP.class);
    }
}
