package Y;

import X.AbstractC1622490sDM;
import X.AbstractC1622700sDh;
import X.C0QHP;
import X.InterfaceC1622870sDy;
import X.InterfaceC1628430sMw;
import X.InterfaceC1630620sQT;
import X.InterfaceC20610315e6;
import X.InterfaceC21060117Mu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.arch.task.TaskResult;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.ChannelEmptyWidget;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes27.dex */
public class AOSubscribeS372S0200000_32 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Map<String, InterfaceC21060117Mu>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0QCo, com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener] */
    public static final void subscribe$1(AOSubscribeS372S0200000_32 aOSubscribeS372S0200000_32, final ObservableEmitter emitter) {
        final InterfaceC1628430sMw interfaceC1628430sMw = (InterfaceC1628430sMw) aOSubscribeS372S0200000_32.l0;
        final IPreviewSyncDataType iPreviewSyncDataType = (IPreviewSyncDataType) aOSubscribeS372S0200000_32.l1;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final ?? r1 = new OnRoomDataSyncListener() { // from class: X.0QCo
            @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
            public final void onClear() {
                emitter.onComplete();
            }

            @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
            public final void onRoomDataSync(RoomDataSync roomDataSync) {
                Intrinsics.checkNotNullParameter(roomDataSync, "roomDataSync");
                Object decodeValue = roomDataSync.getDecodeValue();
                if (decodeValue != null) {
                    emitter.onNext(decodeValue);
                }
            }
        };
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0sMu
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                interfaceC1628430sMw.LIZJ(iPreviewSyncDataType, r1);
            }
        });
        interfaceC1628430sMw.LIZ(iPreviewSyncDataType, r1);
    }

    public static final void subscribe$3(AOSubscribeS372S0200000_32 aOSubscribeS372S0200000_32, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        IHostUser iHostUser = (IHostUser) aOSubscribeS372S0200000_32.l0;
        final ChannelEmptyWidget channelEmptyWidget = (ChannelEmptyWidget) aOSubscribeS372S0200000_32.l1;
        iHostUser.loadRecentContact(26, new InterfaceC20610315e6() { // from class: X.0s0A
            @Override // X.InterfaceC20610315e6
            public final void onLoadError(Throwable th) {
                channelEmptyWidget.getClass();
                ALogger.e("ChannelEmptyWidget", "load recent contacts failed", th);
                emitter.onComplete();
            }

            @Override // X.InterfaceC20610315e6
            public final void onLoadSuccess(List<C1585380rFV> list) {
                Integer numValueOf;
                ChannelEmptyWidget channelEmptyWidget2 = channelEmptyWidget;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load recent contacts success. num=");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" cost=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                channelEmptyWidget2.Ig(StringBuilderCache.release(sb));
                if (list != null) {
                    emitter.onNext(list);
                }
                emitter.onComplete();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.17Ms, com.ss.android.ugc.aweme.compat.nullable.Observer] */
    public static final void subscribe$0(AOSubscribeS372S0200000_32 aOSubscribeS372S0200000_32, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final InterfaceC21060117Mu interfaceC21060117Mu = (InterfaceC21060117Mu) aOSubscribeS372S0200000_32.l1;
        final ?? r2 = new Observer() { // from class: X.17Ms
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Map map = (Map) obj;
                Intrinsics.checkNotNull(map);
                InterfaceC21060117Mu interfaceC21060117Mu2 = interfaceC21060117Mu;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    C20953816sP c20953816sP = (C20953816sP) entry.getValue();
                    C21060017Mt c21060017Mt = new C21060017Mt(interfaceC21060117Mu2);
                    c21060017Mt.LIZIZ = MathKt__MathJVMKt.roundToInt(c20953816sP.LIZIZ);
                    c21060017Mt.LIZJ = MathKt__MathJVMKt.roundToInt(c20953816sP.LIZJ);
                    c21060017Mt.LIZLLL = MathKt__MathJVMKt.roundToInt(c20953816sP.LIZLLL);
                    c21060017Mt.LJ = MathKt__MathJVMKt.roundToInt(c20953816sP.LJ);
                    linkedHashMap.put(key, c21060017Mt);
                }
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String str = (String) entry2.getKey();
                    C21060017Mt c21060017Mt2 = (C21060017Mt) entry2.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(": ");
                    sb.append(C21060217Mv.LIZ(c21060017Mt2));
                    arrayList.add(StringBuilderCache.release(sb));
                }
                C21223317um.LIZ("LivePet/ObserveLinkRegionsUseCase", "link region count: " + linkedHashMap.size() + '\n' + CollectionsKt___CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null));
                emitter.onNext(linkedHashMap);
            }
        };
        ((C0QHP) aOSubscribeS372S0200000_32.l0).JS0(r2);
        final C0QHP c0qhp = (C0QHP) aOSubscribeS372S0200000_32.l0;
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0sht
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                c0qhp.Hq0(r2);
            }
        });
    }

    public static final void subscribe$2(AOSubscribeS372S0200000_32 aOSubscribeS372S0200000_32, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC1622700sDh abstractC1622700sDh = (AbstractC1622700sDh) aOSubscribeS372S0200000_32.l0;
        abstractC1622700sDh.LIZLLL = it;
        try {
            InterfaceC1622870sDy interfaceC1622870sDy = (InterfaceC1622870sDy) aOSubscribeS372S0200000_32.l1;
            final String strValueOf = String.valueOf(abstractC1622700sDh.LIZ.name());
            AbstractC1622700sDh.LJ(interfaceC1622870sDy, new AbstractC1622490sDM(strValueOf) { // from class: X.0sDR
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(strValueOf);
                    Intrinsics.checkNotNullParameter(strValueOf, "desc");
                }
            });
            ((AbstractC1622700sDh) aOSubscribeS372S0200000_32.l0).LJFF((InterfaceC1622870sDy) aOSubscribeS372S0200000_32.l1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.arc.ta.AbsTask$execute$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            ObservableEmitter<TaskResult> observableEmitter = ((AbstractC1622700sDh) aOSubscribeS372S0200000_32.l0).LIZLLL;
            if (observableEmitter != null) {
                observableEmitter.onError(e);
            }
            ((AbstractC1622700sDh) aOSubscribeS372S0200000_32.l0).LIZLLL = null;
        }
    }

    public AOSubscribeS372S0200000_32(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
