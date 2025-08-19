package com.bytedance.android.live.anchorlink.utils;

import X.C1637570sbg;
import X.C17I5;
import X.C17I6;
import X.C17I7;
import X.C17I8;
import X.C20991116yQ;
import X.C641940Ozt;
import X.C945080aal;
import X.InterfaceC21048517Ii;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS168S1100000_43;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class MultiChannelOptManager {
    public final InterfaceC21048517Ii LIZ;
    public final Integer LIZIZ = new SettingKey<Integer>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$MULTI_ANCHOR_CROSS_CHANNEL_CHECK_ENABLE
    }.getValue();
    public final int LIZJ = 1;
    public final int LIZLLL = 2;
    public final CompositeDisposable LJ = new CompositeDisposable();
    public Disposable LJFF;
    public final MutableLiveData<MultiChannelInfo> LJI;
    public final MutableLiveData LJII;
    public final C17I6 LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.17I6, X.1IrA] */
    public MultiChannelOptManager(InterfaceC21048517Ii interfaceC21048517Ii) {
        this.LIZ = interfaceC21048517Ii;
        MutableLiveData<MultiChannelInfo> mutableLiveData = new MutableLiveData<>();
        this.LJI = mutableLiveData;
        this.LJII = mutableLiveData;
        ?? r0 = new C17I7() { // from class: X.17I6
            @Override // X.C17I7, X.InterfaceC2400371IrA
            public final void LJJIFFI(String str, TextureView textureView, int i, int i2) {
                this.a.LIZIZ(str);
            }

            @Override // X.C17I7, X.InterfaceC2400371IrA
            public final void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2) {
                this.a.LIZIZ(str);
            }

            @Override // X.C17I7, X.InterfaceC2400371IrA
            public final void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
                this.a.LIZIZ(str);
            }
        };
        this.LJIIIIZZ = r0;
        if (interfaceC21048517Ii != 0) {
            interfaceC21048517Ii.LJ(r0);
        }
    }

    public static void LIZJ(MultiChannelOptManager multiChannelOptManager) {
        Integer num = multiChannelOptManager.LIZIZ;
        if (num != null && num.intValue() == 0) {
            return;
        }
        Disposable disposable = multiChannelOptManager.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observableTimer = Observable.timer(new SettingKey<Integer>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$MULTI_ANCHOR_CHANNEL_TIMER
        }.getValue().intValue(), TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS168S1100000_43(multiChannelOptManager, (String) null, 0), 66));
        RxUtilKt.LIZIZ(disposableSubscribe, multiChannelOptManager.LJ);
        multiChannelOptManager.LJFF = disposableSubscribe;
    }

    public final void LIZIZ(String str) {
        Integer num;
        List<C641940Ozt> listLJJ;
        InterfaceC21048517Ii interfaceC21048517Ii = this.LIZ;
        if (interfaceC21048517Ii != null && (listLJJ = interfaceC21048517Ii.LJJ()) != null) {
            for (C641940Ozt c641940Ozt : listLJJ) {
                if (str != null) {
                    String roomId = c641940Ozt.LIZ;
                    Intrinsics.checkNotNullExpressionValue(roomId, "roomId");
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) roomId, false, 2, (Object) null)) {
                        return;
                    }
                }
            }
        }
        Integer num2 = this.LIZIZ;
        if ((num2 == null || num2.intValue() != 1) && ((num = this.LIZIZ) == null || num.intValue() != 3)) {
            return;
        }
        LIZ(this.LIZJ, "firstFrameRender");
    }

    public final void LIZ(int i, String str) {
        Integer num = this.LIZIZ;
        if (num != null && num.intValue() == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchMultiChannelInfo ");
        sb.append(i);
        sb.append(' ');
        sb.append(str);
        ALogger.e("ttlive_anchor_link_MultiChannelOpt", StringBuilderCache.release(sb));
        C17I8.LIZ.getClass();
        C20991116yQ c20991116yQLIZ = C17I5.LIZ();
        if (c20991116yQLIZ != null) {
            ALambdaS889S0100000_5 aLambdaS889S0100000_5 = new ALambdaS889S0100000_5(this, 2);
            AFLambdaS383S0000000_25 onError = AFLambdaS383S0000000_25.get$arr$(28);
            Intrinsics.checkNotNullParameter(onError, "onError");
            c20991116yQLIZ.LIZIZ.J01(i, true, str, "unknown", new AObjectS332S0100000_43((Function1) aLambdaS889S0100000_5, 353), onError);
        }
    }
}
