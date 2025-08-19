package X;

import Y.AObjectS175S0100000_38;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditViewV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10z2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19466110z2 extends RecyclerView.ViewHolder {
    public final LifecycleOwner a;
    public final String b;
    public final boolean c;
    public final ViewGroup d;
    public final FollowUserButton e;
    public final TextView f;
    public final ImageView g;
    public final AvatarImageWithVerify h;
    public final FrameLayout i;
    public final FrameLayout j;
    public final RemarkEditViewV2 k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public C10931049e f3968m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public InterfaceC1082820eAv q;
    public User r;
    public Pair<Boolean, String> s;

    public abstract void i2();

    public abstract String j2();

    public abstract int k2();

    public abstract int l2();

    public String m2() {
        return "";
    }

    public abstract void o2(User user);

    public abstract void p2(View view, User user);

    public void q2() {
    }

    public abstract void r2(View view, User user);

    public static boolean h2(User user) {
        if (user != null && !user.isCache && user != null && user.roomId > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC19466110z2(View view, FragmentActivity lifecycleOwner, String previousPage) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.a = lifecycleOwner;
        this.b = previousPage;
        this.c = false;
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_layout);
        FollowUserButton followUserButton = (FollowUserButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3o9_res_0x7f0ac0c0);
        C1065250dia.LJ(followUserButton);
        followUserButton.LIZ(R.drawable.__res_0x7f080ea7, R.drawable.__res_0x7f080eac, R.drawable.__res_0x7f080ea9);
        followUserButton.setUnFollowBgResId(R.drawable.__res_0x7f08528e);
        this.e = followUserButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.txt_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4l4_res_0x7f0ac68f);
        this.h = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_avatar);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ojh);
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bfc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mxc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (RemarkEditViewV2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lnb);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 336));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 338));
        this.p = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS869S0100000_38(this, 337));
        C556160Lkp.LIZ.LJJIIJ(C08CP.LIZ(new ALambdaS922S0100000_38(this, 423)), new AObjectS175S0100000_38(this, 83));
    }
}
