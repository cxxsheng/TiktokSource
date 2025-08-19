package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.refactor.blocks.ActiveStatusCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.AvatarCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.BackGroundCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.FollowButtonCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.UserNameCellBlock;
import com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19463410yb extends AbstractC19463610yd<User> {
    public final String e;
    public final ViewGroup f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19463410yb(View view, Fragment fragment, String previousPage, RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter, boolean z) {
        super(view, fragment, new C19460210y5("other_following", previousPage, z), adapter);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.e = previousPage;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tgh);
        ViewGroup rootView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_layout);
        this.f = rootView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3o9_res_0x7f0ac0c0);
        C19460710yA<C19463010yX> c19460710yA = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C19464110yi c19464110yi = new C19464110yi();
        c19464110yi.LIZIZ = false;
        c19464110yi.LIZ = false;
        c19464110yi.LIZJ = !C3192015n.LIZ;
        C19460710yA.LIZIZ(c19460710yA, new AvatarCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c19464110yi, null));
        C19460710yA<C19463010yX> c19460710yA2 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0er_res_0x7f0aac23);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        C19460810yB c19460810yB = new C19460810yB();
        c19460810yB.LIZLLL = "other_following";
        C19460710yA.LIZIZ(c19460710yA2, new UserNameCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, c19460810yB));
        C19460710yA<C19463010yX> c19460710yA3 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        C19464710yo c19464710yo = new C19464710yo();
        c19464710yo.LIZ = UserActiveFetchScene.FOLLOWING_LIST_PULL;
        C19460710yA.LIZIZ(c19460710yA3, new ActiveStatusCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, c19464710yo));
        C19460710yA<C19463010yX> c19460710yA4 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        C19460710yA.LIZIZ(c19460710yA4, new UserTextLabelCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new C19461610yJ()));
        C19460710yA<C19463010yX> c19460710yA5 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.clf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        C19462310yQ c19462310yQ = new C19462310yQ();
        c19462310yQ.LIZ = 10;
        c19462310yQ.LIZIZ = 19;
        c19462310yQ.LIZLLL = 10;
        C19460710yA.LIZIZ(c19460710yA5, new FollowButtonCellBlock(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, c19462310yQ));
        C19460710yA<C19463010yX> c19460710yA6 = this.d;
        Intrinsics.checkNotNullExpressionValue(rootView, "rootView");
        C19460710yA.LIZIZ(c19460710yA6, new BackGroundCellBlock(rootView, new C19461910yM(), null));
        C19460710yA<C19463010yX> c19460710yA7 = this.d;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v_f_res_0x7f0a918b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        C19460710yA.LIZIZ(c19460710yA7, new C19462710yU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6));
    }
}
