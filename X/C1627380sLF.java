package X;

import Y.AConsumerS92S0100000_4;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.ShortTermIconFramework$load$1;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS306S0300000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627380sLF extends ViewModel implements InterfaceC1627400sLH {
    public final Context a;
    public final MiddlewareRoomContext b;
    public final Map<Object, IconServiceImpl<?>> c;
    public boolean d;
    public String e;
    public final CompositeDisposable f;
    public final List<Function0<Unit>> g;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.d = true;
        this.f.dispose();
        ((ArrayList) this.g).clear();
        Iterator it = CollectionsKt___CollectionsKt.toMutableList(((LinkedHashMap) this.c).values()).iterator();
        while (it.hasNext()) {
            ((IconServiceImpl) it.next()).dispose();
        }
    }

    @Override // X.InterfaceC1627400sLH
    public final void onPause() {
        Iterator it = CollectionsKt___CollectionsKt.toMutableList(((LinkedHashMap) this.c).values()).iterator();
        while (it.hasNext()) {
            ((IconServiceImpl) it.next()).a.onPause();
        }
        this.e = "";
    }

    @Override // X.InterfaceC1627400sLH
    public final void onResume() {
        Iterator it = CollectionsKt___CollectionsKt.toMutableList(((LinkedHashMap) this.c).values()).iterator();
        while (it.hasNext()) {
            ((IconServiceImpl) it.next()).a.onResume();
        }
    }

    @Override // X.InterfaceC1627400sLH
    public final <M extends IIconModel<?>> void tB(Class<M> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Ka(modelClass, new ShortTermIconFramework$load$1(modelClass));
    }

    @Override // X.InterfaceC1627400sLH
    public final void UU(String strategyKey) {
        int iLJIILJJIL;
        int i;
        ShortTermIndicatorConfig.TempStateType tempStateType;
        IIconModel<STATE> iIconModel;
        Intrinsics.checkNotNullParameter(strategyKey, "strategyKey");
        if (!LIVE_ENABLE_SHORTTOUCH_TERM_STRATEGY.INSTANCE.getValue().booleanValue()) {
            return;
        }
        if (this.c.size() > 0) {
            for (IconServiceImpl iconServiceImpl : ((LinkedHashMap) this.c).values()) {
                int i2 = 0;
                if (iconServiceImpl != null && (iIconModel = iconServiceImpl.a) != 0) {
                    iLJIILJJIL = iIconModel.LJIILJJIL();
                } else {
                    iLJIILJJIL = 0;
                }
                ShortTermIndicatorConfig.TempStateStrategy.TempStateStrategyInfo tempStateStrategyInfoLJIILJJIL = iconServiceImpl.LJIILJJIL(strategyKey, iLJIILJJIL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("strategyKey = ");
                sb.append(strategyKey);
                sb.append("strategyInfo = ");
                if (tempStateStrategyInfoLJIILJJIL != null && (tempStateType = tempStateStrategyInfoLJIILJJIL.LIZ) != null) {
                    i = tempStateType.strategyType;
                } else {
                    i = 0;
                }
                sb.append(i);
                ALogger.i("ShortTermIconFramework", StringBuilderCache.release(sb));
                if (tempStateStrategyInfoLJIILJJIL != null) {
                    ShortTermIndicatorConfig.TempStateType tempStateType2 = tempStateStrategyInfoLJIILJJIL.LIZ;
                    if (tempStateType2 != null) {
                        i2 = tempStateType2.strategyType;
                    }
                    iconServiceImpl.LJIILL(i2, tempStateStrategyInfoLJIILJJIL.LIZIZ * 1000);
                }
            }
            return;
        }
        this.e = strategyKey;
    }

    @Override // X.InterfaceC1627400sLH
    public final <M extends IIconModel<?>> void Ka(Object uniqueKey, Function0<? extends M> factory) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (!this.d && !this.c.containsKey(uniqueKey)) {
            Mn0(factory.invoke(), uniqueKey);
        }
    }

    public C1627380sLF(Context context, MiddlewareRoomContext dataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.a = context;
        this.b = dataContext;
        this.c = new LinkedHashMap();
        this.e = "";
        this.f = new CompositeDisposable();
        this.g = new ArrayList();
    }

    @Override // X.InterfaceC1627400sLH
    public final <M extends IIconModel<?>> void Mn0(M model, Object uniqueId) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        ALambdaS306S0300000_32 aLambdaS306S0300000_32 = new ALambdaS306S0300000_32(this, (C1627380sLF) uniqueId, (Object) model, (IIconModel<?>) 8);
        if (this.b.Bn1().hasValue() || !new SSettingKey<Boolean>() { // from class: X.0OpL
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() || (this.b.isAnchor().getValue().booleanValue() && !new SSettingKey<Boolean>() { // from class: X.0Opc
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue())) {
            aLambdaS306S0300000_32.invoke();
            return;
        }
        boolean zIsEmpty = ((ArrayList) this.g).isEmpty();
        ((ArrayList) this.g).add(aLambdaS306S0300000_32);
        if (!zIsEmpty) {
            return;
        }
        Observable observableTake = Observable.merge(this.b.Bn1().LIZIZ().LJIILLIIL(), Observable.timer(5L, TimeUnit.SECONDS)).take(1L);
        Intrinsics.checkNotNullExpressionValue(observableTake, "take(...)");
        this.f.add(RxUtilKt.LJ(observableTake).subscribe(new AConsumerS92S0100000_4(this, 1)));
    }
}
