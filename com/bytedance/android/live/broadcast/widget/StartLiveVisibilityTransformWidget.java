package com.bytedance.android.live.broadcast.widget;

import X.C068O;
import X.C1454900nr3;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1440780nUH;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityUserList;
import com.bytedance.android.live.broadcast.api.model.VisibilityHistoryUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class StartLiveVisibilityTransformWidget extends C068O {
    public final CompositeDisposable b = new CompositeDisposable();
    public final String c;
    public InterfaceC1440780nUH d;

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.b.dispose();
    }

    public StartLiveVisibilityTransformWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartLiveVisibilityTransformWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.c = StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Integer numValueOf;
        int iIntValue;
        int iHashCode;
        Observable<C941030aUE<StartLiveVisibilityUserList>> observableLIZJ;
        Disposable disposableSubscribe;
        Observable<C941030aUE<StartLiveVisibilityUserList>> observableLIZJ2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        super.onCreate();
        BroadcastService.Companion.getClass();
        C1454900nr3 c1454900nr3 = (C1454900nr3) BroadcastService.diComponent;
        c1454900nr3.getClass();
        this.d = c1454900nr3.LIZ.LJIILIIL.get();
        RoomContext roomContext = this.a;
        if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            numValueOf = Integer.valueOf(value.visibilityRange);
        } else {
            numValueOf = null;
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visibility:");
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        sb.append(iIntValue);
        sb.append(",dataContext:");
        RoomContext roomContext2 = this.a;
        if (roomContext2 != null) {
            iHashCode = roomContext2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.d(str, StringBuilderCache.release(sb));
        if (numValueOf != null) {
            if (numValueOf.intValue() == 3) {
                InterfaceC1440780nUH interfaceC1440780nUH = this.d;
                if (interfaceC1440780nUH != null && (observableLIZJ2 = interfaceC1440780nUH.LIZJ(77)) != null && (disposableSubscribe2 = observableLIZJ2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 482), 210), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 483), 210))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe2, this.b);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 4) {
                InterfaceC1440780nUH interfaceC1440780nUH2 = this.d;
                if (interfaceC1440780nUH2 == null || (observableLIZJ = interfaceC1440780nUH2.LIZJ(79)) == null || (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 484), 210), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 485), 210))) == null) {
                    return;
                }
                RxUtilKt.LIZIZ(disposableSubscribe, this.b);
                return;
            }
        }
        ALogger.d(this.c, "skip loadHis");
    }

    public static void Ig(List list, List list2) {
        if (list2 != null) {
            list2.clear();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((VisibilityHistoryUser) it.next()).LIZ());
        }
        if (list2 != null) {
            list2.addAll(arrayList);
        }
    }
}
