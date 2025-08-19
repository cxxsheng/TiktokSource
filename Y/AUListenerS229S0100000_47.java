package Y;

import X.C1CT7;
import X.C1CT8;
import X.C2216861Bir;
import android.animation.ValueAnimator;
import android.os.SystemClock;
import com.bytedance.android.ec.store.widget.ECOverScrollExpandBehavior;
import com.bytedance.android.livesdk.widget.crop.PreviewBoxView;
import com.bytedance.minigame.merge.app.minigame.business.social.center.festival.LuckyBagFloatLayout;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class AUListenerS229S0100000_47 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;

    public static final void onAnimationUpdate$2(AUListenerS229S0100000_47 aUListenerS229S0100000_47, ValueAnimator valueAnimator) {
        ((LuckyBagFloatLayout) aUListenerS229S0100000_47.l0).lambda$initAnimator$2(valueAnimator);
    }

    public static final void onAnimationUpdate$3(AUListenerS229S0100000_47 aUListenerS229S0100000_47, ValueAnimator valueAnimator) {
        ((LuckyBagFloatLayout) aUListenerS229S0100000_47.l0).lambda$initAnimator$3(valueAnimator);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
        }
    }

    public AUListenerS229S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onAnimationUpdate$0(AUListenerS229S0100000_47 aUListenerS229S0100000_47, ValueAnimator animation) {
        Integer num;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
            ECOverScrollExpandBehavior eCOverScrollExpandBehavior = (ECOverScrollExpandBehavior) aUListenerS229S0100000_47.l0;
            ECOverScrollExpandBehavior.adjustTarget$default(eCOverScrollExpandBehavior, num.intValue(), 0, 2, null);
            eCOverScrollExpandBehavior.getExpandController();
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS229S0100000_47 aUListenerS229S0100000_47, ValueAnimator valueAnimator) {
        ((PreviewBoxView) aUListenerS229S0100000_47.l0).j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        PreviewBoxView previewBoxView = (PreviewBoxView) aUListenerS229S0100000_47.l0;
        previewBoxView.setAlpha(previewBoxView.j);
        ((PreviewBoxView) aUListenerS229S0100000_47.l0).getClass();
    }

    public static final void onAnimationUpdate$5(AUListenerS229S0100000_47 aUListenerS229S0100000_47, ValueAnimator valueAnimator) {
        Float f = (Float) valueAnimator.getAnimatedValue();
        C1CT8 c1ct8 = (C1CT8) aUListenerS229S0100000_47.l0;
        float fFloatValue = f.floatValue() * 1.0f;
        C1CT8 c1ct82 = (C1CT8) aUListenerS229S0100000_47.l0;
        c1ct8.LIZIZ(fFloatValue / C1CT7.LIZIZ(c1ct82.LIZ, c1ct82.LJFF), 3);
    }

    public static final void onAnimationUpdate$4(AUListenerS229S0100000_47 aUListenerS229S0100000_47, ValueAnimator valueAnimator) {
        int iDp2px;
        int i;
        C2216861Bir c2216861Bir = (C2216861Bir) aUListenerS229S0100000_47.l0;
        if (c2216861Bir.LJII > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - c2216861Bir.LJII;
            if (jElapsedRealtime > 0 && (i = (int) (1000 / jElapsedRealtime)) > 0) {
                c2216861Bir.LJI = i;
            }
        }
        FramePager framePager = c2216861Bir.LIZ;
        AbsFrameController absFrameController = framePager.mController;
        if (absFrameController != null) {
            iDp2px = absFrameController.a.getReaderConfig().getAutoPageSpeed(c2216861Bir.LIZJ);
        } else {
            iDp2px = ReaderUtils.dp2px(framePager.getContext(), 10);
        }
        float f = ((iDp2px * 1.0f) / c2216861Bir.LJI) + c2216861Bir.LJ;
        int i2 = (int) f;
        c2216861Bir.LJ = f - i2;
        if (SystemClock.elapsedRealtime() - c2216861Bir.LIZLLL > 500) {
            ReaderLog.i("自动阅读滑动距离：%d, speed mode:%d, speed:%d, mRefreshRate:%d", Integer.valueOf(i2), Integer.valueOf(c2216861Bir.LIZJ), Integer.valueOf(iDp2px), Integer.valueOf(c2216861Bir.LJI));
            c2216861Bir.LIZLLL = SystemClock.elapsedRealtime();
        }
        c2216861Bir.LIZ.readerTurnPageDelegate.LJII(-i2);
        c2216861Bir.LJII = SystemClock.elapsedRealtime();
    }
}
