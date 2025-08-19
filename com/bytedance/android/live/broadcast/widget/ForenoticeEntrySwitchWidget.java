package com.bytedance.android.live.broadcast.widget;

import X.C1420370mxM;
import X.InterfaceC1448670nh0;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.presenter.ForenoticeSettingPresenter;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ForenoticeEntrySwitchWidget extends LiveRecyclableWidget {
    public final int a;
    public final ForenoticeSettingPresenter b;
    public ImageView c;
    public TextView d;
    public ImageView e;
    public TextView f;
    public ImageView g;
    public TextView h;
    public View i;
    public View j;
    public View k;
    public final Lazy l;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e36;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public final InterfaceC1448670nh0 Jg() {
        return (InterfaceC1448670nh0) this.l.getValue();
    }

    public final int Ig(boolean z) {
        if (z) {
            return Jg().LJIILLIIL();
        }
        return Jg().LJIILL();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = (ImageView) findViewById(R.id.edh);
        this.d = (TextView) findViewById(R.id.edi);
        this.e = (ImageView) findViewById(R.id.fs7);
        this.f = (TextView) findViewById(R.id.fs8);
        this.j = findViewById(R.id.fs6);
        this.i = findViewById(R.id.u06);
        this.k = findViewById(R.id.edg);
        if (C1420370mxM.LIZ.getValue().booleanValue()) {
            View view = this.i;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            this.g = (ImageView) findViewById(R.id.u07);
            this.h = (TextView) findViewById(R.id.u08);
            LiveAccessibilityHelper.LIZLLL(this.i, new AccessibilityDelegateCompat() { // from class: X.0nh2
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    CharSequence text;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setCheckable(true);
                    info.setChecked(this.a.b.l);
                    info.setClassName(CheckBox.class.getName());
                    TextView textView = this.a.h;
                    if (textView != null) {
                        text = textView.getText();
                    } else {
                        text = null;
                    }
                    info.setContentDescription(text);
                }
            });
        } else {
            View view2 = this.i;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
            }
        }
        LiveAccessibilityHelper.LIZLLL(this.k, new AccessibilityDelegateCompat() { // from class: X.0nh4
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                CharSequence text;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setEnabled(false);
                info.setCheckable(true);
                info.setChecked(true);
                info.setClassName(CheckBox.class.getName());
                TextView textView = this.a.d;
                if (textView != null) {
                    text = textView.getText();
                } else {
                    text = null;
                }
                info.setContentDescription(text);
            }
        });
        LiveAccessibilityHelper.LIZLLL(this.j, new AccessibilityDelegateCompat() { // from class: X.0nh3
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                CharSequence text;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setCheckable(true);
                info.setChecked(this.a.b.f5610m);
                info.setClassName(CheckBox.class.getName());
                TextView textView = this.a.f;
                if (textView != null) {
                    text = textView.getText();
                } else {
                    text = null;
                }
                info.setContentDescription(text);
            }
        });
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(Jg().LIZ()));
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(Jg().LIZ()));
        }
        TextView textView3 = this.h;
        if (textView3 != null) {
            textView3.setTextColor(UtilityKotlinExtentionsKt.LJIILIIL(Jg().LIZ()));
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setImageResource(Jg().LJIIZILJ());
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            imageView2.setImageResource(Ig(this.b.f5610m));
        }
        ImageView imageView3 = this.g;
        if (imageView3 != null) {
            imageView3.setImageResource(Ig(this.b.l));
        }
        View view = this.j;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 79));
        }
        View view2 = this.i;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 80));
        }
    }

    public ForenoticeEntrySwitchWidget(int i, ForenoticeSettingPresenter mPresenter) {
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        this.a = i;
        this.b = mPresenter;
        this.l = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 247));
    }
}
