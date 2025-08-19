package X;

import Y.ACListenerS10S0400000_14;
import Y.AComparatorS68S0000000_14;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS22S0201000_14;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.rotation.BaseRotationAdapter;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView;
import com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0OVP, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OVP extends BaseRotationAdapter<C0OVR> {
    public final C622090OLk LJIIL;
    public final boolean LJIILIIL;
    public final C0OV6 LJIILJJIL;
    public Animator LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public final List<C0OVR> LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public final boolean rotateFromFirst() {
        return true;
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public final void cancel() {
        super.cancel();
        Animator animator = this.LJIILL;
        if (animator != null) {
            animator.cancel();
        }
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public final void start() {
        getRootLayout().setVisibility(0);
        this.LJIILLIIL = false;
        super.start();
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public final void onRotationEnd() {
        ViewGroup rootLayout = getRootLayout();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((View) rootLayout, 50));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0OVQ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getRootLayout().setVisibility(8);
                C0OVP c0ovp = this.a;
                c0ovp.resetAnimationState(c0ovp.getRootLayout());
                C0OVP c0ovp2 = this.a;
                c0ovp2.LJIILLIIL = true;
                c0ovp2.LIZ(true);
                if (true ^ c0ovp2.getRotationData().isEmpty()) {
                    c0ovp2.setFirstRotationTime(0L);
                    c0ovp2.start();
                }
            }
        });
        if (!this.LJIIZILJ) {
            valueAnimatorOfFloat.start();
        }
        this.LJIILL = valueAnimatorOfFloat;
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.BaseRotationAdapter
    public final ViewGroup.LayoutParams onCreateLayoutParams() {
        if (ECLiveABUtils.INSTANCE.getECOM_LIST_VIBE_V2().booleanValue()) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            int iLIZIZ = (int) UtilityKotlinExtentionsKt.LIZIZ(16);
            layoutParams.setMarginStart(iLIZIZ);
            layoutParams.leftMargin = iLIZIZ;
            layoutParams.gravity = 8388659;
            return layoutParams;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(26));
        int iLIZIZ2 = (int) UtilityKotlinExtentionsKt.LIZIZ(12);
        layoutParams2.setMarginStart(iLIZIZ2);
        layoutParams2.leftMargin = iLIZIZ2;
        layoutParams2.gravity = 8388659;
        return layoutParams2;
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public final long getNextRotationTime(int i) {
        if (getRotationData().size() > 1) {
            return PageSessionHandleDelay.DEFAULT;
        }
        return 5000L;
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public final ValueAnimator createFadeInAnimation(View layout) {
        long j;
        Intrinsics.checkNotNullParameter(layout, "layout");
        ECLiveDegradeHelper.LIZ.getClass();
        int iLIZ = ECLiveDegradeHelper.LIZ(ECLiveDegradeHelper.LIZIZ().getEnablePromotionListInteractionMsgDegrade(), "promotion_list_interaction_msg_degrade");
        if (iLIZ == 3) {
            j = 0;
        } else {
            j = 400;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0201000_14(layout, iLIZ, this, 0));
        return valueAnimatorOfFloat;
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public final ValueAnimator createFadeOutAnimation(View layout) {
        long j;
        Intrinsics.checkNotNullParameter(layout, "layout");
        ECLiveDegradeHelper.LIZ.getClass();
        int iLIZ = ECLiveDegradeHelper.LIZ(ECLiveDegradeHelper.LIZIZ().getEnablePromotionListInteractionMsgDegrade(), "promotion_list_interaction_msg_degrade");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (iLIZ == 3) {
            j = 0;
        } else {
            j = 400;
        }
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0201000_14(layout, iLIZ, this, 1));
        return valueAnimatorOfFloat;
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.BaseRotationAdapter
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ECLiveABUtils.INSTANCE.getECOM_LIST_VIBE_V2().booleanValue()) {
            FrameLayout frameLayout = new FrameLayout(context);
            PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0e0a, frameLayout, true);
            return frameLayout;
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding((int) UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(4.0f)), 0, (int) UtilityKotlinExtentionsKt.LIZIZ(Float.valueOf(9.0f)), 0);
        frameLayout2.setBackgroundResource(R.drawable.__res_0x7f0818b1);
        frameLayout2.addView(new ECCustomizedElementView(context, null, 6));
        return frameLayout2;
    }

    public final void LIZ(boolean z) {
        Object next;
        if (this.LJIJI) {
            for (C0OVR c0ovr : this.LJIJ) {
                Iterator<T> it = getRotationData().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C0OVR) next).LIZ, c0ovr.LIZ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0OVR c0ovr2 = (C0OVR) next;
                if (c0ovr2 != null) {
                    c0ovr.LIZIZ = c0ovr2.LIZIZ;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.LJIJ);
            setRotationData(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS68S0000000_14(1)));
            this.LJIJI = false;
            ((ArrayList) this.LJIJ).clear();
            return;
        }
        if (z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(this.LJIJ);
            arrayList2.addAll(getRotationData());
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                C0OVR c0ovr3 = (C0OVR) next2;
                int i = c0ovr3.LIZIZ;
                int loopCount = c0ovr3.LIZ.getLoopCount();
                if (loopCount <= 0) {
                    loopCount = 3;
                }
                if (i < loopCount) {
                    arrayList3.add(next2);
                }
            }
            setRotationData(CollectionsKt___CollectionsKt.sortedWith(arrayList3, new AComparatorS68S0000000_14(2)));
            ((ArrayList) this.LJIJ).clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    @Override // com.bytedance.android.ec.core.utils.rotation.RotationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getNextIndex(int r7) {
        /*
            r6 = this;
            if (r7 < 0) goto L94
            java.util.List r0 = r6.getRotationData()
            int r0 = r0.size()
            if (r7 >= r0) goto L94
            java.util.List r0 = r6.getRotationData()
            java.lang.Object r3 = r0.get(r7)
        L14:
            java.util.List r0 = r6.getRotationData()
            boolean r0 = r0.isEmpty()
            r2 = 0
            if (r0 == 0) goto L88
            r1 = 0
        L20:
            com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils r0 = com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils.INSTANCE
            java.lang.Boolean r0 = r0.getECOM_LIST_VIBE_V2()
            boolean r0 = r0.booleanValue()
            r5 = -1
            r4 = 1
            if (r0 == 0) goto L68
            java.util.List<X.0OVR> r0 = r6.LJIJ
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L55
            r6.LIZ(r4)
        L3b:
            r1 = 0
        L3c:
            java.util.List r0 = r6.getRotationData()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L54
            android.view.ViewGroup r0 = r6.getRootLayout()
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L54
            boolean r0 = r6.LJIIZILJ
            if (r0 == 0) goto L97
        L54:
            return r5
        L55:
            if (r1 != 0) goto L66
            r0 = 1
        L58:
            r6.LIZ(r0)
            java.util.List r0 = r6.getRotationData()
            int r0 = r0.size()
            if (r1 < r0) goto L83
            goto L3b
        L66:
            r0 = 0
            goto L58
        L68:
            if (r1 != 0) goto L86
            r0 = 1
        L6b:
            r6.LIZ(r0)
            java.util.List r0 = r6.getRotationData()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L54
            int r1 = r7 + 1
            java.util.List r0 = r6.getRotationData()
            int r0 = r0.size()
            int r1 = r1 % r0
        L83:
            if (r1 < 0) goto L54
            goto L3c
        L86:
            r0 = 0
            goto L6b
        L88:
            int r1 = r7 + 1
            java.util.List r0 = r6.getRotationData()
            int r0 = r0.size()
            int r1 = r1 % r0
            goto L20
        L94:
            r3 = 0
            goto L14
        L97:
            java.util.List r0 = r6.getRotationData()
            java.lang.Object r0 = r0.get(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto Lc6
            int r2 = r2 + 1
            java.util.List r0 = r6.getRotationData()
            int r0 = r0.size()
            if (r2 < r0) goto Lba
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r6.setRotationData(r0)
            return r5
        Lba:
            int r1 = r1 + 1
            java.util.List r0 = r6.getRotationData()
            int r0 = r0.size()
            int r1 = r1 % r0
            goto L97
        Lc6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OVP.getNextIndex(int):int");
    }

    @Override // com.bytedance.android.ec.core.utils.rotation.BaseRotationAdapter, com.bytedance.android.ec.core.utils.rotation.RotationHandler
    public final void rotate(int i, Object obj) {
        C0OVR data = (C0OVR) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        data.LIZIZ++;
        super.rotate(i, data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // com.bytedance.android.ec.core.utils.rotation.BaseRotationAdapter
    public final void onBindView(View itemView, C0OVR c0ovr) {
        boolean z;
        int size;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float measuredWidth;
        List<String> urlList;
        float f;
        int iLIZJ;
        int iLIZJ2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int iIntValue;
        View childAt;
        ECCustomizedElementView eCCustomizedElementView;
        ViewGroup viewGroup;
        C0OVR data = c0ovr;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(data, "data");
        ?? r1 = 0;
        if (!ECLiveABUtils.INSTANCE.getECOM_LIST_VIBE_V2().booleanValue()) {
            if ((itemView instanceof ViewGroup) && (viewGroup = (ViewGroup) itemView) != null) {
                childAt = viewGroup.getChildAt(0);
            } else {
                childAt = null;
            }
            if ((childAt instanceof ECCustomizedElementView) && (eCCustomizedElementView = (ECCustomizedElementView) childAt) != null) {
                List<ECCustomizedElement> content = data.LIZ.getContent();
                if (content != null) {
                    eCCustomizedElementView.LIZ(content, false);
                }
            } else {
                return;
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0y0_res_0x7f0aaf67);
            List<C0A3C> rows = data.LIZ.getRows();
            if (rows != null && !rows.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                return;
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            List<C0A3C> rows2 = data.LIZ.getRows();
            if (rows2 != null) {
                size = rows2.size();
            } else {
                size = 0;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            List<String> bgColors = data.LIZ.getBgColors();
            if (bgColors != null) {
                ArrayList arrayList = new ArrayList(3);
                try {
                    Iterator<String> it = bgColors.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(it.next())));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.pre.InteractionRotationAdapter", "pacol16", "java/lang/Exception", ProfileManager.VERSION);
                    arrayList.clear();
                    arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A6000000")));
                }
                int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
                if (intArray.length > 1) {
                    gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                    gradientDrawable.setGradientType(0);
                    gradientDrawable.setColors(intArray);
                } else {
                    if (intArray.length > 0) {
                        iIntValue = intArray[0];
                    } else {
                        iIntValue = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A6000000")).intValue();
                    }
                    gradientDrawable.setColor(iIntValue);
                }
            }
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.matchConstraintPercentWidth = 0.64f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
            if (size > 1) {
                gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LIZIZ(8));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(UtilityKotlinExtentionsKt.LIZJ(2), UtilityKotlinExtentionsKt.LIZJ(2), UtilityKotlinExtentionsKt.LIZJ(6), UtilityKotlinExtentionsKt.LIZJ(2));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0yx_res_0x7f0aaf64);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width = UtilityKotlinExtentionsKt.LIZJ(Double.valueOf(15.6d));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height = UtilityKotlinExtentionsKt.LIZJ(Double.valueOf(13.2d));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0yy_res_0x7f0aaf65);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                    marginLayoutParams2.rightMargin = UtilityKotlinExtentionsKt.LIZJ(6);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, marginLayoutParams2);
                }
            } else {
                gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LIZIZ(27));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(UtilityKotlinExtentionsKt.LIZJ(6), UtilityKotlinExtentionsKt.LIZJ(4), UtilityKotlinExtentionsKt.LIZJ(6), UtilityKotlinExtentionsKt.LIZJ(4));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0yx_res_0x7f0aaf64);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width = UtilityKotlinExtentionsKt.LIZJ(Double.valueOf(11.5d));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().height = UtilityKotlinExtentionsKt.LIZJ(Double.valueOf(9.6d));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0yy_res_0x7f0aaf65);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams.rightMargin = UtilityKotlinExtentionsKt.LIZJ(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, marginLayoutParams);
                }
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
            C0A45 product = data.LIZ.getProduct();
            if (product != null) {
                GenericDraweeView genericDraweeView = (GenericDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0yw_res_0x7f0aaf63);
                ViewGroup.LayoutParams layoutParams5 = genericDraweeView.getLayoutParams();
                if (layoutParams5 != null) {
                    ECUrlModel eCUrlModelLIZ = product.LIZ();
                    if (eCUrlModelLIZ != null) {
                        iLIZJ = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCUrlModelLIZ.getWidth()));
                    } else {
                        iLIZJ = 0;
                    }
                    layoutParams5.width = iLIZJ;
                    ECUrlModel eCUrlModelLIZ2 = product.LIZ();
                    if (eCUrlModelLIZ2 != null) {
                        iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCUrlModelLIZ2.getHeight()));
                    } else {
                        iLIZJ2 = 0;
                    }
                    layoutParams5.height = iLIZJ2;
                }
                Intrinsics.checkNotNull(genericDraweeView);
                ECUrlModel eCUrlModelLIZ3 = product.LIZ();
                if (eCUrlModelLIZ3 != null) {
                    urlList = eCUrlModelLIZ3.getUrlList();
                } else {
                    urlList = null;
                }
                ImageHelper.LIZJ(genericDraweeView, urlList, new C1886380z4z("ec_live", "promotion_list_top_vibe"), null, null, null, null);
                if (product.LIZJ()) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0yx_res_0x7f0aaf64);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0y1_res_0x7f0aaf68);
                    String strValueOf = String.valueOf(product.LIZIZ());
                    textView.setText(strValueOf);
                    if (strValueOf.length() > 1) {
                        if (size > 1) {
                            f = 7.0f;
                        } else {
                            f = 5.0f;
                        }
                        textView.setTextSize(1, f);
                    } else {
                        textView.setTextSize(1, 9.0f);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0yx_res_0x7f0aaf64);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
                }
            }
            View view = (View) CollectionsKt___CollectionsKt.getOrNull(ViewKt.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById), 0);
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.measure(View.MeasureSpec.makeMeasureSpec(getRootLayout().getWidth(), 1073741824), 0);
                view.measure(0, 0);
                measuredWidth = ((((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth() * 0.64f) - UtilityKotlinExtentionsKt.LIZIZ(Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingLeft()))) - UtilityKotlinExtentionsKt.LIZIZ(Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingRight()))) - view.getMeasuredWidth()) - C291470BNu.LIZIZ(view);
            } else {
                measuredWidth = -1.0f;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0yz_res_0x7f0aaf66);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            List<View> children = ViewKt.getChildren(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
            List<C0A3C> rows3 = data.LIZ.getRows();
            if (rows3 != null) {
                int i = 0;
                for (Object obj : rows3) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    List<ECCustomizedElement> listLIZ = ((C0A3C) obj).LIZ();
                    if (listLIZ != null) {
                        View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(children, i);
                        if (view2 != 0) {
                            view2.setVisibility(r1);
                            if (measuredWidth > 0.0f) {
                                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView");
                                ((ECCustomizedElementView) view2).LIZJ((int) measuredWidth, listLIZ);
                            } else {
                                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.livesdk.livecommerce.iron.ui.ECCustomizedElementView");
                                ((ECCustomizedElementView) view2).LIZ(listLIZ, r1);
                            }
                        } else {
                            Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            ECCustomizedElementView eCCustomizedElementView2 = new ECCustomizedElementView(context, null, 6);
                            if (measuredWidth > 0.0f) {
                                eCCustomizedElementView2.LIZJ((int) measuredWidth, listLIZ);
                            } else {
                                eCCustomizedElementView2.LIZ(listLIZ, false);
                            }
                            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0yz_res_0x7f0aaf66)).addView(eCCustomizedElementView2);
                        }
                    }
                    i = i2;
                    r1 = 0;
                }
            }
            if (children.size() > size) {
                int size2 = children.size();
                while (size < size2) {
                    View view3 = (View) CollectionsKt___CollectionsKt.getOrNull(children, size);
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    size++;
                }
            }
        }
        final Map<String, String> trackParams = data.LIZ.getTrackParams();
        if (this.LJIILIIL) {
            AsyncTaskKt.asyncEventWithoutLibra("livesdk_show_shop_popup", new Runnable() { // from class: X.0OVO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C622090OLk c622090OLk = this.a.LJIIL;
                    if (c622090OLk != null) {
                        C622230OLy c622230OLy = new C622230OLy("livesdk_show_shop_popup", c622090OLk);
                        c622230OLy.LIZLLL(trackParams);
                        c622230OLy.LJII("a1.b0715.c96013.d303933");
                    }
                }
            });
        }
        ACListenerS10S0400000_14 aCListenerS10S0400000_14 = new ACListenerS10S0400000_14(this, trackParams, data, itemView, 1);
        if (ECLiveABUtils.INSTANCE.getECOM_LIST_VIBE_V2().booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0y0_res_0x7f0aaf67), aCListenerS10S0400000_14);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, aCListenerS10S0400000_14);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OVP(FrameLayout rootLayout, C622090OLk c622090OLk, C0OV6 c0ov6) {
        super(rootLayout);
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        this.LJIIL = c622090OLk;
        this.LJIILIIL = true;
        this.LJIILJJIL = c0ov6;
        setFirstRotationTime(1000L);
        setRotationTime(PageSessionHandleDelay.DEFAULT);
        setEnableLoop(false);
        this.LJIJ = new ArrayList();
        this.LJIJJ = true;
    }
}
