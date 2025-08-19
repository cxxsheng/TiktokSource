package Y;

import X.C0GY6;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.AwemeDraftPreviewHolder;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ATListenerS618S0100000_9 implements View.OnTouchListener {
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

    public ATListenerS618S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$2(ATListenerS618S0100000_9 aTListenerS618S0100000_9, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((InspireSearchScene) aTListenerS618S0100000_9.l0).LLLFF(false);
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS618S0100000_9 aTListenerS618S0100000_9, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((InspireSearchScene) aTListenerS618S0100000_9.l0).LLLFF(false);
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS618S0100000_9 aTListenerS618S0100000_9, View view, MotionEvent motionEvent) {
        Function1<MotionEvent, Unit> function1 = ((C0GY6) aTListenerS618S0100000_9.l0).c;
        if (function1 != null) {
            Intrinsics.checkNotNull(motionEvent);
            function1.invoke(motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS618S0100000_9 aTListenerS618S0100000_9, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((AwemeDraftPreviewHolder) aTListenerS618S0100000_9.l0).getClass();
            AwemeDraftPreviewHolder awemeDraftPreviewHolder = (AwemeDraftPreviewHolder) aTListenerS618S0100000_9.l0;
            BriefAwemeDraft briefAwemeDraft = awemeDraftPreviewHolder.a;
            if (briefAwemeDraft != null) {
                awemeDraftPreviewHolder.e.qp(awemeDraftPreviewHolder.getAdapterPosition(), briefAwemeDraft, true ^ briefAwemeDraft.LJFF());
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS618S0100000_9 aTListenerS618S0100000_9, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((BriefDraftPreviewHolder) aTListenerS618S0100000_9.l0).getClass();
            BriefDraftPreviewHolder briefDraftPreviewHolder = (BriefDraftPreviewHolder) aTListenerS618S0100000_9.l0;
            BriefAwemeDraft briefAwemeDraft = briefDraftPreviewHolder.a;
            if (briefAwemeDraft != null) {
                briefDraftPreviewHolder.e.qp(briefDraftPreviewHolder.getAdapterPosition(), briefAwemeDraft, true ^ briefAwemeDraft.LJFF());
                return false;
            }
            return false;
        }
        return false;
    }
}
