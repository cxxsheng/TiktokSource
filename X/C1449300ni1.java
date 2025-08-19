package X;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;

/* renamed from: X.0ni1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449300ni1 {
    public final LiveEffectContextFactoryDelegate$Type LIZ;

    public C1449300ni1(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type) {
        this.LIZ = liveEffectContextFactoryDelegate$Type;
    }

    public void onEvent(C1449380ni9 c1449380ni9) {
        if (c1449380ni9 != null) {
            int i = c1449380ni9.LIZ;
            C1449310ni2 c1449310ni2 = c1449380ni9.LIZIZ;
            switch (i) {
                case 201:
                    onKeyDownEvent(c1449310ni2.LIZIZ, c1449310ni2.LIZJ, c1449310ni2.LIZ);
                    break;
                case 202:
                    onKeyUpEvent(c1449310ni2.LIZIZ, c1449310ni2.LIZJ, c1449310ni2.LIZ);
                    break;
                case 203:
                    LiveEffectContext.LJIIIZ(this.LIZ).LJII().LJFF().processPanEvent(c1449310ni2.LIZIZ, c1449310ni2.LIZJ, c1449310ni2.LIZLLL, c1449310ni2.LJ, c1449310ni2.LJFF);
                    break;
                case 204:
                    onLongPressEvent(c1449310ni2.LIZIZ, c1449310ni2.LIZJ);
                    break;
                case 205:
                    onScaleEvent(c1449310ni2.LJI, c1449310ni2.LJFF);
                    break;
                case 206:
                    onTapClickEvent(c1449310ni2.LIZIZ, c1449310ni2.LIZJ);
                    break;
                case 207:
                    LiveEffectContext.LJIIIZ(this.LIZ).LJII().LJFF().processTouchEventWithTouchType(c1449310ni2.LJII, c1449310ni2.LIZIZ, c1449310ni2.LIZJ, c1449310ni2.LJIIIIZZ, c1449310ni2.LJIIIZ, c1449310ni2.LJIIJ, c1449310ni2.LJIIJJI);
                    break;
            }
        }
    }

    public void onDoubleClickEvent(float f, float f2) {
        LiveEffectContext.LJIIIZ(this.LIZ).LJII().LJFF().processDoubleClickEvent(f, f2);
    }

    public void onLongPressEvent(float f, float f2) {
        LiveEffectContext.LJIIIZ(this.LIZ).LJII().LJFF().processLongPressEvent(f, f2);
    }

    public void onScaleEvent(float f, float f2) {
        LiveEffectContext.LJIIIZ(this.LIZ).LJII().LJFF().processScaleEvent(f, f2);
    }

    public void onTapClickEvent(float f, float f2) {
        LiveEffectContext.LJIIIZ(this.LIZ).LJII().LJFF().processTouchEvent(f, f2);
    }

    public void onKeyDownEvent(float f, float f2, int i) {
        LiveEffectContext.LJIIIZ(this.LIZ).LJII().LJFF().processTouchDownEvent(f, f2, i);
    }

    public void onKeyUpEvent(float f, float f2, int i) {
        LiveEffectContext.LJIIIZ(this.LIZ).LJII().LJFF().processTouchUpEvent(f, f2, i);
    }
}
