package X;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1718640uiR extends RichEditText {
    public View.OnKeyListener j;
    public final C828290WUm k;

    public static String getManufacturer() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            return "";
        }
        return str.trim();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText, android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        this.j = onKeyListener;
        super.setOnKeyListener(onKeyListener);
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        return super.startActionMode(callback);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i);
            if (zOnTextContextMenuItem && getText().length() <= Constants.LIZLLL) {
                EmojiViewHelper.LJII(this, "FixedEditText.onTextContextMenuItem", "chat_room_input");
            }
            return zOnTextContextMenuItem;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.view.RichEditText, com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        try {
            this.k.onTouchEvent(motionEvent);
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.fix10", "com_ss_android_ugc_aweme_im_widget_FixedEditText__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.w.fix10", "com_ss_android_ugc_aweme_im_widget_FixedEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbstractC1718640uiR(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new C828290WUm(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        View.OnKeyListener onKeyListener = this.j;
        if (onKeyListener != null) {
            return onKeyListener.onKey(this, i, keyEvent);
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback, int i) {
        return super.startActionMode(callback, i);
    }

    public AbstractC1718640uiR(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.k = new C828290WUm(this);
    }
}
