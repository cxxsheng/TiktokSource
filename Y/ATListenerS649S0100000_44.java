package Y;

import X.C18Z2;
import X.C19CE;
import X.C19CH;
import X.C21395918hW;
import X.InterfaceC21350518aC;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ATListenerS649S0100000_44 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS649S0100000_44(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS649S0100000_44 aTListenerS649S0100000_44, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((InterfaceC21350518aC) aTListenerS649S0100000_44.l0).LIZIZ(motionEvent.getRawX(), motionEvent.getRawY());
            return false;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS649S0100000_44 aTListenerS649S0100000_44, View view, MotionEvent motionEvent) {
        if (((C21395918hW) aTListenerS649S0100000_44.l0).LJIIIZ) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            return true;
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS649S0100000_44 aTListenerS649S0100000_44, View view, MotionEvent motionEvent) {
        C19CH c19ch = ((C19CE) aTListenerS649S0100000_44.l0).LIZJ;
        if (c19ch != null) {
            c19ch.LIZIZ.cancel();
            c19ch.LIZ.onCancel();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS649S0100000_44 aTListenerS649S0100000_44, View view, MotionEvent motionEvent) {
        C18Z2 this$0 = (C18Z2) aTListenerS649S0100000_44.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() == 1) {
            this$0.LIZLLL.LIZIZ(null, 0, new PointF(motionEvent.getRawX(), motionEvent.getRawY()), new JSONObject(), new JSONObject());
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$2(Y.ATListenerS649S0100000_44 r5, android.view.View r6, android.view.MotionEvent r7) {
        /*
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate r1 = (com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate) r1
            float r0 = r7.getX()
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r1.LJIIJJI = r0
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate r1 = (com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate) r1
            float r0 = r7.getY()
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r1.LJIIL = r0
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate r0 = (com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate) r0
            android.widget.TextView r0 = r0.LIZIZ
            android.text.method.MovementMethod r0 = r0.getMovementMethod()
            r4 = 0
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate r0 = (com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate) r0
            boolean r0 = r0.LIZLLL()
            if (r0 != 0) goto L5c
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate r0 = (com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate) r0
            android.widget.TextView r0 = r0.LIZIZ
            android.text.Spannable r3 = X.C1077180e1p.LIZIZ(r0)
            if (r3 == 0) goto L5c
            java.lang.Object r2 = r5.l0
            com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate r2 = (com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate) r2
            android.widget.TextView r0 = r2.LIZIZ
            android.text.method.MovementMethod r1 = r0.getMovementMethod()
            android.widget.TextView r0 = r2.LIZIZ
            boolean r0 = r1.onTouchEvent(r0, r3, r7)
            if (r0 == 0) goto L5c
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate r1 = (com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate) r1
            java.lang.String r0 = "2"
            r1.LIZ(r0)
        L5a:
            r4 = 1
        L5b:
            return r4
        L5c:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate r0 = (com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechSelectionDelegate) r0
            android.view.GestureDetector r0 = r0.LJIILIIL
            boolean r0 = r0.onTouchEvent(r7)
            if (r0 == 0) goto L5b
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS649S0100000_44.onTouch$2(Y.ATListenerS649S0100000_44, android.view.View, android.view.MotionEvent):boolean");
    }
}
