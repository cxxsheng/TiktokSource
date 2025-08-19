package com.bytedance.android.live.broadcast.widget;

import X.C1441490nVQ;
import X.C1447370neu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.model.GameDisplayRatio;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ToolAreaItem(key = "SCREEN_SCALE")
/* loaded from: classes25.dex */
public final class GameDisplayRatioWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public boolean q = true;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "GameDisplayRatioWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d387f;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final StartLiveViewModel Bh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, r[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GameDisplayRatioWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    public final void zh() {
        if (Bh().nl1().getValue().intValue() == 0) {
            Ch(R.drawable.__res_0x7f086606);
            return;
        }
        int i = C1447370neu.LIZ[Bh().ml1().getValue().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Ch(R.drawable.__res_0x7f086604);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            Ch(R.drawable.__res_0x7f086607);
            return;
        }
        Ch(R.drawable.__res_0x7f086605);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        GameDisplayRatio gameDisplayRatio;
        super.onCreate();
        boolean z = true;
        Bh().nl1().setValue(Integer.valueOf(SPHelper.getSp().getInt("xigua_game_live_broadcast_orientation", 1)));
        int i = SPHelper.getSp().getInt("ttlive_game_live_broadcast_display_ratio", GameDisplayRatio.RATIO_ORIGINAL.ordinal());
        InterfaceC1162204Zt<GameDisplayRatio> interfaceC1162204ZtMl1 = Bh().ml1();
        GameDisplayRatio.Companion.getClass();
        GameDisplayRatio[] gameDisplayRatioArrValues = GameDisplayRatio.values();
        int length = gameDisplayRatioArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                gameDisplayRatio = gameDisplayRatioArrValues[i2];
                if (gameDisplayRatio.ordinal() == i) {
                    break;
                } else {
                    i2++;
                }
            } else {
                gameDisplayRatio = GameDisplayRatio.RATIO_ORIGINAL;
                break;
            }
        }
        interfaceC1162204ZtMl1.setValue(gameDisplayRatio);
        Disposable disposableSubscribe = Bh().ml1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 321), 172));
        if (disposableSubscribe != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        Disposable disposableSubscribe2 = Bh().kl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 320), 172));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        if (Bh().kl1().getValue().orientation != 0) {
            z = false;
        }
        this.q = z;
        zh();
        IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS861S0100000_30(this, 250));
        wh(new ALambdaS914S0100000_30(this, 323));
        vh(new ALambdaS861S0100000_30(this, 251));
        Jg().bl1(new ALambdaS914S0100000_30(this, 322));
    }

    public final void Ch(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.contentView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cap)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIIL(null, i, null, true);
            BasePreviewToolbarItem.LJIILLIIL(c1441490nVQ, "画面比例");
        }
    }

    public final void Ah(Map<String, RoomCreateInfo.TabConfig> map) {
        boolean z;
        RoomCreateInfo.TabConfig tabConfig;
        List<RoomCreateInfo.ConfigItem> list;
        StartLiveViewModel startLiveViewModelBh = Bh();
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModelBh.v.LIZ(startLiveViewModelBh, StartLiveViewModel.B4[17]);
        if (map != null && (tabConfig = map.get("mobile_game")) != null && (list = tabConfig.a) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((RoomCreateInfo.ConfigItem) next).a, "SCREEN_SCALE")) {
                    if (next != null) {
                        z = true;
                    }
                }
            }
            z = false;
        } else {
            z = false;
        }
        interfaceC1162304Zu.setValue(Boolean.valueOf(z));
    }
}
