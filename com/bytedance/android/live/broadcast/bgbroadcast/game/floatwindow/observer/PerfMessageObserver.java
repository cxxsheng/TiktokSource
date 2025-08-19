package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer;

import X.AbstractC1452790nne;
import X.C04YG;
import X.C1456250ntE;
import X.C1457080nuZ;
import X.InterfaceC1162704Zy;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PerfMessageObserver extends AbstractC1452790nne {
    public final C1457080nuZ b;
    public final List<C1456250ntE> c;
    public final List<C1456250ntE> d;
    public C1456250ntE e;

    @Override // X.AbstractC1452790nne
    public final void LIZ() {
        this.a.clear();
    }

    @Override // X.AbstractC1452790nne
    public final void LIZJ() {
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) roomContextLIZLLL.w9.LIZ(roomContextLIZLLL, RoomContext.S9[45])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 37), 35))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }

    public PerfMessageObserver(C1457080nuZ dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.b = dataContext;
        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new C1456250ntE[]{new C1456250ntE(1, R.drawable.__res_0x7f08698e, "Wi-Fi/移动网络良好", "建议不要频繁切换网络"), new C1456250ntE(2, R.drawable.__res_0x7f08698f, "Wi-Fi/移动网络波动", "可能影响开播，请检查网络状态"), new C1456250ntE(3, R.drawable.__res_0x7f086990, "Wi-Fi/移动网络不佳", "建议切换网络"), new C1456250ntE(4, R.drawable.__res_0x7f08698d, "当前未连接网络", "请检查网络状态")});
        this.d = CollectionsKt__CollectionsKt.listOf((Object[]) new C1456250ntE[]{new C1456250ntE(1, R.drawable.__res_0x7f086992, "设备温度正常", "建议适时检查，保障流畅开播"), new C1456250ntE(2, R.drawable.__res_0x7f086993, "设备发热明显", "设备发热，可能影响开播，建议采取降温措施"), new C1456250ntE(3, R.drawable.__res_0x7f086991, "设备发热严重", "设备发热严重，建议采取降温措施")});
    }
}
