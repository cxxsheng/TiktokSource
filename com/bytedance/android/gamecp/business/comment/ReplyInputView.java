package com.bytedance.android.gamecp.business.comment;

import X.AnonymousClass0536;
import X.C0XNL;
import X.C826900WPd;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class ReplyInputView extends LinearLayout {
    public final EditText a;
    public final TextView b;
    public ImageView c;
    public final AnonymousClass0536 d;

    public final ImageView getMPublish() {
        return this.c;
    }

    public final void setMPublish(ImageView imageView) {
        this.c = imageView;
    }

    public final void setHintText(String str) {
        EditText editText = this.a;
        if (editText != null) {
            editText.setHint(str);
        }
    }

    public final void setOnInputClickListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        TextView textView = this.b;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(action, 68));
        }
    }

    public final void setOnSendClickListener(Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ImageView imageView = this.c;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(this, action, 16));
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.ReplyInputView", "com_bytedance_android_gamecp_business_comment_ReplyInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0536, android.text.TextWatcher] */
    public ReplyInputView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r5 = new TextWatcher() { // from class: X.0536
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                if (StringsKt__StringsKt.trim((CharSequence) String.valueOf(editable)).toString().length() > 0) {
                    ImageView mPublish = this.getMPublish();
                    if (mPublish != null) {
                        mPublish.setImageResource(R.drawable.__res_0x7f082250);
                        return;
                    }
                    return;
                }
                ImageView mPublish2 = this.getMPublish();
                if (mPublish2 == null) {
                    return;
                }
                mPublish2.setImageResource(R.drawable.__res_0x7f082251);
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (charSequence != null && charSequence.length() != 0 && charSequence.length() > 150) {
                    Intrinsics.checkNotNull(charSequence, "null cannot be cast to non-null type android.text.Editable");
                    Editable editable = (Editable) charSequence;
                    editable.delete(150, editable.length());
                    Resources resources = context.getResources();
                    if (resources != null) {
                        ToastUtil.LIZIZ(resources.getString(R.string.__res_0x7f1198eb, "150"), 0);
                    }
                }
            }
        };
        this.d = r5;
        setOrientation(0);
        setPadding(C826900WPd.LIZIZ(16.0f), C826900WPd.LIZIZ(9.0f), C826900WPd.LIZIZ(16.0f), C826900WPd.LIZIZ(9.0f));
        setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082289));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 1.0f);
        EditText editText = new EditText(context);
        this.a = editText;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(editText, layoutParams);
        editText.setMinLines(1);
        editText.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082179));
        editText.setPadding(C826900WPd.LIZIZ(10.0f), C826900WPd.LIZIZ(10.0f), C826900WPd.LIZIZ(10.0f), C826900WPd.LIZIZ(10.0f));
        editText.setHint(C826900WPd.LJIIJ(R.string.__res_0x7f119849));
        editText.setHintTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
        editText.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cc8));
        editText.setTextSize(13.0f);
        editText.setImeOptions(268435456);
        editText.addTextChangedListener(r5);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(13.0f);
        textView.setTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd1));
        textView.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119849));
        textView.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082178));
        textView.setPadding(C826900WPd.LIZIZ(10.0f), C826900WPd.LIZIZ(10.0f), C826900WPd.LIZIZ(10.0f), C826900WPd.LIZIZ(10.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C826900WPd.LIZIZ(22.0f), C826900WPd.LIZIZ(22.0f));
        layoutParams2.leftMargin = C826900WPd.LIZIZ(12.0f);
        layoutParams2.bottomMargin = C826900WPd.LIZIZ(7.0f);
        layoutParams2.gravity = 80;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f082251);
        }
        UtilityKotlinExtentionsKt.LJIIIIZZ(editText);
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(imageView3);
        }
        UtilityKotlinExtentionsKt.LJIIJ(textView);
        addView(editText);
        addView(textView);
        addView(this.c);
    }
}
