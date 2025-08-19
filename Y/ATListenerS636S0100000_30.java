package Y;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.EditText;
import com.bytedance.android.live.core.utils.InputMethodUtil;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.StickerSearchBox;
import com.bytedance.android.livesdk.chatroom.ui.EditIntroductionFragment;
import com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialogV2;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes25.dex */
public class ATListenerS636S0100000_30 implements View.OnTouchListener {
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
            default:
                return false;
        }
    }

    public ATListenerS636S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$3(ATListenerS636S0100000_30 aTListenerS636S0100000_30, View view, MotionEvent motionEvent) {
        if (((RoomIntroDialogV2) aTListenerS636S0100000_30.l0).isKeyboardShowing()) {
            InputMethodUtil.hideImm(((RoomIntroDialogV2) aTListenerS636S0100000_30.l0).introEditView);
            TextCorrectionEditText textCorrectionEditText = ((RoomIntroDialogV2) aTListenerS636S0100000_30.l0).introEditView;
            if (textCorrectionEditText != null) {
                textCorrectionEditText.clearFocus();
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS636S0100000_30 aTListenerS636S0100000_30, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2) {
            ((LiveStickerDialog) aTListenerS636S0100000_30.l0).hideKeyboard();
            StickerSearchBox stickerSearchBox = (StickerSearchBox) ((LiveStickerDialog) aTListenerS636S0100000_30.l0)._$_findCachedViewById(R.id.w44);
            if (stickerSearchBox != null) {
                stickerSearchBox.E1(false);
            }
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS636S0100000_30 aTListenerS636S0100000_30, View view, MotionEvent motionEvent) {
        EditText editText;
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        int action = motionEvent.getAction() & 255;
        if (action != 1) {
            if (action == 2 && (editText = ((EditIntroductionFragment) aTListenerS636S0100000_30.l0).mEditView) != null) {
                editText.setFocusable(false);
            }
        } else {
            ((EditIntroductionFragment) aTListenerS636S0100000_30.l0).resetEditStatus();
            ViewParent parent2 = view.getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$0(Y.ATListenerS636S0100000_30 r8, android.view.View r9, android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS636S0100000_30.onTouch$0(Y.ATListenerS636S0100000_30, android.view.View, android.view.MotionEvent):boolean");
    }
}
