package X;

import android.content.Context;
import android.text.TextWatcher;
import android.util.ArrayMap;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import org.json.JSONObject;

/* renamed from: X.0J3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C489910J3a extends RelativeLayout {
    public EditText a;
    public TextView b;
    public TextWatcher c;
    public boolean d;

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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.ke.key4", "com_minigame_merge_miniapp_view_keyboard_KeyboardInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C489910J3a(Context context) throws InterruptedException {
        super(context);
        try {
            View viewInflate = RelativeLayout.inflate(context, R.layout.__res_0x7f0d258b, this);
            this.a = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q31);
            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nlk);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.v.ke.key4", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.e("KeyboardInputView", th);
            try {
                C477550IhK c477550IhK = new C477550IhK();
                ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 5001);
                ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "KeyboardHeightProvider inflator fail");
                JSONObject jSONObjectLIZ = c477550IhK.LIZ();
                C477550IhK c477550IhK2 = new C477550IhK();
                ((ArrayMap) c477550IhK2.LIZIZ).put("throwable", th.toString());
                C486640Ivz.LIZ(null, null, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
                Thread.sleep(200L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.ke.key4", "inv", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("KeyboardInputView", th);
            }
        }
    }
}
