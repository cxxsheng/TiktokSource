package Y;

import X.C2321491FnE;
import X.C2321541FnJ;
import android.animation.ValueAnimator;
import com.bytedance.locallife.live.lynx.syncjsb.StartAnimationMethod;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class AUListenerS0S0201002_31 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f3;
    public float f4;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static final void onAnimationUpdate$0(AUListenerS0S0201002_31 aUListenerS0S0201002_31, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        float f2 = aUListenerS0S0201002_31.f3;
        float f3 = f2 + ((aUListenerS0S0201002_31.f4 - f2) * fFloatValue);
        StartAnimationMethod startAnimationMethod = (StartAnimationMethod) aUListenerS0S0201002_31.l0;
        int i = aUListenerS0S0201002_31.i2;
        int i2 = (int) f3;
        C2321541FnJ c2321541FnJ = (C2321541FnJ) aUListenerS0S0201002_31.l1;
        startAnimationMethod.getClass();
        if (i == 1) {
            c2321541FnJ.setTrueWidth(i2);
        } else {
            c2321541FnJ.setTrueHeight(i2);
        }
        ((C2321541FnJ) aUListenerS0S0201002_31.l1).onEvent("animationEvent", CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsKt.mapOf(TuplesKt.to("event", 2), TuplesKt.to("progress", Float.valueOf(fFloatValue)))));
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0201002_31 aUListenerS0S0201002_31, ValueAnimator it) {
        float fFloatValue;
        Float f;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        float f2 = aUListenerS0S0201002_31.f3;
        float f3 = f2 + ((aUListenerS0S0201002_31.f4 - f2) * fFloatValue);
        com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod startAnimationMethod = (com.ss.android.ugc.aweme.live.lynx.syncjsb.StartAnimationMethod) aUListenerS0S0201002_31.l0;
        int i = aUListenerS0S0201002_31.i2;
        int i2 = (int) f3;
        C2321491FnE c2321491FnE = (C2321491FnE) aUListenerS0S0201002_31.l1;
        startAnimationMethod.getClass();
        if (i == 1) {
            c2321491FnE.setTrueWidth(i2);
        } else {
            c2321491FnE.setTrueHeight(i2);
        }
        ((C2321491FnE) aUListenerS0S0201002_31.l1).onEvent("animationEvent", CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsKt.mapOf(TuplesKt.to("event", 2), TuplesKt.to("progress", Float.valueOf(fFloatValue)))));
    }

    public AUListenerS0S0201002_31(float f, float f2, Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.f3 = f;
        this.f4 = f2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
