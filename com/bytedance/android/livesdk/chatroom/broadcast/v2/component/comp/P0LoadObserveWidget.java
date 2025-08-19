package com.bytedance.android.livesdk.chatroom.broadcast.v2.component.comp;

import X.C0BUW;
import X.C1453030no2;
import X.C1453160noF;
import X.C1528305rq;
import X.C1559805wv;
import X.C1634230sWI;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.vcloud.vctrace.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class P0LoadObserveWidget extends C0BUW {
    @Override // X.C0BUW
    public final void Ig() {
    }

    @Override // X.C0BUW, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C1453030no2 c1453030no2;
        C1453160noF c1453160noF;
        C1453160noF c1453160noF2;
        C1453160noF c1453160noF3;
        super.onCreate();
        ViewGroup viewGroup = this.containerView;
        C1453030no2 c1453030no22 = this.a;
        if (c1453030no22 != null && (c1453160noF2 = c1453030no22.e) != null && c1453160noF2.LIZ && (c1453160noF3 = c1453030no22.e) != null && c1453160noF3.LIZIZ && C1559805wv.LIZ.getValue().booleanValue() && viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        if (C1559805wv.LIZ.getValue().booleanValue() && (c1453030no2 = this.a) != null && (c1453160noF = c1453030no2.e) != null && c1453160noF.LIZIZ) {
            ALogger.i("P0LoadObserveWidget", "onCreate");
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1528305rq.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1061), 456), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(BuildConfig.VERSION_CODE), 456));
        }
    }
}
