package X;

import android.content.Context;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.0Ws3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840920Ws3 extends RelativeLayout {
    public EditText a;
    public TextView b;
    public TextWatcher c;

    public TextView getConfirmTextView() {
        return this.b;
    }

    public EditText getEditText() {
        return this.a;
    }

    public void setTextChangedListener(TextWatcher textWatcher) {
        TextWatcher textWatcher2 = this.c;
        if (textWatcher2 != null) {
            this.a.removeTextChangedListener(textWatcher2);
        }
        this.c = textWatcher;
        if (textWatcher != null) {
            this.a.addTextChangedListener(textWatcher);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.v.ke.key4", "com_bytedance_bdp_app_interactgame_view_keyboard_KeyboardInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C840920Ws3(Context context) throws InterruptedException {
        super(context);
        try {
            View viewInflate = RelativeLayout.inflate(context, R.layout.__res_0x7f0d24e4, this);
            this.a = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q30);
            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nlk);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.v.ke.key4", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("KeyboardInputView", th);
            try {
                Thread.sleep(200L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.v.ke.key4", "inv", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("KeyboardInputView", e);
            }
        }
    }
}
