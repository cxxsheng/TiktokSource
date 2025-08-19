package X;

import X.C1000630c2M;
import X.C1000700c2T;
import X.C1007020cCf;
import X.C1007040cCh;
import X.C1009520cGh;
import X.C984020bbZ;
import X.C988690bj6;
import X.C994410bsK;
import X.C997880bxv;
import X.InterfaceC1000770c2a;
import X.InterfaceC1036180cxh;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988690bj6 {
    public final InterfaceC973680bKt LIZ;
    public final C1007020cCf LIZIZ;
    public final WeakReference<Fragment> LIZJ;

    public C988690bj6(InterfaceC973680bKt containerContext, C1B2O fragment, C1007020cCf c1007020cCf) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = containerContext;
        this.LIZIZ = c1007020cCf;
        this.LIZJ = new WeakReference<>(fragment);
    }

    public final boolean LIZ(SharkContainerView sharkContainerView, final C984020bbZ c984020bbZ, final C988680bj5 c988680bj5) {
        String str;
        String str2;
        View viewHh0;
        LynxView lynxView;
        BulletCardView bulletCardView;
        IKitViewService kitView;
        if (c984020bbZ != null) {
            Fragment fragment = this.LIZJ.get();
            final View viewHh02 = null;
            if (fragment != null && fragment.getActivity() != null) {
                C994410bsK c994410bsK = c984020bbZ.LIZJ;
                if (c994410bsK != null) {
                    str = c994410bsK.LJII;
                } else {
                    str = null;
                }
                if (IMExtensionsKt.isNonNullOrEmpty(str)) {
                    C994410bsK c994410bsK2 = c984020bbZ.LIZJ;
                    if (c994410bsK2 != null) {
                        str2 = c994410bsK2.LJII;
                    } else {
                        str2 = null;
                    }
                    if (sharkContainerView != null) {
                        viewHh0 = sharkContainerView.Hh0(c984020bbZ.LIZ);
                    } else {
                        viewHh0 = null;
                    }
                    if ((viewHh0 instanceof BulletContainerView) && (bulletCardView = (BulletCardView) viewHh0) != null && (kitView = bulletCardView.getKitView()) != null) {
                        viewHh02 = kitView.realView();
                    }
                    if ((viewHh02 instanceof LynxView) && (lynxView = (LynxView) viewHh02) != null) {
                        viewHh02 = lynxView.findViewByName(str2);
                    } else {
                        return true;
                    }
                } else {
                    if (sharkContainerView != null) {
                        viewHh02 = sharkContainerView.Hh0(c984020bbZ.LIZ);
                    }
                    if (!(viewHh02 instanceof BulletContainerView)) {
                        return true;
                    }
                }
                if (viewHh02 != null) {
                    TimonTransmit.android_view_View_post(viewHh02, new Runnable() { // from class: com.ss.android.ugc.aweme.bizmodule.diamond.c2.DiamondPopViewHelper$showPopView$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentActivity activity;
                            String str3;
                            String str4;
                            Integer num;
                            Integer num2;
                            Integer num3;
                            Integer num4;
                            String str5;
                            String str6;
                            String str7;
                            Fragment fragment2 = this.a.LIZJ.get();
                            if (fragment2 != null && (activity = fragment2.getActivity()) != null) {
                                C988690bj6 c988690bj6 = this.a;
                                Context context = viewHh02.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                C984020bbZ c984020bbZ2 = c984020bbZ;
                                c988690bj6.getClass();
                                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                                C994410bsK c994410bsK3 = c984020bbZ2.LIZJ;
                                if (c994410bsK3 != null && (str7 = c994410bsK3.LJ) != null) {
                                    builder.LJ = C997880bxv.LIZJ(str7);
                                }
                                C994410bsK c994410bsK4 = c984020bbZ2.LIZJ;
                                if (c994410bsK4 != null) {
                                    str3 = c994410bsK4.LJI;
                                } else {
                                    str3 = null;
                                }
                                if (str3 != null && str3.length() != 0) {
                                    View viewInflate = View.inflate(context, R.layout.__res_0x7f0d26aa, null);
                                    Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f48);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                    SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f4__res_0x7f0a2b9b);
                                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                                    TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                    C994410bsK c994410bsK5 = c984020bbZ2.LIZJ;
                                    if (c994410bsK5 != null && (str6 = c994410bsK5.LJI) != null) {
                                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str6);
                                        lightenImageRequestBuilderLoad.into(smartImageView);
                                        lightenImageRequestBuilderLoad.display();
                                    }
                                    C994410bsK c994410bsK6 = c984020bbZ2.LIZJ;
                                    if (c994410bsK6 != null && (str5 = c994410bsK6.LIZ) != null) {
                                        textView.setText(str5);
                                    }
                                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                                    builder.setUseDefaultView(false);
                                    builder.setView(viewInflate);
                                } else {
                                    C994410bsK c994410bsK7 = c984020bbZ2.LIZJ;
                                    if (c994410bsK7 != null && (str4 = c994410bsK7.LIZ) != null) {
                                        builder.LJIILJJIL = str4;
                                    }
                                }
                                C994410bsK c994410bsK8 = c984020bbZ2.LIZJ;
                                if (c994410bsK8 != null && (num4 = c994410bsK8.LIZIZ) != null) {
                                    builder.LJII = C1009520cGh.LIZIZ(Integer.valueOf(num4.intValue())) - DuxPopoverLayout.C;
                                }
                                C994410bsK c994410bsK9 = c984020bbZ2.LIZJ;
                                if (c994410bsK9 != null && (num3 = c994410bsK9.LIZJ) != null) {
                                    builder.LJIIIIZZ = C1009520cGh.LIZIZ(Integer.valueOf(num3.intValue()));
                                }
                                C994410bsK c994410bsK10 = c984020bbZ2.LIZJ;
                                if (c994410bsK10 != null && (num2 = c994410bsK10.LIZLLL) != null) {
                                    builder.LIZLLL = C1009520cGh.LIZIZ(Integer.valueOf(num2.intValue())) - C1009520cGh.LIZIZ(5);
                                }
                                C994410bsK c994410bsK11 = c984020bbZ2.LIZJ;
                                if (c994410bsK11 != null && (num = c994410bsK11.LJFF) != null) {
                                    builder.LJIIIZ = num.intValue();
                                }
                                final InterfaceC1000770c2a interfaceC1000770c2a = c988680bj5;
                                builder.LJIJI = new DuxPopover.OnBubbleClickListener() { // from class: X.0c2V
                                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                                    public final void clickBubble() {
                                        InterfaceC1000770c2a interfaceC1000770c2a2 = interfaceC1000770c2a;
                                        if (interfaceC1000770c2a2 != null) {
                                            interfaceC1000770c2a2.onClick();
                                        }
                                    }
                                };
                                builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.0c2W
                                    @Override // X.InterfaceC1036180cxh
                                    public final void bubbleShow() {
                                        InterfaceC1000770c2a interfaceC1000770c2a2 = interfaceC1000770c2a;
                                        if (interfaceC1000770c2a2 != null) {
                                            interfaceC1000770c2a2.onShow();
                                        }
                                    }
                                };
                                builder.LJIJJ = new DuxPopover.OnBubbleDismissListener() { // from class: X.0c2Z
                                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                    public final void bubbleDismiss() {
                                        InterfaceC1000770c2a interfaceC1000770c2a2 = interfaceC1000770c2a;
                                        if (interfaceC1000770c2a2 != null) {
                                            interfaceC1000770c2a2.onDismiss();
                                        }
                                    }
                                };
                                if (NearbyLargeFontModeCompat.LIZ()) {
                                    builder.LJJJ = true;
                                }
                                C1007020cCf c1007020cCf = this.a.LIZIZ;
                                if (c1007020cCf != null) {
                                    c1007020cCf.LIZJ(new C1000630c2M(new DuxPopover(builder), new C1007040cCh("lynx_pop_view", 100, 1000, true, false, 112), new C1000700c2T(viewHh02, null, null, new ALambdaS854S0100000_23(c988680bj5, 275), new ALambdaS854S0100000_23(this.a, 276), 24)), null);
                                }
                            }
                        }
                    });
                    return true;
                }
                return true;
            }
        }
        if (c988680bj5 != null) {
            c988680bj5.onFail();
            return false;
        }
        return false;
    }
}
