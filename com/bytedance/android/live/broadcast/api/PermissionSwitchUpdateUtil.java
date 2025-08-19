package com.bytedance.android.live.broadcast.api;

import X.C1443470nYc;
import X.C1443480nYd;
import X.C1463590o54;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1906107Rw;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PermissionSwitchUpdateUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Function1 onSuccess, final Function1 onFailure, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Observable<C941030aUE<C1443470nYc>> observableQuerySetting = ((AskExplainSettingApi) LiveClient.get().getService(AskExplainSettingApi.class)).querySetting();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableQuerySetting.compose(new C945080aal()).as(C1634230sWI.LJ(activity))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS475S0200000_2(onSuccess, (Function1<? super C1443470nYc, Unit>) onFailure, (Function1<? super Throwable, Unit>) 4), 19), new AConsumerS117S0100000_30((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil$queryAskExplainSwitch$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onFailure;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 19));
    }

    public static void LIZIZ(FragmentActivity activity, boolean z, Function1 onSuccess, final Function1 onFailure) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        Observable<C941030aUE<C1443470nYc>> observableUpdateSetting = ((AskExplainSettingApi) LiveClient.get().getService(AskExplainSettingApi.class)).updateSetting(1, z ? 1 : 0);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableUpdateSetting.compose(new C945080aal()).as(C1634230sWI.LJ(activity))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS475S0200000_2(onSuccess, (Function1<? super C1443470nYc, Unit>) onFailure, (Function1<? super Throwable, Unit>) 5), 19), new AConsumerS117S0100000_30((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil$updateAskExplainSwitch$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onFailure;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 19));
    }

    public static void LIZJ(FragmentActivity activity, int i, int i2, long j, Function1 onSuccess, final Function1 onFailure) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (j <= 0) {
            return;
        }
        Observable<C1906107Rw> observableUpdateRoomInfo = ((UpdateRoomInfoApi) LiveClient.get().getService(UpdateRoomInfoApi.class)).updateRoomInfo(j, "", 0, i, i2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableUpdateRoomInfo.compose(new C945080aal()).as(C1634230sWI.LJ(activity))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(onSuccess, (Function1<? super C1906107Rw, Unit>) 1), 19), new AConsumerS117S0100000_30((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil$updateRoomInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onFailure;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 19));
    }

    public static void LIZLLL(FragmentActivity activity, int i, boolean z, long j, Function1 onSuccess, final Function1 onFailure) {
        Observable<C941030aUE<C1443480nYd>> observableUpdateSetting;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        if (j == 0) {
            observableUpdateSetting = ((ReplaySettingApi) LiveClient.get().getService(ReplaySettingApi.class)).updateSetting(i, z);
        } else {
            observableUpdateSetting = ((ReplaySettingApi) LiveClient.get().getService(ReplaySettingApi.class)).updateSetting(i, z, j);
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableUpdateSetting.compose(new C945080aal()).as(C1634230sWI.LJ(activity))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(onSuccess, (Function1<? super C1463590o54, Unit>) 18), 19), new AConsumerS117S0100000_30((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil$updateSwitch$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onFailure;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 19));
    }
}
