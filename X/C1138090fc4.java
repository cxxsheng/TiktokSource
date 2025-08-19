package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138090fc4 implements InterfaceC1134030fVW {
    public final View a;
    public InterfaceC1136760fZv b;

    public C1138090fc4(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = parentView;
    }

    @Override // X.InterfaceC1134030fVW
    public final void LLLLZLLIL(String text, long j, final InterfaceC1134090fVc interfaceC1134090fVc) {
        Activity currentActivity;
        boolean z;
        int i;
        int iDip2Px;
        C1130750fQE c1130750fQE;
        long j2 = j;
        Intrinsics.checkNotNullParameter(text, "text");
        String str = "";
        if (j2 <= 0) {
            j2 = PageSessionHandleDelay.DEFAULT;
        }
        if (text.length() == 0) {
            interfaceC1134090fVc.LIZJ();
            return;
        }
        View view = this.a;
        if (view != null && view.getVisibility() == 0) {
            if ("".length() == 0) {
                str = "#393B44";
            }
            Context context = this.a.getContext();
            if (!(context instanceof Activity) || (currentActivity = (Activity) context) == null) {
                currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            }
            if (currentActivity != null) {
                View view2 = this.a;
                if ((view2 instanceof C1130750fQE) && (c1130750fQE = (C1130750fQE) view2) != null && c1130750fQE.getStayOnRight()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i = 3;
                } else {
                    i = 5;
                }
                if (i == 5) {
                    iDip2Px = (int) UIUtils.dip2Px(this.a.getContext(), 5.0f);
                } else {
                    iDip2Px = 0 - ((int) UIUtils.dip2Px(this.a.getContext(), 5.0f));
                }
                View view3 = this.a;
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.k2d);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.pen.v.blo.pop13", "satleforri", "java/lang/Throwable", ProfileManager.VERSION);
                    C779860Ubl.LIZIZ("PopoverBlock", "find id_cl_main_body_container in pendant fail");
                }
                DuxPopover.Builder builder = new DuxPopover.Builder(currentActivity);
                builder.LJI = true;
                builder.setAutoDismissDelayMillis(j2);
                builder.setBgColor(C1127030fKE.LIZ(str));
                builder.setBubbleText(text);
                builder.setOutSideTouchable(true);
                builder.setArrowOffset(0.0f);
                builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0fcB
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                    public final void clickBubble() {
                        InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                        if (interfaceC1134090fVc2 != null) {
                            interfaceC1134090fVc2.LJIILL();
                        }
                    }
                });
                InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0fcC
                    @Override // X.InterfaceC1036180cxh
                    public final void bubbleShow() {
                        InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                        if (interfaceC1134090fVc2 != null) {
                            interfaceC1134090fVc2.LIZ();
                        }
                    }
                };
                builder.getClass();
                builder.LJIJJLI = interfaceC1036180cxh;
                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0fcD
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                        if (interfaceC1134090fVc2 != null) {
                            interfaceC1134090fVc2.LIZIZ();
                        }
                    }
                });
                builder.build().show(view3, i, true, 0.0f, iDip2Px, 0);
                return;
            }
            interfaceC1134090fVc.LIZJ();
            return;
        }
        interfaceC1134090fVc.LIZJ();
    }

    @Override // X.InterfaceC1134030fVW
    public final void LLJ(String text, long j, final InterfaceC1134090fVc interfaceC1134090fVc) {
        Activity currentActivity;
        int iLJI;
        float width;
        InterfaceC1132550fT8 interfaceC1132550fT8;
        long j2 = j;
        Intrinsics.checkNotNullParameter(text, "text");
        String str = "";
        if (j2 <= 0) {
            j2 = PageSessionHandleDelay.DEFAULT;
        }
        boolean z = false;
        if (text.length() == 0) {
            interfaceC1134090fVc.LIZJ();
            return;
        }
        View view = this.a;
        if (view != null && view.getVisibility() == 0) {
            if ("".length() == 0) {
                str = "#393B44";
            }
            Context context = this.a.getContext();
            if (!(context instanceof Activity) || (currentActivity = (Activity) context) == null) {
                currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            }
            if (currentActivity != null) {
                View view2 = this.a;
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k2d);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.pen.v.blo.pop13", "satbot", "java/lang/Throwable", ProfileManager.VERSION);
                    C779860Ubl.LIZIZ("PopoverBlock", "find id_cl_main_body_container in pendant fail");
                }
                DuxPopover.Builder builder = new DuxPopover.Builder(currentActivity);
                builder.LJI = true;
                builder.setAutoDismissDelayMillis(j2);
                builder.setBgColor(C1127030fKE.LIZ(str));
                builder.setBubbleText(text);
                builder.setOutSideTouchable(true);
                builder.setXOffset(0);
                builder.setYOffset(0);
                builder.setArrowOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0fc8
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                    public final void clickBubble() {
                        InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                        if (interfaceC1134090fVc2 != null) {
                            interfaceC1134090fVc2.LJIILL();
                        }
                    }
                });
                InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0fc9
                    @Override // X.InterfaceC1036180cxh
                    public final void bubbleShow() {
                        InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                        if (interfaceC1134090fVc2 != null) {
                            interfaceC1134090fVc2.LIZ();
                        }
                    }
                };
                builder.getClass();
                builder.LJIJJLI = interfaceC1036180cxh;
                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0fcA
                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                    public final void bubbleDismiss() {
                        InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                        if (interfaceC1134090fVc2 != null) {
                            interfaceC1134090fVc2.LIZIZ();
                        }
                    }
                });
                DuxPopover duxPopoverBuild = builder.build();
                InterfaceC1136760fZv interfaceC1136760fZv = this.b;
                if (interfaceC1136760fZv != null && (interfaceC1132550fT8 = (InterfaceC1132550fT8) interfaceC1136760fZv.query(InterfaceC1132550fT8.class)) != null && interfaceC1132550fT8.getRealStayOnRight()) {
                    z = true;
                }
                if (z) {
                    iLJI = (-(duxPopoverBuild.getMeasuredWidth() - view2.getWidth())) + duxPopoverBuild.LJI();
                    width = duxPopoverBuild.getMeasuredWidth() - (view2.getWidth() / 2.0f);
                } else {
                    iLJI = -duxPopoverBuild.LJI();
                    width = view2.getWidth() / 2.0f;
                }
                duxPopoverBuild.show(view2, 80, false, width, iLJI, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                return;
            }
            interfaceC1134090fVc.LIZJ();
            return;
        }
        interfaceC1134090fVc.LIZJ();
    }

    @Override // X.InterfaceC1134030fVW
    public final void LLJILLL(String text, long j, String str, final InterfaceC1134090fVc interfaceC1134090fVc) {
        Activity currentActivity;
        int iRoundToInt;
        float fRoundToInt;
        InterfaceC1132550fT8 interfaceC1132550fT8;
        long j2 = j;
        String bgColor = str;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        if (j2 <= 0) {
            j2 = PageSessionHandleDelay.DEFAULT;
        }
        if (text.length() == 0) {
            interfaceC1134090fVc.LIZJ();
            return;
        }
        View view = this.a;
        if (view != null && view.getVisibility() == 0) {
            if (bgColor.length() == 0) {
                bgColor = "#393B44";
            }
            Context context = this.a.getContext();
            if ((!(context instanceof Activity) || (currentActivity = (Activity) context) == null) && (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
                interfaceC1134090fVc.LIZJ();
                return;
            }
            View view2 = this.a;
            DuxPopover.Builder builder = new DuxPopover.Builder(currentActivity);
            builder.LJI = true;
            builder.setAutoDismissDelayMillis(j2);
            builder.setBgColor(C1127030fKE.LIZ(bgColor));
            builder.setBubbleText(text);
            builder.setOutSideTouchable(true);
            float f = 5;
            builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float f2 = 6;
            builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.setArrowOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0fc5
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                public final void clickBubble() {
                    InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                    if (interfaceC1134090fVc2 != null) {
                        interfaceC1134090fVc2.LJIILL();
                    }
                }
            });
            InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0fc6
                @Override // X.InterfaceC1036180cxh
                public final void bubbleShow() {
                    InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                    if (interfaceC1134090fVc2 != null) {
                        interfaceC1134090fVc2.LIZ();
                    }
                }
            };
            builder.getClass();
            builder.LJIJJLI = interfaceC1036180cxh;
            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0fc7
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    InterfaceC1134090fVc interfaceC1134090fVc2 = interfaceC1134090fVc;
                    if (interfaceC1134090fVc2 != null) {
                        interfaceC1134090fVc2.LIZIZ();
                    }
                }
            });
            DuxPopover duxPopoverBuild = builder.build();
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            InterfaceC1136760fZv interfaceC1136760fZv = this.b;
            if (interfaceC1136760fZv != null && (interfaceC1132550fT8 = (InterfaceC1132550fT8) interfaceC1136760fZv.query(InterfaceC1132550fT8.class)) != null && interfaceC1132550fT8.getRealStayOnRight()) {
                iRoundToInt = (-(duxPopoverBuild.getMeasuredWidth() - view2.getWidth())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                fRoundToInt = duxPopoverBuild.getMeasuredWidth() - (view2.getWidth() / 2.0f);
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 27, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            duxPopoverBuild.show(view2, 48, false, fRoundToInt, iRoundToInt, iRoundToInt2);
            return;
        }
        interfaceC1134090fVc.LIZJ();
    }
}
