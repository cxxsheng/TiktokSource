package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.bubble.BubbleItemType;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Smj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735700Smj extends AbstractC735730Smm {
    public final List<InterfaceC735680Smh> LJI;
    public boolean LJII;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List<X.0Smh>] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    @Override // X.AbstractC735730Smm
    public final View LIZ() {
        ?? arrayList;
        int i = -2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        ?? linearLayout = new LinearLayout(this.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setOrientation(1);
        float f = 104.0f;
        linearLayout.setMinimumWidth((int) UIUtils.dip2Px(this.LIZLLL, 104.0f));
        int i2 = 16;
        linearLayout.setGravity(16);
        if (this.LJII) {
            List<InterfaceC735680Smh> list = this.LJI;
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((InterfaceC735680Smh) obj).getItemType() != BubbleItemType.READ_TEXT) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = this.LJI;
            if (arrayList != 0) {
            }
            return linearLayout;
        }
        int i3 = 0;
        for (Object obj2 : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final InterfaceC735680Smh interfaceC735680Smh = (InterfaceC735680Smh) obj2;
            int iLIZ = interfaceC735680Smh.LIZ();
            String string = this.LIZLLL.getString(interfaceC735680Smh.LIZIZ());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i, (int) UIUtils.dip2Px(this.LIZLLL, 44.0f));
            LinearLayout linearLayout2 = new LinearLayout(this.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(i2);
            linearLayout2.setMinimumWidth((int) UIUtils.dip2Px(this.LIZLLL, f));
            TextView textView = new TextView(this.LIZLLL);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.__res_0x7f061b73));
            textView.setTextSize(14.0f);
            textView.setMaxLines(1);
            textView.setGravity(i2);
            textView.setText(string);
            TextPaint paint = textView.getPaint();
            if (paint != null) {
                paint.setFakeBoldText(true);
            }
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i, i);
            layoutParams3.leftMargin = (int) UIUtils.dip2Px(this.LIZLLL, 4.0f);
            layoutParams3.rightMargin = (int) UIUtils.dip2Px(this.LIZLLL, 12.0f);
            layoutParams3.setMarginStart((int) UIUtils.dip2Px(this.LIZLLL, 4.0f));
            layoutParams3.setMarginEnd((int) UIUtils.dip2Px(this.LIZLLL, 12.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
            AVAutoRTLImageView aVAutoRTLImageView = new AVAutoRTLImageView(this.LIZLLL, null);
            aVAutoRTLImageView.setImageResource(iLIZ);
            float f2 = 20;
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams4.leftMargin = (int) UIUtils.dip2Px(this.LIZLLL, 12.0f);
            layoutParams4.setMarginStart((int) UIUtils.dip2Px(this.LIZLLL, 12.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(aVAutoRTLImageView, layoutParams4);
            linearLayout2.addView(aVAutoRTLImageView, 0);
            linearLayout2.addView(textView, 1);
            aVAutoRTLImageView.setLayoutDirection(0);
            if (interfaceC735680Smh.LIZJ()) {
                AnimatorSet animatorSet = new AnimatorSet();
                ObjectAnimator duration = ObjectAnimator.ofFloat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, 0), (Property<View, Float>) View.ROTATION, 0.0f, 57.6f, -57.6f, 36.0f, -21.6f, 0.0f).setDuration(1000L);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                duration.setInterpolator(new TimeInterpolator() { // from class: X.0Sms
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f3) {
                        float f4;
                        if ((0.0f <= f3 && f3 <= 0.18f) || (0.18f <= f3 && f3 <= 0.36f)) {
                            return f3 * 1.11f;
                        }
                        if (0.36f <= f3 && f3 <= 0.56f) {
                            f4 = 0.04f;
                        } else {
                            if (0.56f > f3 || f3 > 0.8f) {
                                return f3;
                            }
                            f3 *= 0.833f;
                            f4 = 0.1336f;
                        }
                        return f3 + f4;
                    }
                });
                animatorSet.play(duration).after(duration.clone()).after(1500L);
                animatorSet.start();
                InterfaceC735720Sml interfaceC735720Sml = this.LIZIZ;
                if (interfaceC735720Sml != null) {
                    interfaceC735720Sml.LIZIZ(interfaceC735680Smh.getItemType());
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Smk
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view) {
                    this.d.LIZIZ(0L);
                    InterfaceC735720Sml interfaceC735720Sml2 = this.d.LIZIZ;
                    if (interfaceC735720Sml2 != null) {
                        interfaceC735720Sml2.LIZ(interfaceC735680Smh.getItemType());
                    }
                }
            });
            linearLayout.addView(linearLayout2);
            if (i3 < this.LJI.size() - 1) {
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(this.LIZLLL, 0.5f));
                View view = new View(this.LIZLLL);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams5);
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZLLL.getResources(), R.color.__res_0x7f061b73));
                view.setAlpha(0.2f);
                linearLayout.addView(view);
            }
            i3 = i4;
            i = -2;
            i2 = 16;
            f = 104.0f;
        }
        return linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C735700Smj(View contentView, List<? extends InterfaceC735680Smh> items, InterfaceC735720Sml interfaceC735720Sml) {
        super(contentView, interfaceC735720Sml);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(items, "items");
        this.LJI = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List<X.0Smh>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    @Override // X.AbstractC735730Smm
    public final void LIZLLL(RectF helpBoxRect, int i, int i2, float f, float f2, boolean z) {
        ?? arrayList;
        Intrinsics.checkNotNullParameter(helpBoxRect, "helpBoxRect");
        this.LJII = z;
        if (z) {
            List<InterfaceC735680Smh> list = this.LJI;
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((InterfaceC735680Smh) obj).getItemType() != BubbleItemType.READ_TEXT) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = this.LJI;
        }
        if (arrayList.isEmpty()) {
            Iterator it = ((ArrayList) AbstractC735730Smm.LJFF).iterator();
            while (it.hasNext()) {
                ((AbstractC735730Smm) it.next()).LIZJ(true);
            }
            return;
        }
        super.LIZLLL(helpBoxRect, i, i2, f, f2, z);
    }
}
