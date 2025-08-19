package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.ui;

import X.C0PBC;
import X.C0XNL;
import X.C1621210sBI;
import X.InterfaceC1621510sBm;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class OptionNormalView extends ConstraintLayout {
    public TextView a;
    public ImageView b;
    public LiveSwitchButton c;
    public TextView d;
    public final CompositeDisposable e;

    public final ImageView getIvTitleAbout() {
        return this.b;
    }

    public final LiveSwitchButton getSwitchButton() {
        return this.c;
    }

    public final TextView getTvDesc() {
        return this.d;
    }

    public final TextView getTvTitle() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.clear();
    }

    public final void setIvTitleAbout(ImageView imageView) {
        this.b = imageView;
    }

    public final void setSwitchButton(LiveSwitchButton liveSwitchButton) {
        this.c = liveSwitchButton;
    }

    public final void setTvDesc(TextView textView) {
        this.d = textView;
    }

    public final void setTvTitle(TextView textView) {
        this.a = textView;
    }

    public final void E1(boolean z) {
        CharSequence text;
        String string;
        String str;
        LiveAccessibilityHelper.LJIIJJI(this.c);
        setImportantForAccessibility(1);
        TextView textView = this.a;
        if (textView != null && (text = textView.getText()) != null && (string = text.toString()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(' ');
            if (z) {
                str = "开启";
            } else {
                str = "关闭";
            }
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                setContentDescription(strRelease);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.settingpanel.ui.OptionNormalView", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_settingpanel_ui_OptionNormalView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(final C1621210sBI model) {
        Intrinsics.checkNotNullParameter(model, "model");
        RxUtilKt.LIZIZ(C0PBC.LIZJ(model.LIZLLL).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 639), 397)), this.e);
        RxUtilKt.LIZIZ(C0PBC.LIZJ(model.LJII).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 640), 397)), this.e);
        LiveSwitchButton liveSwitchButton = this.c;
        if (liveSwitchButton != null) {
            liveSwitchButton.setChecked(((Boolean) model.LJFF.c).booleanValue());
            E1(((Boolean) model.LJFF.c).booleanValue());
            liveSwitchButton.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.07Yl
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton2, boolean z) {
                    model.LJ.LIZJ(Boolean.valueOf(z));
                    this.E1(z);
                }
            });
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            if (model.LIZJ) {
                UtilityKotlinExtentionsKt.LJIL(imageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS41S0100000_3(model, 154));
            } else {
                UtilityKotlinExtentionsKt.LJIJI(imageView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionNormalView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(16);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4330, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ConstraintLayout.LayoutParams(-1, -2));
        viewInflate.setPadding(0, 0, 0, iLJIIJ);
        setImportantForAccessibility(1);
        setFocusable(true);
        setClickable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(context, this, 128));
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2qm_res_0x7f0abaaa);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mif);
        this.c = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zmd);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1i0_res_0x7f0ab328);
        this.e = new CompositeDisposable();
    }
}
