package X;

import Y.ACListenerS17S0200000_3;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS5S0300000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.impl.recognition.vision.task.DetectTaskException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0ZmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913880ZmR extends LinearLayout implements InterfaceC913700Zm9 {
    public static EditText j;
    public static EditText k;
    public Bitmap a;
    public int b;
    public int c;
    public int d;
    public ImageView e;
    public InterfaceC1782606rl f;
    public final C913550Zlu g;
    public final C913540Zlt h;
    public final C913560Zlv i;

    @Override // X.InterfaceC913700Zm9
    public final void LJII(int i, Bitmap bitmap) {
    }

    public void setImagePickerListener(InterfaceC1782606rl interfaceC1782606rl) {
        this.f = interfaceC1782606rl;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.VisionDebugView", "com_bytedance_android_live_ai_impl_devtools_VisionDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C913880ZmR(Context context) {
        super(context);
        this.g = new C913550Zlu();
        this.h = new C913540Zlt();
        this.i = new C913560Zlv();
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
        EditText editText = new EditText(context);
        editText.setHint("image url");
        editText.setText("https://pica.zhimg.com/v2-e797aa73c3715a10146248b3e51c618f_720w.jpg");
        editText.setTransformationMethod(null);
        addView(editText);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        TextView textView = new TextView(context);
        textView.setText("image size(w * h)");
        EditText editText2 = new EditText(context);
        j = editText2;
        editText2.setInputType(2);
        j.setHint("w");
        j.setText(GeckoXAdapter.INVALID_BUCKET_ID);
        EditText editText3 = new EditText(context);
        k = editText3;
        editText3.setInputType(2);
        k.setHint("h");
        k.setText(GeckoXAdapter.INVALID_BUCKET_ID);
        linearLayout.addView(textView);
        linearLayout.addView(j);
        linearLayout.addView(k);
        addView(linearLayout);
        Button button = new Button(context);
        button.setText("download image from url");
        button.setTransformationMethod(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS17S0200000_3(editText, this, 0));
        addView(button);
        Button button2 = new Button(context);
        button2.setText("select photo");
        button2.setTransformationMethod(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS41S0100000_3(this, 13));
        addView(button2);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        RadioGroup radioGroup = new RadioGroup(context);
        radioGroup.setOrientation(0);
        RadioButton radioButton = new RadioButton(context);
        radioButton.setText("色情检测");
        RadioButton radioButton2 = new RadioButton(context);
        radioButton2.setText("OCR");
        RadioButton radioButton3 = new RadioButton(context);
        radioButton3.setText("二维码扫描");
        radioGroup.addView(radioButton);
        radioGroup.addView(radioButton2);
        radioGroup.addView(radioButton3);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.0ZmS
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                this.LIZ.b = radioGroup2.indexOfChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, i));
            }
        });
        linearLayout2.addView(radioGroup);
        addView(linearLayout2);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, new ViewGroup.LayoutParams(-1, -2));
        EditText editText4 = new EditText(context);
        editText4.setWidth(150);
        editText4.setHint("count");
        editText4.setTransformationMethod(null);
        editText4.setText(ProfileManager.VERSION);
        editText4.setInputType(2);
        linearLayout3.addView(editText4);
        EditText editText5 = new EditText(context);
        editText5.setWidth(150);
        editText5.setHint("interval");
        editText5.setTransformationMethod(null);
        editText5.setText("2000");
        editText5.setInputType(2);
        linearLayout3.addView(editText5);
        Button button3 = new Button(context);
        button3.setText("Run");
        button3.setTransformationMethod(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS5S0300000_3(editText4, editText5, this, 0));
        linearLayout3.addView(button3);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setMaxHeight(180);
        this.e.setMaxWidth(320);
        this.e.setContentDescription("orginal image");
        addView(linearLayout3);
        addView(this.e);
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIIIIZZ(int i, Bitmap bitmap, C913570Zlw c913570Zlw) {
        Context context = getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result: ");
        sb.append(c913570Zlw.LIZ);
        ToastUtil.systemToast(context, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIILL(int i, Bitmap bitmap, C913570Zlw c913570Zlw, DetectTaskException detectTaskException) {
        Context context = getContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(detectTaskException.getMessage());
        ToastUtil.systemToast(context, StringBuilderCache.release(sb));
    }
}
