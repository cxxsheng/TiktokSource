package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmojiApi;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576880r1n implements InterfaceC1576960r1v {
    public final String LIZ;
    public final int LIZIZ;
    public FusionEmoji LIZJ;
    public Disposable LIZLLL;
    public final List<FusionEmoji> LJ;
    public final C1576890r1o LJFF;

    @Override // X.InterfaceC1576960r1v
    public final FusionEmoji LIZJ() {
        FusionEmoji fusionEmoji = this.LIZJ;
        this.LIZJ = null;
        return fusionEmoji;
    }

    @Override // X.InterfaceC1576960r1v
    public final List<FusionEmoji> LJ() {
        LJI();
        return CollectionsKt___CollectionsKt.take(this.LJ, this.LIZIZ);
    }

    public C1576880r1n() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        StringBuilder sb = StringBuilderCache.get();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        sb.append((iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) ? "null" : currentUserIdStr);
        sb.append("_fusion_emoji_list");
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = 14;
        this.LJ = new ArrayList();
        this.LJFF = C1576890r1o.a;
        LJI();
    }

    @Override // X.InterfaceC1576960r1v
    public final void LJFF() {
        Collections.sort(this.LJ, this.LJFF);
        try {
            C289910BHu.LJ(new PluginProperty(this.LIZ, ""), GsonHelper.get().toJson(CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.take(this.LJ, this.LIZIZ))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.em.fus1", "safus1emandqui2", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "FusionEmoji,fun saveFusionEmojiAndQuit occurs error");
        }
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI() {
        List list;
        try {
            if (((ArrayList) this.LJ).isEmpty() && (list = (List) GsonHelper.get().fromJson((String) new PluginProperty(this.LIZ, "").LIZ(), List.class)) != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    FusionEmoji fusionEmoji = (FusionEmoji) GsonHelper.get().fromJson(GsonHelper.get().toJson(it.next()), FusionEmoji.class);
                    List<FusionEmoji> list2 = this.LJ;
                    Intrinsics.checkNotNull(fusionEmoji);
                    ((ArrayList) list2).add(fusionEmoji);
                }
                Collections.sort(this.LJ, this.LJFF);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.em.fus1", "gemffi", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "FusionEmoji,fun getEmojiFromFile occurs error");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1576960r1v
    public final void LIZIZ(List<Long> list) {
        long jLongValue;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            try {
                List list2 = (List) GsonHelper.get().fromJson((String) new PluginProperty(this.LIZ, "").LIZ(), List.class);
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        FusionEmoji fusionEmoji = (FusionEmoji) GsonHelper.get().fromJson(GsonHelper.get().toJson(it.next()), FusionEmoji.class);
                        Long l = fusionEmoji.c;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (!list.contains(Long.valueOf(jLongValue))) {
                            Intrinsics.checkNotNull(fusionEmoji);
                            arrayList.add(fusionEmoji);
                        }
                    }
                    C289910BHu.LJ(new PluginProperty(this.LIZ, ""), GsonHelper.get().toJson(arrayList));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.em.fus1", "delban1li", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "FusionEmoji,fun deleteBanList occurs error");
            }
        }
    }

    @Override // X.InterfaceC1576960r1v
    public final void LIZ(long j, FusionEmoji emoji, long j2) {
        FusionEmoji next;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Iterator<FusionEmoji> it = this.LJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Long l = next.c;
                if (l != null && l.longValue() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FusionEmoji fusionEmoji = next;
        if (fusionEmoji != null) {
            fusionEmoji.a = j2;
            return;
        }
        List<FusionEmoji> list = this.LJ;
        emoji.a = j2;
        ((ArrayList) list).add(emoji);
    }

    @Override // X.InterfaceC1576960r1v
    public final void LIZLLL(final long j, String str, String str2) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        final String string;
        if (str != null) {
            try {
                Object objFromJson = GsonHelper.get().fromJson(str, FusionEmoji.class);
                if (objFromJson != null) {
                    this.LIZJ = (FusionEmoji) objFromJson;
                    RxBus rxBusLIZJ = RxBus.LIZJ();
                    C1575390qzO c1575390qzO = new C1575390qzO();
                    c1575390qzO.LJIIJJI = OpenInputSource.InputFusionEmojiEvent;
                    if (str2 != null) {
                        c1575390qzO.LJFF = str2;
                    }
                    rxBusLIZJ.LIZ(c1575390qzO);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.em.fus1", "inpfus1em", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "FusionEmoji,fun inputFusionEmoji occurs error");
            }
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null && (string = Long.valueOf(value.getRoomId()).toString()) != null) {
            this.LIZLLL = ((FusionEmojiApi) LiveClient.get().getService(FusionEmojiApi.class)).getFusionEmojiInfo(MapsKt__MapsKt.mapOf(TuplesKt.to("room_id", string), TuplesKt.to("emoji_id", String.valueOf(j)))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS157S1100000_32(this, str2, 15), 328), new AConsumerS119S0100000_32((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.common.emoji.FusionEmojiManager$inputFusionEmoji$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download emoji failed, emojiId:");
                    sb.append(j);
                    sb.append(",roomId:");
                    sb.append(string);
                    ALogger.e("FusionEmoji", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 328));
        }
    }
}
