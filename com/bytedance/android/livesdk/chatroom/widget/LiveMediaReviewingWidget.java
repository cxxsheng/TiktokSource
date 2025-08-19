package com.bytedance.android.livesdk.chatroom.widget;

import X.C04YG;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import X.ViewOnClickListenerC1187404dx;
import Y.AConsumerS90S0100000_2;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;

/* loaded from: classes23.dex */
public final class LiveMediaReviewingWidget extends LiveRecyclableWidget {
    public final Lazy a = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(69));
    public Button b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public RoomContext f;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f8c;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Button button = this.b;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, ViewOnClickListenerC1187404dx.a);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setSelected(true);
        }
    }

    public final void Ig(Integer num) {
        if (num != null && num.intValue() == 2) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a62d));
            }
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a629));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ef7));
            }
            Button button = this.b;
            if (button != null) {
                button.setVisibility(0);
            }
            Button button2 = this.b;
            if (button2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, ViewOnClickListenerC1187404dx.a);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        Integer value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCm1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCm12;
        this.f = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        this.b = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o8r);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o8o);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o8p);
        this.e = textView;
        if (textView != null) {
            textView.setSelected(false);
        }
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.o8q);
        RoomContext roomContext = this.f;
        if (roomContext != null && (interfaceC1162204ZtCm12 = roomContext.cm1()) != null) {
            value = interfaceC1162204ZtCm12.getValue();
        } else {
            value = null;
        }
        Ig(value);
        RoomContext roomContext2 = this.f;
        if (roomContext2 != null && (interfaceC1162204ZtCm1 = roomContext2.cm1()) != null && (observableOnValueChanged = interfaceC1162204ZtCm1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 108), 62))) != null) {
            ((CompositeDisposable) this.a.getValue()).add(disposableSubscribe);
        }
    }
}
