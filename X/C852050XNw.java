package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.RecentlyUser;
import com.ss.android.ugc.aweme.sidebar.component.recentlyuser.liveanim.LiveAnimatorManager;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852050XNw extends RecyclerView.ViewHolder {
    public final FrameLayout a;
    public final DuxBadgeView b;
    public final View c;
    public C10930049d d;
    public final SmartCircleImageView e;
    public final DuxTextView f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;
    public RecentlyUser j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C852040XNv f2438m;

    public final LiveAnimatorManager h2() {
        return (LiveAnimatorManager) this.h.getValue();
    }

    public final void i2() {
        this.i = false;
        h2().LIZ = null;
        h2().LIZ();
        InterfaceC829820Wa9 interfaceC829820Wa9 = this.f2438m.b;
        if (interfaceC829820Wa9 != null) {
            interfaceC829820Wa9.LJJJJZ((C852080XNz) this.k.getValue());
        }
    }

    public final void j2(boolean z) {
        if (z) {
            View view = this.c;
            if (view != null) {
                view.setBackground((Drawable) this.g.getValue());
            }
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            this.b.setVisibility(0);
            return;
        }
        View view3 = this.c;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        this.b.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C852050XNw(View itemView, C852040XNv c852040XNv) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f2438m = c852040XNv;
        this.a = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bfc);
        DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        this.b = duxBadgeView;
        if (HomeSideBarUiStyle.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vrj);
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.an7);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osw);
        this.f = duxTextView;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(itemView, c852040XNv, 97));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(623));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 766));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 765));
        C1258404pP.LIZJ(itemView, new ALambdaS243S0300000_20(c852040XNv, this, itemView, 24));
        Context context = duxTextView.getContext();
        if (c852040XNv.c) {
            i = R.color.__res_0x7f060e04;
        } else {
            i = R.color.__res_0x7f060e05;
        }
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        if (HomeSideBarUiStyle.LIZ() && c852040XNv.d.LIZIZ() > 0) {
            duxTextView.setMaxWidth(DuxUnitExtensionKt.dp2px(c852040XNv.d.LIZIZ() - 4));
        }
        if (duxBadgeView != null) {
            duxBadgeView.setMode(1);
        }
        C849930XFs c849930XFs = C849930XFs.LIZ;
        c849930XFs.LIZ(duxTextView, c849930XFs.LIZJ().LIZIZ());
        c849930XFs.LIZLLL(duxBadgeView);
    }
}
