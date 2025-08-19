package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected;

import X.C0PWP;
import X.C1621630sBy;
import X.C313670CBe;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class KtvRoomSelectedMusicViewHolder extends RecyclerView.ViewHolder {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final View D;
    public MusicPanel E;
    public boolean F;
    public final boolean G;
    public final boolean a;
    public final boolean b;
    public final String c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6749m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6750t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public final TextView j2() {
        return (TextView) this.q.getValue();
    }

    public final TextView k2() {
        return (TextView) this.r.getValue();
    }

    public final TextView l2() {
        return (TextView) this.i.getValue();
    }

    public final TextView m2() {
        return (TextView) this.f6749m.getValue();
    }

    public final View o2() {
        return (View) this.f.getValue();
    }

    public final TextView p2() {
        return (TextView) this.e.getValue();
    }

    public final HSImageView q2() {
        return (HSImageView) this.d.getValue();
    }

    public final View r2() {
        return (View) this.g.getValue();
    }

    public final boolean t2() {
        Boolean boolIsAnchor = C313670CBe.LJ().isAnchor();
        if (boolIsAnchor != null) {
            return boolIsAnchor.booleanValue();
        }
        return false;
    }

    public void s2() {
        int i = KtvOrderSongThemeManager.LIZ;
        KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJIILL, this.D);
        TextView textViewM2 = m2();
        Intrinsics.checkNotNullExpressionValue(textViewM2, "<get-musicUserName>(...)");
        int i2 = KtvOrderSongThemeManager.LIZ;
        KtvOrderSongThemeManager.LIZLLL(i2, textViewM2);
        m2().setMaxWidth(C1621630sBy.LIZJ(78.0f));
        TextView textViewL2 = l2();
        Intrinsics.checkNotNullExpressionValue(textViewL2, "<get-musicName>(...)");
        KtvOrderSongThemeManager.LIZLLL(10, textViewL2);
        TextView textViewP2 = p2();
        Intrinsics.checkNotNullExpressionValue(textViewP2, "<get-sequenceNum>(...)");
        KtvOrderSongThemeManager.LIZLLL(i2, textViewP2);
    }

    public final void v2(boolean z) {
        if (this.D.isShown() && this.D.isSelected() == z) {
            this.D.setSelected(!z);
        }
    }

    public final void u2(boolean z) {
        this.F = z;
        if (z) {
            TextView textViewJ2 = j2();
            if (textViewJ2 != null) {
                textViewJ2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e60));
            }
            TextView textViewJ22 = j2();
            if (textViewJ22 != null) {
                textViewJ22.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086f4c));
                return;
            }
            return;
        }
        TextView textViewJ23 = j2();
        if (textViewJ23 != null) {
            textViewJ23.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119e63));
        }
        TextView textViewJ24 = j2();
        if (textViewJ24 == null) {
            return;
        }
        textViewJ24.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086f4b));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomSelectedMusicViewHolder(View itemView) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        KtvContext.L1.getClass();
        this.a = C0PWP.LJIIIZ();
        this.b = C0PWP.LJIIIIZZ();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        this.c = (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) ? null : currentUserIdStr;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 463));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 462));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 455));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 464));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 448));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 451));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 449));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 447));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 452));
        this.f6749m = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 453));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 445));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 443));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 446));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 442));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 444));
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wk9);
        this.f6750t = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 461));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 459));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 457));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 458));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 460));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 456));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 450));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 465));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 466));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(itemView, 454));
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s5l);
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        this.G = KtvCommonSettingHelper.LIZ(null);
        s2();
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x028e A[PHI: r15
      0x028e: PHI (r15v2 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String) binds: [B:65:0x0133, B:63:0x012f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(int r21, com.bytedance.android.livesdk.message.model.MusicPanel r22) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder.i2(int, com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /* JADX WARN: Type inference failed for: r0v104, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(final com.bytedance.android.livesdk.message.model.MusicPanel r23, boolean r24, int r25, final X.InterfaceC649100PRh r26) {
        /*
            Method dump skipped, instructions count: 1441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder.h2(com.bytedance.android.livesdk.message.model.MusicPanel, boolean, int, X.0PRh):void");
    }
}
