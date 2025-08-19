package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07VX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07VX implements C07PL {
    public final IPaidSceneScope a;
    public final String b;
    public TextView c;
    public TextView d;
    public ViewGroup e;
    public TextView f;
    public TextView g;
    public ViewGroup h;
    public TextView i;
    public SmartImageView j;
    public TextView k;
    public SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f1263m;
    public GridLayout n;
    public TextView o;
    public boolean p;
    public boolean q;
    public C07UP r;
    public final FragmentActivity s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f1264t;
    public Function1<? super Map<String, String>, Unit> u;
    public Function1<? super Bundle, Unit> v;
    public HSImageView w;
    public HSImageView x;

    @Override // X.C07PL
    public final void bo0() {
    }

    @Override // X.C07PL
    public final void onEnter() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07PL
    public final void ya(int i, int i2, int i3) {
    }

    @Override // X.C07PL
    public final void uM() {
        ViewGroup viewGroup = this.f1264t;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
    }

    public final Room LIZ() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
            return interfaceC1162204ZtLIZIZ.getValue();
        }
        return null;
    }

    @Override // X.C07PL
    public final View getView() {
        ViewGroup viewGroup = this.f1264t;
        if (viewGroup == null) {
            return new FrameLayout(this.a.getPaidScopeDataProvider().getActivityContext());
        }
        return viewGroup;
    }

    @Override // X.C07PL
    public final void logTempMaskShow() {
        this.a.getSceneContext().el1().setValue(Long.valueOf(System.currentTimeMillis()));
        InterfaceC1910507To interfaceC1910507ToLJI = C1915807Vp.LJI(this.a);
        if (interfaceC1910507ToLJI != null) {
            interfaceC1910507ToLJI.Pk1();
        }
    }

    public C07VX(IPaidSceneScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubScribeRoomPreviewMaskView[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scope.getSceneEnum());
        sb.append("][");
        sb.append(scope.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.r = new C07UP();
        this.s = scope.getPaidScopeDataProvider().getActivityContext();
    }

    @Override // X.C07PL
    public final void setUIInfo(C07UP uiInfo) throws Throwable {
        ViewGroup viewGroup;
        HSImageView hSImageView;
        HSImageView hSImageView2;
        TextView textView;
        TextView textView2;
        ViewGroup viewGroup2;
        TextView textView3;
        TextView textView4;
        ViewGroup viewGroup3;
        TextView textView5;
        SmartImageView smartImageView;
        TextView textView6;
        TextView textView7;
        SmartImageView smartImageView2;
        GridLayout gridLayout;
        Intrinsics.checkNotNullParameter(uiInfo, "uiInfo");
        if (!this.p) {
            TextView textView8 = null;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.s), R.layout.__res_0x7f0d4186, null, true);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                viewGroup = null;
            }
            this.f1264t = viewGroup;
            if (viewGroup != null) {
                hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b1r);
            } else {
                hSImageView = null;
            }
            this.w = hSImageView;
            ViewGroup viewGroup4 = this.f1264t;
            if (viewGroup4 != null) {
                hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.b1p);
            } else {
                hSImageView2 = null;
            }
            this.x = hSImageView2;
            ViewGroup viewGroup5 = this.f1264t;
            if (viewGroup5 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.uev);
            } else {
                textView = null;
            }
            this.c = textView;
            ViewGroup viewGroup6 = this.f1264t;
            if (viewGroup6 != null) {
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.qgn);
            } else {
                textView2 = null;
            }
            this.d = textView2;
            ViewGroup viewGroup7 = this.f1264t;
            if (viewGroup7 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.sqn);
            }
            ViewGroup viewGroup8 = this.f1264t;
            if (viewGroup8 != null) {
                viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.kd__res_0x7f0a46c2);
            } else {
                viewGroup2 = null;
            }
            this.e = viewGroup2;
            ViewGroup viewGroup9 = this.f1264t;
            if (viewGroup9 != null) {
                textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.hor);
            } else {
                textView3 = null;
            }
            this.f = textView3;
            ViewGroup viewGroup10 = this.f1264t;
            if (viewGroup10 != null) {
                textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.hob);
            } else {
                textView4 = null;
            }
            this.g = textView4;
            ViewGroup viewGroup11 = this.f1264t;
            if (viewGroup11 != null) {
                viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id._0ib_res_0x7f0aacb7);
            } else {
                viewGroup3 = null;
            }
            this.h = viewGroup3;
            ViewGroup viewGroup12 = this.f1264t;
            if (viewGroup12 != null) {
                textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.osw);
            } else {
                textView5 = null;
            }
            this.i = textView5;
            ViewGroup viewGroup13 = this.f1264t;
            if (viewGroup13 != null) {
                smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id.avatar);
            } else {
                smartImageView = null;
            }
            this.j = smartImageView;
            ViewGroup viewGroup14 = this.f1264t;
            if (viewGroup14 != null) {
                textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup14, R.id._0in_res_0x7f0aacc3);
            } else {
                textView6 = null;
            }
            this.k = textView6;
            ViewGroup viewGroup15 = this.f1264t;
            if (viewGroup15 != null) {
                textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup15, R.id._0ii_res_0x7f0aacbe);
            } else {
                textView7 = null;
            }
            this.f1263m = textView7;
            ViewGroup viewGroup16 = this.f1264t;
            if (viewGroup16 != null) {
                smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup16, R.id.n_z_res_0x7f0a5f46);
            } else {
                smartImageView2 = null;
            }
            this.l = smartImageView2;
            ViewGroup viewGroup17 = this.f1264t;
            if (viewGroup17 != null) {
                gridLayout = (GridLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup17, R.id.r5__res_0x7f0a77b1);
            } else {
                gridLayout = null;
            }
            this.n = gridLayout;
            ViewGroup viewGroup18 = this.f1264t;
            if (viewGroup18 != null) {
                textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup18, R.id.s5y);
            }
            this.o = textView8;
            ViewGroup viewGroup19 = this.f1264t;
            if (viewGroup19 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup19, R.id.s6h);
            }
            this.p = true;
        }
        if (!Intrinsics.areEqual(this.r, uiInfo)) {
            this.q = false;
        }
        this.r = uiInfo;
        this.v = uiInfo.LJIIJJI;
        this.u = uiInfo.LJIIIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x019b  */
    @Override // X.C07PL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void aL0(com.bytedance.android.livesdkapi.view.IRenderView r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07VX.aL0(com.bytedance.android.livesdkapi.view.IRenderView, boolean):void");
    }
}
