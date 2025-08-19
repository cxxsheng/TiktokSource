package X;

import android.content.ClipData;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.GradientEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0rj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1603670rj0 extends GradientEditText {
    public static final TokenCert d = TokenCert.with("bpea-live_comment_paste");
    public int c;

    public void setTextEmojiSize(int i) {
        this.c = i;
    }

    public C1603670rj0(Context context) {
        super(context);
        this.c = C1621630sBy.LIZJ(16.0f);
    }

    @Override // com.bytedance.android.live.core.widget.GradientEditText, com.bytedance.android.live.core.widget.LiveEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.emo26", "com_bytedance_android_livesdk_widget_EmojiEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            try {
                ClipData clipDataLIZ = C0W7F.LIZ(d);
                if (clipDataLIZ != null && clipDataLIZ.getItemAt(0) != null && clipDataLIZ.getItemAt(0).getText() != null) {
                    getText().insert(getSelectionStart(), C1585110rF4.LIZ().LIZJ(clipDataLIZ.getItemAt(0).getText().toString(), this.c));
                    return true;
                }
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.emo26", "otecon5men1it", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                ALogger.i("EmojiEditView", "getClipData error");
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(C1585110rF4.LIZ().LIZJ(charSequence, this.c), bufferType);
    }
}
