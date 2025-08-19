package Y;

import X.C0S6A;
import X.C0S6B;
import X.C0S6G;
import X.C0S6H;
import X.C715290Ruu;
import X.InterfaceC717640Ryh;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ATListenerS446S0200000_17 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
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

    public ATListenerS446S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$0(ATListenerS446S0200000_17 aTListenerS446S0200000_17, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || ((C0S6H) aTListenerS446S0200000_17.l0).getAdapterPosition() == -1) {
            return false;
        }
        ((C0S6B) aTListenerS446S0200000_17.l1).c = ((C0S6H) aTListenerS446S0200000_17.l0).getAdapterPosition();
        ((C0S6H) aTListenerS446S0200000_17.l0).a.requestFocus();
        ((C0S6B) aTListenerS446S0200000_17.l1).e.invoke(((C0S6H) aTListenerS446S0200000_17.l0).a);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS446S0200000_17 aTListenerS446S0200000_17, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || ((C0S6G) aTListenerS446S0200000_17.l0).getAdapterPosition() == -1) {
            return false;
        }
        ((C0S6A) aTListenerS446S0200000_17.l1).c = ((C0S6G) aTListenerS446S0200000_17.l0).getAdapterPosition();
        ((C0S6G) aTListenerS446S0200000_17.l0).a.requestFocus();
        UtteranceWithWords utteranceWithWords = ((C0S6A) aTListenerS446S0200000_17.l1).a.get(((C0S6G) aTListenerS446S0200000_17.l0).getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(utteranceWithWords, "get(...)");
        ((C0S6A) aTListenerS446S0200000_17.l1).e.LIZ(0L, r4.duration() * 1000);
        InterfaceC717640Ryh interfaceC717640Ryh = ((C0S6A) aTListenerS446S0200000_17.l1).e;
        C715290Ruu c715290RuuLIZLLL = C715290Ruu.LIZLLL(r5.getStartTime() + 30);
        Intrinsics.checkNotNullExpressionValue(c715290RuuLIZLLL, "unskippableSeekTo(...)");
        interfaceC717640Ryh.LIZIZ(c715290RuuLIZLLL);
        ((C0S6A) aTListenerS446S0200000_17.l1).d.LJJIIJ.invoke(utteranceWithWords.getStickerUUID());
        ((C0S6A) aTListenerS446S0200000_17.l1).e.LLIL();
        ((C0S6A) aTListenerS446S0200000_17.l1).g.invoke(((C0S6G) aTListenerS446S0200000_17.l0).a);
        return false;
    }
}
