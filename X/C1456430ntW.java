package X;

import X.AbstractC1456330ntM;
import Y.AComparatorS811S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.os.Build;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageDispatcher$messageQueue$2;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.config.GamePromoteMessageHistory;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0ntW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456430ntW {
    public final C1458850nxQ LIZ;
    public final Lazy LIZIZ;
    public final CompositeDisposable LIZJ;
    public boolean LIZLLL;
    public final List<AbstractC1452900nnp> LJ;

    public final PriorityQueue<AbstractC1456330ntM> LIZ() {
        return (PriorityQueue) this.LIZIZ.getValue();
    }

    public final void LIZIZ() {
        if (this.LIZLLL) {
            return;
        }
        AbstractC1456330ntM abstractC1456330ntMPeek = LIZ().peek();
        if (abstractC1456330ntMPeek instanceof C1452970nnw) {
            return;
        }
        if (abstractC1456330ntMPeek != null) {
            this.LIZLLL = true;
            C1458850nxQ c1458850nxQ = this.LIZ;
            if (c1458850nxQ != null) {
                c1458850nxQ.LIZIZ(this, new C1456480ntb(abstractC1456330ntMPeek));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMessage cur size ");
        sb.append(LIZ().size());
        FloatWindowDebugLog.LIZIZ("MessageDispatcher", StringBuilderCache.release(sb));
    }

    public final void LIZJ(MessageSource messageSource) {
        PriorityQueue<AbstractC1456330ntM> priorityQueueLIZ = LIZ();
        ArrayList arrayList = new ArrayList();
        Iterator<AbstractC1456330ntM> it = priorityQueueLIZ.iterator();
        while (it.hasNext()) {
            AbstractC1456330ntM next = it.next();
            if (next.LJFF() == messageSource) {
                arrayList.add(next);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove ");
        sb.append(messageSource);
        sb.append("  messageQueue size:");
        sb.append(LIZ().size());
        sb.append(" subQueue size :");
        sb.append(arrayList.size());
        FloatWindowDebugLog.LIZIZ("MessageDispatcher", StringBuilderCache.release(sb));
        LIZ().removeAll(CollectionsKt___CollectionsKt.toSet(arrayList));
        if (!arrayList.isEmpty()) {
            this.LIZLLL = false;
            C1458850nxQ c1458850nxQ = this.LIZ;
            if (c1458850nxQ != null) {
                c1458850nxQ.LIZIZ(this, new C1456470nta(messageSource));
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((AbstractC1456340ntN) it2.next()).LIZIZ();
        }
        LIZIZ();
    }

    public C1456430ntW(C1457080nuZ dataContext, C1458850nxQ c1458850nxQ) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZ = c1458850nxQ;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy((MessageDispatcher$messageQueue$2) new Function0<PriorityQueue<AbstractC1456330ntM>>() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageDispatcher$messageQueue$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ PriorityQueue<AbstractC1456330ntM> invoke() {
                if (Build.VERSION.SDK_INT >= 24) {
                    return new PriorityQueue<>(new AComparatorS811S0100000_30(AFLambdaS443S0000000_30.get$arr$(4), 0));
                }
                return new PriorityQueue<>();
            }
        });
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZJ = compositeDisposable;
        this.LJ = CollectionsKt__CollectionsKt.mutableListOf(new AbstractC1452900nnp() { // from class: X.0nnq
            @Override // X.AbstractC1452900nnp
            public final int LIZ() {
                return 1;
            }

            @Override // X.AbstractC1452900nnp
            public final boolean LIZIZ(AbstractC1456330ntM message) {
                Intrinsics.checkNotNullParameter(message, "message");
                FloatWindowDebugLog.LIZIZ("DefaultFilter", " pass ");
                return true;
            }
        }, new AbstractC1452900nnp() { // from class: X.0nni
            public final C1452850nnk LIZIZ;
            public final PluginProperty<GamePromoteMessageHistory> LIZJ;

            @Override // X.AbstractC1452900nnp
            public final int LIZ() {
                return 2;
            }

            {
                Object next;
                Iterator<T> it = this.LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C1452850nnk c1452850nnk = (C1452850nnk) next;
                        if (c1452850nnk.LIZJ() == 2 && c1452850nnk.LIZIZ()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                this.LIZIZ = (C1452850nnk) next;
                this.LIZJ = LivePluginProperties.LIVE_GAME_PROMOTE_MESSAGE_HISTORY;
            }

            @Override // X.AbstractC1452900nnp
            public final boolean LIZIZ(AbstractC1456330ntM message) {
                InterfaceC1162304Zu interfaceC1162304Zu;
                int iIntValue;
                Intrinsics.checkNotNullParameter(message, "message");
                C1452850nnk c1452850nnk = this.LIZIZ;
                if (c1452850nnk != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("filter:");
                    sb.append(c1452850nnk);
                    sb.append(" history:");
                    sb.append(this.LIZJ.LIZ());
                    FloatWindowDebugLog.LIZIZ("PromoteMessageFilter", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SuggestionMessageFilter filter:");
                    sb2.append(c1452850nnk);
                    sb2.append(" history:");
                    sb2.append(this.LIZJ.LIZ());
                    FloatWindowTrace.LJII(0, "game_float_window_window_message_filter", StringBuilderCache.release(sb2));
                    C1457080nuZ c1457080nuZLIZ = C1452940nnt.LIZ();
                    if (c1457080nuZLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1457080nuZLIZ.z.LIZ(c1457080nuZLIZ, C1457080nuZ.E[24])) != null && (iIntValue = ((Number) interfaceC1162304Zu.getValue()).intValue()) >= this.LIZIZ.LJI()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("当场直播展示次数:");
                        sb3.append(iIntValue);
                        sb3.append("，超过当场最大次数:");
                        sb3.append(this.LIZIZ.LJI());
                        sb3.append(",不通过");
                        FloatWindowDebugLog.LIZIZ("SuggestionMessageFilter", StringBuilderCache.release(sb3));
                        return false;
                    }
                    if (this.LIZJ.LIZ().getDismissCount() >= this.LIZIZ.LJFF()) {
                        if (System.currentTimeMillis() - this.LIZJ.LIZ().getLastDismissTimestamp() <= c1452850nnk.LJ()) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("忽略次数超过");
                            sb4.append(this.LIZIZ.LJFF());
                            sb4.append(",间隔没有超过");
                            sb4.append(c1452850nnk.LJ());
                            sb4.append("限制，不通过");
                            FloatWindowDebugLog.LIZIZ("SuggestionMessageFilter", StringBuilderCache.release(sb4));
                            return false;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("忽略次数超过");
                        sb5.append(this.LIZIZ.LJFF());
                        sb5.append(",间隔超过");
                        sb5.append(c1452850nnk.LJ());
                        sb5.append("限制,重置，通过");
                        FloatWindowDebugLog.LIZIZ("SuggestionMessageFilter", StringBuilderCache.release(sb5));
                        PluginProperty<GamePromoteMessageHistory> pluginProperty = this.LIZJ;
                        C289910BHu.LJ(pluginProperty, GamePromoteMessageHistory.copy$default(pluginProperty.LIZ(), 0, 0L, 0, 0L, 3, null));
                        return true;
                    }
                    if (this.LIZJ.LIZ().getShowCount() >= this.LIZIZ.LIZ()) {
                        SimpleDateFormat simpleDateFormat = C1911507Ty.LIZ;
                        if (C1911507Ty.LIZ(this.LIZJ.LIZ().getShowTimestamp())) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("历史展示次数:");
                            sb6.append(this.LIZJ.LIZ().getShowCount());
                            sb6.append("，超过一天最大次数:");
                            sb6.append(this.LIZIZ.LIZ());
                            sb6.append(",不通过");
                            FloatWindowDebugLog.LIZIZ("SuggestionMessageFilter", StringBuilderCache.release(sb6));
                            return false;
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("历史展示次数:");
                        sb7.append(this.LIZJ.LIZ().getShowCount());
                        sb7.append("，超过一天最大次数:");
                        sb7.append(this.LIZIZ.LIZ());
                        sb7.append(",但是不在当天，重置，通过");
                        FloatWindowDebugLog.LIZIZ("SuggestionMessageFilter", StringBuilderCache.release(sb7));
                        PluginProperty<GamePromoteMessageHistory> pluginProperty2 = this.LIZJ;
                        C289910BHu.LJ(pluginProperty2, GamePromoteMessageHistory.copy$default(pluginProperty2.LIZ(), 0, 0L, 0, 0L, 12, null));
                    }
                }
                return true;
            }
        }, new AbstractC1452900nnp() { // from class: X.0nnj
            public final C1452850nnk LIZIZ;

            @Override // X.AbstractC1452900nnp
            public final int LIZ() {
                return 3;
            }

            {
                Object next;
                Iterator<T> it = this.LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C1452850nnk c1452850nnk = (C1452850nnk) next;
                        if (c1452850nnk.LIZJ() == 3 && c1452850nnk.LIZIZ()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                this.LIZIZ = (C1452850nnk) next;
            }

            @Override // X.AbstractC1452900nnp
            public final boolean LIZIZ(AbstractC1456330ntM message) {
                InterfaceC1162204Zt<Integer> interfaceC1162204ZtJl1;
                Intrinsics.checkNotNullParameter(message, "message");
                C1452850nnk c1452850nnk = this.LIZIZ;
                if (c1452850nnk != null) {
                    int iLJI = c1452850nnk.LJI();
                    C1457080nuZ c1457080nuZLIZ = C1452940nnt.LIZ();
                    if (c1457080nuZLIZ != null && (interfaceC1162204ZtJl1 = c1457080nuZLIZ.jl1()) != null) {
                        int iIntValue = interfaceC1162204ZtJl1.getValue().intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("show times: ");
                        sb.append(iIntValue);
                        sb.append(" max times: ");
                        sb.append(iLJI);
                        FloatWindowDebugLog.LIZIZ("TempPerfMessageFilter", StringBuilderCache.release(sb));
                        if (iIntValue >= iLJI) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
        }, new AbstractC1452900nnp() { // from class: X.0ntL
            @Override // X.AbstractC1452900nnp
            public final int LIZ() {
                return 4;
            }

            @Override // X.AbstractC1452900nnp
            public final boolean LIZIZ(AbstractC1456330ntM message) {
                Intrinsics.checkNotNullParameter(message, "message");
                if (message.LJFF() == MessageSource.GUIDE_GESTURE_SNAP) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("guide_gesture_snap pass ");
                    PluginProperty<Map<String, Boolean>> pluginProperty = LivePluginProperties.LIVE_GAME_GUIDE_MESSAGE_HISTORY;
                    sb.append(pluginProperty.LIZ().get("SNAPPED"));
                    FloatWindowDebugLog.LIZIZ("GuideMessageFilter", StringBuilderCache.release(sb));
                    if (pluginProperty.LIZ().get("SNAPPED") == null || Intrinsics.areEqual(pluginProperty.LIZ().get("SNAPPED"), Boolean.FALSE)) {
                        return true;
                    }
                    return false;
                }
                if (message.LJFF() != MessageSource.GUIDE_GESTURE_FULL) {
                    return false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("guide_gesture_full pass ");
                PluginProperty<Map<String, Boolean>> pluginProperty2 = LivePluginProperties.LIVE_GAME_GUIDE_MESSAGE_HISTORY;
                sb2.append(pluginProperty2.LIZ().get("FULL"));
                FloatWindowDebugLog.LIZIZ("GuideMessageFilter", StringBuilderCache.release(sb2));
                if (pluginProperty2.LIZ().get("FULL") == null || Intrinsics.areEqual(pluginProperty2.LIZ().get("FULL"), Boolean.FALSE)) {
                    return true;
                }
                return false;
            }
        });
        C951570alE c951570alE = dataContext.o;
        KProperty<?>[] kPropertyArr = C1457080nuZ.E;
        RxUtilKt.LIZIZ(((InterfaceC1162704Zy) c951570alE.LIZ(dataContext, kPropertyArr[13])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 22), 28)), compositeDisposable);
        RxUtilKt.LIZIZ(((InterfaceC1162704Zy) dataContext.b.LIZ(dataContext, kPropertyArr[0])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 23), 28)), compositeDisposable);
    }
}
