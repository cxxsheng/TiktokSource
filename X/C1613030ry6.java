package X;

import Y.AConsumerS116S0100000_29;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.navi.userinfo_p.flipper.business.load.monit.BizType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.AnchorRoomDataChangeMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ry6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613030ry6 extends AbstractC1613000ry3 {
    public List<String> h;
    public final LinkedList<IMessage> i;
    public Disposable j;
    public final C1613010ry4 k;
    public final C1613040ry7 l;

    /* renamed from: m, reason: collision with root package name */
    public final C1613040ry7 f3498m;

    @Override // X.AbstractC1613000ry3
    public final void LJI() {
        this.h = null;
    }

    @Override // X.AbstractC1613000ry3
    public final List<String> LIZJ() {
        return this.h;
    }

    @Override // X.AbstractC1613000ry3, X.InterfaceC1613160ryJ
    public final void reset() {
        super.reset();
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC1613000ry3
    public final void LIZLLL(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(message instanceof AnchorRoomDataChangeMessage)) {
            return;
        }
        this.i.add(message);
        if (this.i.size() == 1) {
            ALogger.i("AnchorTextInfoChangeMonitor", "run first task");
            Runnable runnable = new Runnable() { // from class: X.0ry5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnchorRoomDataChangeMessage anchorRoomDataChangeMessage;
                    ALogger.i("AnchorTextInfoChangeMonitor", "run task");
                    C1613030ry6 c1613030ry6 = this.a;
                    c1613030ry6.LJ(c1613030ry6.f3498m);
                    C07ZO c07zo = C07ZN.LIZ;
                    c07zo.getClass();
                    C07ZO.LIZIZ = false;
                    if (this.a.i.isEmpty()) {
                        Disposable disposable = this.a.j;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        ALogger.i("AnchorTextInfoChangeMonitor", "end interval task");
                        return;
                    }
                    IMessage iMessagePollFirst = this.a.i.pollFirst();
                    if (iMessagePollFirst instanceof AnchorRoomDataChangeMessage) {
                        anchorRoomDataChangeMessage = (AnchorRoomDataChangeMessage) iMessagePollFirst;
                    } else {
                        anchorRoomDataChangeMessage = null;
                    }
                    C1613030ry6 c1613030ry62 = this.a;
                    c1613030ry62.k.LJFF = anchorRoomDataChangeMessage;
                    c1613030ry62.LJ(c1613030ry62.l);
                    if (anchorRoomDataChangeMessage != null && anchorRoomDataChangeMessage.a == BizType.ANCHOR_BIZ_PANEL.getValue()) {
                        c07zo.getClass();
                        C07ZO.LIZIZ = true;
                    }
                    C1613030ry6 c1613030ry63 = this.a;
                    c1613030ry63.getClass();
                    if (anchorRoomDataChangeMessage instanceof AnchorRoomDataChangeMessage) {
                        String ownerUserIdString = DataCenterMiddlewareExKt.middlewareRoom(c1613030ry63.b).getOwnerUserIdString();
                        ownerUserIdString.toString();
                        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", ownerUserIdString), TuplesKt.to("room_id", DataCenterMiddlewareExKt.middlewareRoom(c1613030ry63.b).getIdStr()), TuplesKt.to("biz_type", String.valueOf(anchorRoomDataChangeMessage.a)));
                        String str = anchorRoomDataChangeMessage.d;
                        if (str == null) {
                            str = "";
                        }
                        Map<String, String> mapJsonObjectToMap = JsonUtil.jsonObjectToMap(new JSONObject(str));
                        Intrinsics.checkNotNullExpressionValue(mapJsonObjectToMap, "jsonObjectToMap(...)");
                        mapMutableMapOf.putAll(mapJsonObjectToMap);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_profile_module_abnormal_info_entrance_show", mapMutableMapOf, new Object[0]);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("begin show view, list remain size: ");
                    sb.append(this.a.i.size());
                    ALogger.i("AnchorTextInfoChangeMonitor", StringBuilderCache.release(sb));
                }
            };
            Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(0L, 10L, TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.j = observableLIZIZ.compose(new C945080aal()).subscribe(new AConsumerS116S0100000_29(runnable, 3), RxUtil.LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1613030ry6(C1627510sLS c1627510sLS, DataCenter dataCenter, IRoom iRoom, int i) {
        super(c1627510sLS, dataCenter, iRoom);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ArrayList arrayList = new ArrayList();
        arrayList.add("WebcastAnchorRoomDataChangeMessage");
        this.h = arrayList;
        this.i = new LinkedList<>();
        C1613010ry4 c1613010ry4 = new C1613010ry4(new C1613180ryL() { // from class: X.0ryP
        });
        c1613010ry4.LIZLLL = i;
        this.k = c1613010ry4;
        C1613040ry7 c1613040ry7 = new C1613040ry7(C1613320ryZ.LIZ, c1613010ry4);
        c1613040ry7.LIZJ = true;
        this.l = c1613040ry7;
        this.f3498m = new C1613040ry7(C1613340ryb.LIZ, c1613010ry4);
    }
}
