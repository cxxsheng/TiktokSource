package X;

import Y.ACListenerS59S0100000_22;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.impl.recognition.nlp.NlpRecognizeManager;
import com.bytedance.android.live.ai.impl.recognition.nlp.task.NlpRecognizeException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0ZmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913900ZmT extends LinearLayout implements InterfaceC913750ZmE {
    public int a;
    public String b;
    public final NlpRecognizeManager c;

    @Override // X.InterfaceC913750ZmE
    public final void LJIIIZ(NlpRecognizeException nlpRecognizeException) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Recognize failed: ");
        sb.append(nlpRecognizeException.getCode());
        ToastUtil.centerToast(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC913750ZmE
    public final void LJIJI(C913760ZmF c913760ZmF) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Recognize success: ");
        sb.append(c913760ZmF.LIZ);
        ToastUtil.centerToast(StringBuilderCache.release(sb));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.NlpConfigView", "com_bytedance_android_live_ai_impl_devtools_NlpConfigView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C913900ZmT(Context context, NlpRecognizeManager nlpRecognizeManager) {
        super(context);
        this.b = "";
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
        final EditText editText = new EditText(context);
        editText.setHint("input text");
        editText.setTransformationMethod(null);
        addView(editText);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        RadioGroup radioGroup = new RadioGroup(context);
        radioGroup.setOrientation(0);
        RadioButton radioButton = new RadioButton(context);
        radioButton.setText("Negative");
        RadioButton radioButton2 = new RadioButton(context);
        radioButton2.setText("Gift");
        radioGroup.addView(radioButton);
        radioGroup.addView(radioButton2);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.0ZmU
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, i);
                this.LIZIZ.a = radioGroup2.indexOfChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                this.LIZIZ.b = editText.getText().toString();
            }
        });
        linearLayout.addView(radioGroup);
        addView(linearLayout);
        Button button = new Button(context);
        button.setText("Run");
        button.setTransformationMethod(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS59S0100000_22(this, 0));
        addView(button);
        NlpRecognizeManager nlpRecognizeManager2 = this.c;
        if (nlpRecognizeManager2 != null && !nlpRecognizeManager2.LIZLLL.contains(this)) {
            nlpRecognizeManager2.LIZLLL.add(this);
        }
        this.c = nlpRecognizeManager;
    }
}
