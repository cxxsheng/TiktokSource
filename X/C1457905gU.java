package X;

import Y.ACListenerS40S0100000_2;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function0;

/* renamed from: X.05gU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1457905gU extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public EditText a;
    public View b;
    public View c;
    public View d;
    public final InputMethodManager e;
    public InterfaceC1457805gT f;
    public final String g;
    public int h;
    public String i;
    public Function0<Integer> j;

    public void LJ(int i) {
    }

    public int getLayout() {
        return R.layout.__res_0x7f0d20a8;
    }

    public TextWatcher getTextWatcher() {
        return null;
    }

    public void LIZJ() {
        LIZ();
    }

    public void LIZLLL() {
        EditText editText = this.a;
        if (editText != null) {
            editText.requestFocus();
        }
        setVisibility(0);
    }

    public final void LIZ() {
        InputMethodManager inputMethodManager;
        EditText editText = this.a;
        if (editText != null && (inputMethodManager = this.e) != null) {
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    public String getText() {
        EditText editText = this.a;
        if (editText != null && editText.getEditableText() != null) {
            return this.a.getEditableText().toString();
        }
        return null;
    }

    public void setEffectTextChangeListener(InterfaceC1457805gT interfaceC1457805gT) {
        this.f = interfaceC1457805gT;
    }

    public void setMaxTextCount(int i) {
        this.h = i;
    }

    public void setTopMarginSupplier(Function0<Integer> function0) {
        this.j = function0;
    }

    public void setHintText(String str) {
        if (this.a != null && !TextUtils.isEmpty(str)) {
            this.a.setHint(str);
        }
    }

    public void setText(String str) {
        EditText editText = this.a;
        if (editText != null && str != null) {
            editText.setText(str);
            int length = str.length();
            if (length <= this.a.getText().length()) {
                this.a.setSelection(length);
            }
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.tex.EffectTextInputView", "com_ss_android_ugc_aweme_sticker_types_ar_text_EffectTextInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZIZ(AppCompatActivity appCompatActivity) {
        setVisibility(8);
        this.c = LayoutInflater.from(appCompatActivity).inflate(getLayout(), this);
        this.a = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hi__res_0x7f0a34b6);
        TextWatcher textWatcher = getTextWatcher();
        if (textWatcher != null) {
            this.a.addTextChangedListener(textWatcher);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zjx);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4519));
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zub);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 4520));
    }

    public C1457905gU(AppCompatActivity appCompatActivity, AttributeSet attributeSet) {
        super(appCompatActivity, attributeSet);
        LIZIZ(appCompatActivity);
        this.e = (InputMethodManager) appCompatActivity.getSystemService("input_method");
        this.g = appCompatActivity.getResources().getString(R.string.__res_0x7f1173e8);
    }
}
