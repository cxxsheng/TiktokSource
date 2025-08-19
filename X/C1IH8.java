package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase;
import com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter;

/* renamed from: X.1IH8, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IH8 extends OverScrollBounceEffectDecoratorBase {
    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final C1IHD LIZJ() {
        return new C1IHD() { // from class: X.1IHA
            {
                this.LIZ = View.TRANSLATION_X;
            }

            @Override // X.C1IHD
            public final void LIZ(View view) {
                this.LIZIZ = view.getTranslationX();
                this.LIZJ = view.getWidth();
            }
        };
    }

    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final C1IH9 LIZLLL() {
        return new C1IH9() { // from class: X.1IH7
            @Override // X.C1IH9
            public final boolean LIZ(MotionEvent motionEvent, View view) {
                boolean z = false;
                if (motionEvent.getHistorySize() == 0) {
                    return false;
                }
                float y = motionEvent.getY(0) - motionEvent.getHistoricalY(0, 0);
                float x = motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0);
                if (Math.abs(x) < Math.abs(y)) {
                    return false;
                }
                this.LIZ = view.getTranslationX();
                this.LIZIZ = x;
                if (x > 0.0f) {
                    z = true;
                }
                this.LIZJ = z;
                return true;
            }
        };
    }

    public C1IH8(IOverScrollDecoratorAdapter iOverScrollDecoratorAdapter) {
        super(iOverScrollDecoratorAdapter);
    }

    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final void LJI(float f, View view) {
        view.setTranslationX(f);
    }

    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final void LJII(View view, float f, MotionEvent motionEvent) {
        view.setTranslationX(f);
        motionEvent.offsetLocation(f - motionEvent.getX(0), 0.0f);
    }
}
