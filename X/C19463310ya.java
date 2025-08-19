package X;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.refactor.blocks.ActiveStatusCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.AvatarCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.BackGroundCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.FollowButtonCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.FollowerListUserLabelCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.UserNameCellBlock;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19463310ya extends AbstractC19463610yd<User> {
    public final TextView e;

    @Override // X.AbstractC19463610yd
    public final void h2() {
        this.d.LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19463310ya(View view, LifecycleOwner lifecycleOwner, String previousPage, C19463510yc adapter, boolean z) {
        super(view, lifecycleOwner, new C19460210y5("other_fans", previousPage, z), adapter);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C19460710yA<C19463010yX> c19460710yA = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C19464110yi c19464110yi = new C19464110yi();
        c19464110yi.LIZIZ = false;
        c19464110yi.LIZ = false;
        c19464110yi.LIZJ = true;
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter2 = this.c;
        Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.adapter.FollowerListAdapter");
        c19464110yi.LIZLLL = ((AbstractC19463110yY) adapter2).A;
        C19460710yA.LIZIZ(c19460710yA, new AvatarCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, c19464110yi, null));
        C19460710yA<C19463010yX> c19460710yA2 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0er_res_0x7f0aac23);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        C19460810yB c19460810yB = new C19460810yB();
        c19460810yB.LIZLLL = "other_fans";
        C19460710yA.LIZIZ(c19460710yA2, new UserNameCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, c19460810yB));
        C19460710yA<C19463010yX> c19460710yA3 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        C19464710yo c19464710yo = new C19464710yo();
        c19464710yo.LIZ = UserActiveFetchScene.FOLLOWER_LIST_PULL;
        C19460710yA.LIZIZ(c19460710yA3, new ActiveStatusCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, c19464710yo));
        C19460710yA<C19463010yX> c19460710yA4 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        C19461610yJ c19461610yJ = new C19461610yJ();
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter3 = this.c;
        Intrinsics.checkNotNull(adapter3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.adapter.FollowerListAdapter");
        c19461610yJ.LIZIZ = ((AbstractC19463110yY) adapter3).A;
        c19461610yJ.LIZJ = new ALambdaS869S0100000_38(this, 280);
        C19460710yA.LIZIZ(c19460710yA4, new FollowerListUserLabelCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, c19461610yJ));
        C19460710yA<C19463010yX> c19460710yA5 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        C19462310yQ c19462310yQ = new C19462310yQ();
        c19462310yQ.LIZ = 11;
        c19462310yQ.LIZIZ = 19;
        c19462310yQ.LIZLLL = 26;
        c19462310yQ.LJFF = !C19362310iI.LIZIZ.LJIIIIZZ() || RelationService.INSTANCE.abService().LJIIJ();
        C19460710yA.LIZIZ(c19460710yA5, new FollowButtonCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, c19462310yQ));
        C19460710yA<C19463010yX> c19460710yA6 = this.d;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C19461910yM c19461910yM = new C19461910yM();
        RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter4 = this.c;
        Intrinsics.checkNotNull(adapter4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.adapter.FollowerListAdapter");
        c19461910yM.LIZ = ((AbstractC19463110yY) adapter4).A;
        C19460710yA.LIZIZ(c19460710yA6, new BackGroundCellBlock(itemView, c19461910yM, null));
        C19460710yA<C19463010yX> c19460710yA7 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_f_res_0x7f0a918b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        C19460710yA.LIZIZ(c19460710yA7, new C19462710yU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7));
    }
}
