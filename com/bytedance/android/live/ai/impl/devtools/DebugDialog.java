package com.bytedance.android.live.ai.impl.devtools;

import O.O;
import X.C0Q7I;
import X.C0QAJ;
import X.C1480900oWz;
import X.C1742706lK;
import X.C913880ZmR;
import X.C913900ZmT;
import X.C913920ZmV;
import X.C918900ZuX;
import X.InterfaceC1480980oX7;
import X.InterfaceC1782606rl;
import X.InterfaceC911670Zis;
import Y.ACListenerS258S0000000_2;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.impl.recognition.nlp.NlpRecognizeManager;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import defpackage.v2;
import java.io.File;
import java.util.ArrayDeque;

/* loaded from: classes16.dex */
public class DebugDialog extends DialogFragment implements InterfaceC1480980oX7, InterfaceC1782606rl {
    public C0Q7I imagePicker;
    public NlpRecognizeManager manager;
    public C913920ZmV ocrDebugView;
    public C1742706lK qrCodeScanDebugView;
    public C913880ZmR visionDebugView;

    public /* bridge */ /* synthetic */ void chooseFromMiniApp() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_live_ai_impl_devtools_DebugDialog_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC1480980oX7
    public void onCanceled() {
    }

    @Override // X.InterfaceC1480980oX7
    public /* bridge */ /* synthetic */ void onCustomEmojiPicked(String str, int i) {
    }

    @Override // X.InterfaceC1480980oX7
    public /* bridge */ /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
    }

    @Override // X.InterfaceC1480980oX7
    public /* bridge */ /* synthetic */ void onError(String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public /* bridge */ /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.imagePicker = null;
        NlpRecognizeManager nlpRecognizeManager = this.manager;
        ((ArrayDeque) nlpRecognizeManager.LIZIZ).clear();
        nlpRecognizeManager.LIZJ = false;
        nlpRecognizeManager.LIZLLL.clear();
        ((InterfaceC911670Zis) nlpRecognizeManager.LJ.getValue()).releaseEngine("liveai_nlp");
        this.manager = null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        LinearLayout linearLayout = new LinearLayout(getActivity());
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setPadding(20, 20, 20, 20);
        init(getActivity(), linearLayout);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setView(linearLayout);
        AlertDialog alertDialogCreate = builder.create();
        if (alertDialogCreate != null && (window = alertDialogCreate.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        return alertDialogCreate;
    }

    @Override // X.InterfaceC1782606rl
    public void onImagePicked(int i, int i2) {
        if (this.imagePicker == null) {
            C0Q7I c0q7iCreateImagePicker = ((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).createImagePicker(getActivity(), this, "ai_debug_fragment", i, i2, 100, 100, this, null, null);
            this.imagePicker = c0q7iCreateImagePicker;
            if (c0q7iCreateImagePicker == null) {
                return;
            }
        }
        ((C1480900oWz) this.imagePicker).LJIJ(-1, false, false);
    }

    public void init(final Context context, ViewGroup viewGroup) {
        ScrollView scrollView = new ScrollView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scrollView, new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(scrollView);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -1));
        linearLayout.addView(createPanel(context, "Basic Config", new LinearLayout(context) { // from class: X.04u7
            {
                super(context);
                Switch r2 = new Switch(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, new ViewGroup.LayoutParams(-2, -2));
                r2.setChecked(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(r2, new CompoundButton.OnCheckedChangeListener() { // from class: X.04u8
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    }
                });
                addView(r2);
                Button button = new Button(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, new ViewGroup.LayoutParams(-2, -2));
                button.setText("game push");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS258S0000000_2(1));
                addView(button);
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.BasicConfigView", "com_bytedance_android_live_ai_impl_devtools_BasicConfigView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        }));
        C913880ZmR c913880ZmR = new C913880ZmR(context);
        this.visionDebugView = c913880ZmR;
        c913880ZmR.setImagePickerListener(this);
        linearLayout.addView(createPanel(context, "ML Vision Basic", this.visionDebugView));
        C913920ZmV c913920ZmV = new C913920ZmV(context);
        this.ocrDebugView = c913920ZmV;
        linearLayout.addView(createPanel(context, "ML OCR", c913920ZmV));
        C1742706lK c1742706lK = new C1742706lK(context);
        this.qrCodeScanDebugView = c1742706lK;
        linearLayout.addView(createPanel(context, "批量二维码扫描", c1742706lK));
        linearLayout.addView(createPanel(context, "Audio ASR", new C918900ZuX(context)));
        if (this.manager == null) {
            this.manager = new NlpRecognizeManager();
        }
        View c913900ZmT = new C913900ZmT(context, this.manager);
        linearLayout.addView(createPanel(context, "Nlp", c913900ZmT));
        scrollView.addView(c913900ZmT);
    }

    public void com_bytedance_android_live_ai_impl_devtools_DebugDialog_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        if (this.imagePicker != null) {
            if (LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE.INSTANCE.getValue().booleanValue()) {
                ((C1480900oWz) this.imagePicker).LJIILJJIL(i, i2, intent);
            } else {
                ((C1480900oWz) this.imagePicker).LJIILIIL(i, i2, intent);
            }
        }
    }

    private LinearLayout createPanel(Context context, String str, View view) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 20, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(2, ViewCompat.MEASURED_STATE_MASK);
        linearLayout.setBackground(gradientDrawable);
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388611;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        linearLayout.addView(textView);
        linearLayout.addView(view);
        return linearLayout;
    }

    @Override // X.InterfaceC1480980oX7
    public void onPicked(String str, String str2, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) {
        if (!new File(str).exists()) {
            ToastUtil.centerToast("图片不存在...");
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 2;
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            C913880ZmR c913880ZmR = this.visionDebugView;
            if (c913880ZmR != null) {
                c913880ZmR.a = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                c913880ZmR.e.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.dev2.deb25", "opic6", "java/lang/Exception", ProfileManager.VERSION);
            ToastUtil.centerToast(O.C("图片加载失败: ", e.getMessage()));
        }
    }
}
