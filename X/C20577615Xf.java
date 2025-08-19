package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.15Xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20577615Xf extends C0DSC implements InterfaceC346820Dbx {
    public final View d;
    public final boolean e;
    public final View f;
    public final View g;
    public float h;
    public float i;
    public C20577715Xg j;
    public C15UE k;

    @Override // X.InterfaceC346820Dbx
    public final void onPageSelected(int i) {
        C15UZ c15uz;
        C15UE c15ue = this.k;
        if (c15ue != null && (c15uz = c15ue.LIZ) != null) {
            if (Intrinsics.areEqual(c15uz.LJ, "pic")) {
                c15uz.LJII = i;
            }
            C15UM c15um = C15UM.LIZ;
            Context context = this.d.getContext();
            c15um.getClass();
            C15UM.LJIIZILJ(context, c15uz);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r8, int r9) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20577615Xf.h2(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.15Xg] */
    public C20577615Xf(View parent, View itemView, boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(itemView);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = parent;
        this.e = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g1x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g1v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.h = 1.0f;
        this.i = 1.0f;
        if (z) {
            this.a.setDoubleClickScaleEnabled(true);
            this.a.setTranslationEnabled(true);
            this.a.setSingleTagDismissEnabled(true);
            this.a.setScaleEnabled(true);
            this.a.setMaxScaleFactor(2.0f);
            TransitionPhotoDraweeView transitionPhotoDraweeView = this.a;
            ViewGroup.LayoutParams layoutParams = transitionPhotoDraweeView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(itemView.getContext(), 66.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(transitionPhotoDraweeView, marginLayoutParams);
            }
            TransitionPhotoDraweeView transitionPhotoDraweeView2 = this.a;
            C20577715Xg c20577715Xg = this.j;
            C20577715Xg c20577715Xg2 = c20577715Xg;
            if (c20577715Xg == null) {
                ?? r0 = new TransitionListener() { // from class: X.15Xg
                    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
                    public final void onTransitionBegin(int i) {
                    }

                    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
                    public final void onTransitionEnd(int i) {
                        if (i == 3) {
                            C20577615Xf c20577615Xf = this.a;
                            c20577615Xf.h = c20577615Xf.i;
                        }
                    }

                    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
                    public final void onTransitionChanged(int i, float f) {
                        C20577615Xf c20577615Xf = this.a;
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        f = 1.0f;
                                    } else {
                                        f = 1 - RangesKt___RangesKt.coerceAtLeast(f, 0.0f);
                                    }
                                } else {
                                    f = c20577615Xf.h * (1 - f);
                                }
                            } else {
                                float f2 = c20577615Xf.h;
                                f = f2 + ((1 - f2) * f);
                            }
                        }
                        c20577615Xf.i = f;
                        C20577615Xf c20577615Xf2 = this.a;
                        if (c20577615Xf2.i > 1.0f) {
                            c20577615Xf2.i = 1.0f;
                        }
                        if (c20577615Xf2.i < 0.0f) {
                            c20577615Xf2.i = 0.0f;
                        }
                        c20577615Xf2.g.getBackground().setAlpha((int) (this.a.i * 255));
                    }
                };
                this.j = r0;
                c20577715Xg2 = r0;
            }
            transitionPhotoDraweeView2.addTransitionListener(c20577715Xg2);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            return;
        }
        this.a.setDoubleClickScaleEnabled(false);
        this.a.setTranslationEnabled(false);
        this.a.setSingleTagDismissEnabled(false);
        this.a.setScaleEnabled(false);
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        itemView.setBackgroundColor(companion.getColor(context, R.color.__res_0x7f061906));
        this.a.setDragTransitionEnabled(true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
    }
}
