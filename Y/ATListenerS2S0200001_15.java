package Y;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.soloktv.view.FragmentSelectView;

/* loaded from: classes8.dex */
public class ATListenerS2S0200001_15 implements View.OnTouchListener {
    public final int $t;
    public float f2;
    public Object l0 = new RectF();
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS2S0200001_15(FragmentSelectView fragmentSelectView, int i) {
        this.$t = i;
        this.l1 = fragmentSelectView;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$0(Y.ATListenerS2S0200001_15 r8, android.view.View r9, android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS2S0200001_15.onTouch$0(Y.ATListenerS2S0200001_15, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$1(Y.ATListenerS2S0200001_15 r9, android.view.View r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS2S0200001_15.onTouch$1(Y.ATListenerS2S0200001_15, android.view.View, android.view.MotionEvent):boolean");
    }
}
