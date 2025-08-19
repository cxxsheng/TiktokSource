package X;

import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.like.DiggApi;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n9H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427760n9H implements InterfaceC957390auc {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public Disposable LIZLLL;
    public int LJ;
    public C1427770n9I LJFF;

    @Override // X.InterfaceC957390auc
    public final void LIZ() {
        if (this.LJFF == null) {
            this.LJFF = (C1427770n9I) JsonUtil.parse(this.LIZJ, C1427770n9I.class);
        }
        this.LJ++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDiggButtonClick, current diggCount: ");
        sb.append(this.LJ);
        ALogger.i("DiggHandler", StringBuilderCache.release(sb));
        Disposable disposable = this.LIZLLL;
        if (disposable == null || disposable.isDisposed()) {
            Observable<Long> observableObserveOn = Observable.interval(2L, 2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread());
            final ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 1124);
            this.LIZLLL = observableObserveOn.filter(new Predicate(aLambdaS914S0100000_30) { // from class: X.0moD
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS914S0100000_30, "function");
                    this.a = aLambdaS914S0100000_30;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).map(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1125), 43)).observeOn(Schedulers.io()).flatMap(new AFunctionS463S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1126), 43)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1127), 509), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1128), 509));
        }
    }

    @Override // X.InterfaceC957390auc
    public final void dispose() {
        Room value;
        InterfaceC1162204Zt<Long> cameraId;
        InterfaceC1162204Zt<Room> room;
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        Long value2 = null;
        this.LIZLLL = null;
        if (this.LJ > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postRemainingDiggCount, current diggCount: ");
            sb.append(this.LJ);
            ALogger.i("DiggHandler", StringBuilderCache.release(sb));
            DiggApi diggApi = (DiggApi) LiveClient.get().getService(DiggApi.class);
            long j = this.LIZ;
            int i = this.LJ;
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            long jLJIJI = 0;
            if (interfaceC1876707GoLJIIJJI != null) {
                C04YG c04yg = RoomContext.R9;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
                if (roomContextLIZLLL2 != null && (cameraId = roomContextLIZLLL2.getCameraId()) != null) {
                    value2 = cameraId.getValue();
                }
                jLJIJI = interfaceC1876707GoLJIIJJI.LJIJI(value, value2);
            }
            diggApi.digg(j, i, jLJIJI, "linkmic_guest_like", this.LIZIZ, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1122), 509), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1123), 509));
        }
    }

    @Override // X.InterfaceC957390auc
    public final void LIZIZ(DataCenter dataCenter) {
        RoomAuthStatus roomAuthStatus;
        if (dataCenter != null) {
            Room room = DataCenterExtensionsKt.room(dataCenter);
            int i = 1;
            if (dataCenter != null) {
                boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(dataCenter, false);
                Object obj = dataCenter.get("data_is_portrait", (String) Boolean.FALSE);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
                    if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && !roomAuthStatus.enableDigg) {
                        i = 2;
                    } else if ((InterfaceC1584170rDY.LJI.LIZ().booleanValue() || LivePluginProperties.LANDSCAPE_LOCK_ENABLE.LIZ().booleanValue()) && !zBooleanValue && !zIsAnchor) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                }
                InteractivityMonitor.LIZIZ(InteractivityMonitor.Event.ProfileDiggDisable, room, Integer.valueOf(i), null, 24);
            }
        }
    }

    public C1427760n9H(long j, String diggTargetUid, String str) {
        Intrinsics.checkNotNullParameter(diggTargetUid, "diggTargetUid");
        this.LIZ = j;
        this.LIZIZ = diggTargetUid;
        this.LIZJ = str;
    }
}
