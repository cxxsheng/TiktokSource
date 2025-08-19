package Y;

import X.C1891940zDx;
import X.C1895010zIu;
import X.C1895020zIv;
import X.C1895160zJ9;
import X.InterfaceC1891990zE2;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class AUListenerS7S0401000_37 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS7S0401000_37 aUListenerS7S0401000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        C1895020zIv c1895020zIv = (C1895020zIv) aUListenerS7S0401000_37.l0;
        int i = aUListenerS7S0401000_37.i4;
        EPointF ePointF = (EPointF) aUListenerS7S0401000_37.l1;
        EPointF ePointF2 = (EPointF) aUListenerS7S0401000_37.l2;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aUListenerS7S0401000_37.l3;
        HSImageView hSImageView = c1895020zIv.LJ;
        Intrinsics.checkNotNull(hSImageView);
        float f = pointF.x;
        Intrinsics.checkNotNull(c1895020zIv.LIZLLL);
        hSImageView.setX(f - (r0.p7(i) / 2));
        HSImageView hSImageView2 = c1895020zIv.LJ;
        Intrinsics.checkNotNull(hSImageView2);
        float f2 = pointF.y;
        Intrinsics.checkNotNull(c1895020zIv.LIZLLL);
        hSImageView2.setY(f2 - (r0.p7(i) / 2));
        InterfaceC1891990zE2 interfaceC1891990zE2 = c1895020zIv.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1891990zE2);
        if (interfaceC1891990zE2.E1(C1891940zDx.LIZIZ(pointF), ePointF, ePointF2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("force path emoji to invisible x=");
            sb.append(pointF.x);
            ALogger.i("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb));
            HSImageView hSImageView3 = c1895020zIv.LJ;
            Intrinsics.checkNotNull(hSImageView3);
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView3);
        }
        if (booleanRef.element) {
            InterfaceC1891990zE2 interfaceC1891990zE22 = c1895020zIv.LIZLLL;
            Intrinsics.checkNotNull(interfaceC1891990zE22);
            if (!interfaceC1891990zE22.j5(C1891940zDx.LIZIZ(pointF), ePointF, ePointF2)) {
                C1895160zJ9 c1895160zJ9 = c1895020zIv.LJIILJJIL;
                if (c1895160zJ9 != null && c1895160zJ9.LIZJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("change path emoji to invisible x=");
                    sb2.append(pointF.x);
                    ALogger.i("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb2));
                    HSImageView hSImageView4 = c1895020zIv.LJ;
                    Intrinsics.checkNotNull(hSImageView4);
                    UtilityKotlinExtentionsKt.LJIJJ(hSImageView4);
                    booleanRef.element = false;
                    return;
                }
                return;
            }
            C1895160zJ9 c1895160zJ92 = c1895020zIv.LJIILJJIL;
            if (c1895160zJ92 == null || c1895160zJ92.LIZJ) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("change path emoji to real size x=");
            sb3.append(pointF.x);
            ALogger.i("InteractAnimation.InteractRewardEmojiAnimationTask", StringBuilderCache.release(sb3));
            c1895020zIv.LJIILJJIL(i);
            booleanRef.element = false;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS7S0401000_37 aUListenerS7S0401000_37, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
        PointF pointF = (PointF) animatedValue;
        C1895010zIu c1895010zIu = (C1895010zIu) aUListenerS7S0401000_37.l0;
        int i = aUListenerS7S0401000_37.i4;
        EPointF ePointF = (EPointF) aUListenerS7S0401000_37.l1;
        EPointF ePointF2 = (EPointF) aUListenerS7S0401000_37.l2;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aUListenerS7S0401000_37.l3;
        HSImageView hSImageView = c1895010zIu.LJ;
        Intrinsics.checkNotNull(hSImageView);
        float f = pointF.x;
        Intrinsics.checkNotNull(c1895010zIu.LIZLLL);
        hSImageView.setX(f - (r0.p7(i) / 2));
        HSImageView hSImageView2 = c1895010zIu.LJ;
        Intrinsics.checkNotNull(hSImageView2);
        float f2 = pointF.y;
        Intrinsics.checkNotNull(c1895010zIu.LIZLLL);
        hSImageView2.setY(f2 - (r0.p7(i) / 2));
        InterfaceC1891990zE2 interfaceC1891990zE2 = c1895010zIu.LIZLLL;
        Intrinsics.checkNotNull(interfaceC1891990zE2);
        if (interfaceC1891990zE2.E1(C1891940zDx.LIZIZ(pointF), ePointF, ePointF2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InteractAnimation.InteractEmojiAnimationTask");
            sb.append(c1895010zIu.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("force path emoji to invisible x=");
            sb2.append(pointF.x);
            ALogger.i(strRelease, StringBuilderCache.release(sb2));
            HSImageView hSImageView3 = c1895010zIu.LJ;
            Intrinsics.checkNotNull(hSImageView3);
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView3);
        }
        if (booleanRef.element) {
            InterfaceC1891990zE2 interfaceC1891990zE22 = c1895010zIu.LIZLLL;
            Intrinsics.checkNotNull(interfaceC1891990zE22);
            if (!interfaceC1891990zE22.j5(C1891940zDx.LIZIZ(pointF), ePointF, ePointF2)) {
                C1895160zJ9 c1895160zJ9 = c1895010zIu.LJIIL;
                if (c1895160zJ9 != null && c1895160zJ9.LIZJ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("InteractAnimation.InteractEmojiAnimationTask");
                    sb3.append(c1895010zIu.LIZ);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("change path emoji to invisible x=");
                    sb4.append(pointF.x);
                    ALogger.i(strRelease2, StringBuilderCache.release(sb4));
                    HSImageView hSImageView4 = c1895010zIu.LJ;
                    Intrinsics.checkNotNull(hSImageView4);
                    UtilityKotlinExtentionsKt.LJIJJ(hSImageView4);
                    booleanRef.element = false;
                    return;
                }
                return;
            }
            C1895160zJ9 c1895160zJ92 = c1895010zIu.LJIIL;
            if (c1895160zJ92 == null || c1895160zJ92.LIZJ) {
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("InteractAnimation.InteractEmojiAnimationTask");
            sb5.append(c1895010zIu.LIZ);
            String strRelease3 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("change path emoji to real size x=");
            sb6.append(pointF.x);
            ALogger.i(strRelease3, StringBuilderCache.release(sb6));
            c1895010zIu.LJIILJJIL(i);
            booleanRef.element = false;
        }
    }

    public AUListenerS7S0401000_37(Object obj, int i, Object obj2, Object obj3, Object obj4, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i4 = i;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
