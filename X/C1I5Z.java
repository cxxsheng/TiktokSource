package X;

import Y.AConsumerS139S0100000_52;
import com.bytedance.android.live.base.model.message.IChannelLinkerLinkedListChangeContent;
import com.bytedance.android.live.base.model.message.ILinkChannelMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser;
import com.bytedance.android.live.liveinteract.wrds.ChannelRoomLinkSyncData;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS274S0300000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I5Z, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I5Z implements OnMessageListener {
    public final C1E2J a;
    public final InterfaceC2381681I5b b;
    public final BehaviorSubject<List<C2381691I5c>> c;
    public final BehaviorSubject<List<IChannelLinkUser>> d;
    public final CopyOnWriteArrayList<String> e;
    public IChannelLinkUser f;
    public InterfaceC1580420r7V g;
    public C1580660r7t h;
    public Disposable i;
    public Disposable j;
    public final CompositeDisposable k;
    public ILinkChannelMessage l;

    /* renamed from: m, reason: collision with root package name */
    public long f5021m;

    public final IChannelLinkUser LIZLLL(String userId) {
        Object next;
        String idString;
        Object next2;
        String idString2;
        WRDSSettingItem<ChannelRoomLinkSyncData> wRDSSettingItemAl1;
        ChannelRoomLinkSyncData channelRoomLinkSyncDataLIZJ;
        List<IChannelLinkUser> channelLinkUsers;
        Object next3;
        String idString3;
        Intrinsics.checkNotNullParameter(userId, "userId");
        C1580660r7t c1580660r7t = this.h;
        if (c1580660r7t != null && (wRDSSettingItemAl1 = c1580660r7t.al1()) != null && (channelRoomLinkSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) != null && (channelLinkUsers = channelRoomLinkSyncDataLIZJ.getChannelLinkUsers()) != null) {
            Iterator<T> it = channelLinkUsers.iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    IBaseUser user = ((IChannelLinkUser) next3).getUser();
                    if (user != null) {
                        idString3 = user.getIdString();
                    } else {
                        idString3 = null;
                    }
                    if (Intrinsics.areEqual(idString3, userId)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            IChannelLinkUser iChannelLinkUser = (IChannelLinkUser) next3;
            if (iChannelLinkUser != null) {
                return iChannelLinkUser;
            }
        }
        List<C2381691I5c> value = this.c.getValue();
        if (value != null) {
            Iterator<T> it2 = value.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    IBaseUser user2 = ((C2381691I5c) next2).LIZ.getUser();
                    if (user2 != null) {
                        idString2 = user2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, userId)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C2381691I5c c2381691I5c = (C2381691I5c) next2;
            if (c2381691I5c != null) {
                return c2381691I5c.LIZ;
            }
        }
        List<IChannelLinkUser> value2 = this.d.getValue();
        if (value2 != null) {
            Iterator<T> it3 = value2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    IBaseUser user3 = ((IChannelLinkUser) next).getUser();
                    if (user3 != null) {
                        idString = user3.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, userId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IChannelLinkUser iChannelLinkUser2 = (IChannelLinkUser) next;
            if (iChannelLinkUser2 != null) {
                return iChannelLinkUser2;
            }
        }
        return null;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        IChannelLinkerLinkedListChangeContent linkedListChangeContent;
        List<IChannelLinkUser> channelLinkmicUserList;
        if (iMessage instanceof ILinkChannelMessage) {
            ILinkChannelMessage iLinkChannelMessage = (ILinkChannelMessage) iMessage;
            int messageType = (int) iLinkChannelMessage.getMessageType();
            if (messageType == ILinkChannelMessage.LinkChannelMessageType.TPYE_LINKER_CHANNEL_ENTER.getValue()) {
                iLinkChannelMessage.getEnterContent();
                return;
            }
            if (messageType == ILinkChannelMessage.LinkChannelMessageType.TPYE_LINKER_CHANNEL_LEAVE.getValue()) {
                iLinkChannelMessage.getLeaveContent();
                return;
            }
            if (messageType != ILinkChannelMessage.LinkChannelMessageType.TYPE_LINKER_CHANNEL_LINKER_LINKED_LIST_CHANGE.getValue() || (linkedListChangeContent = iLinkChannelMessage.getLinkedListChangeContent()) == null) {
                return;
            }
            long version = 0;
            if (linkedListChangeContent.getVersion() != 0 && this.f5021m <= linkedListChangeContent.getVersion()) {
                if (this.h == null) {
                    InterfaceC2381841I5r value = this.a.el1().getValue();
                    if (value == null) {
                        return;
                    }
                    value.LJIILLIIL("link-msg", "linkDataWRDS is null!!!");
                    return;
                }
                Disposable disposable = this.i;
                Integer numValueOf = null;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                    ILinkChannelMessage iLinkChannelMessage2 = this.l;
                    if (iLinkChannelMessage2 != null) {
                        IChannelLinkerLinkedListChangeContent linkedListChangeContent2 = iLinkChannelMessage2.getLinkedListChangeContent();
                        if (linkedListChangeContent2 != null) {
                            channelLinkmicUserList = linkedListChangeContent2.getChannelLinkmicUserList();
                        } else {
                            channelLinkmicUserList = null;
                        }
                        IChannelLinkerLinkedListChangeContent linkedListChangeContent3 = iLinkChannelMessage2.getLinkedListChangeContent();
                        if (linkedListChangeContent3 != null) {
                            version = linkedListChangeContent3.getVersion();
                        }
                        LIZ(version, iLinkChannelMessage2.getMessageId(), channelLinkmicUserList);
                    }
                }
                this.l = iLinkChannelMessage;
                InterfaceC2381841I5r value2 = this.a.el1().getValue();
                if (value2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("msgId = ");
                    sb.append(iLinkChannelMessage.getMessageId());
                    sb.append(", version = ");
                    sb.append(linkedListChangeContent.getVersion());
                    sb.append(", size = ");
                    List<IChannelLinkUser> channelLinkmicUserList2 = linkedListChangeContent.getChannelLinkmicUserList();
                    if (channelLinkmicUserList2 != null) {
                        numValueOf = Integer.valueOf(channelLinkmicUserList2.size());
                    }
                    sb.append(numValueOf);
                    value2.LJIILLIIL("link-msg", StringBuilderCache.release(sb));
                }
                C1580660r7t c1580660r7t = this.h;
                Intrinsics.checkNotNull(c1580660r7t);
                this.i = c1580660r7t.al1().LIZLLL(linkedListChangeContent.getVersion(), 1000L).take(1L).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS274S0300000_52(this, linkedListChangeContent, iLinkChannelMessage, 0), 1), new AConsumerS139S0100000_52((Function1) new ALambdaS274S0300000_52(this, linkedListChangeContent, iLinkChannelMessage, 1), 1));
                return;
            }
            InterfaceC2381841I5r value3 = this.a.el1().getValue();
            if (value3 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("wrds version exception, wrdsVersion = ");
                sb2.append(this.f5021m);
                sb2.append(", msgVersion = ");
                sb2.append(linkedListChangeContent.getVersion());
                sb2.append(", msgId = ");
                sb2.append(iLinkChannelMessage.getMessageId());
                value3.LJIILLIIL("link-msg", StringBuilderCache.release(sb2));
            }
            long j = this.f5021m;
            long version2 = linkedListChangeContent.getVersion();
            long messageId = iLinkChannelMessage.getMessageId();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("curr_wrds_version", j);
            jSONObject.put("msg_version", version2);
            jSONObject.put("msg_id", messageId);
            C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelLinkWrdsVersionException, jSONObject);
        }
    }

    public final void LIZIZ(long j, List<? extends IChannelLinkUser> list) {
        Object idString;
        C1E2J.l.getClass();
        InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
        if (interfaceC2381841I5rLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("linkFirstListUpdate，changedList.size = ");
            sb.append(list.size());
            sb.append(", version = ");
            sb.append(j);
            interfaceC2381841I5rLIZ.LJIILLIIL("UserInfoCenter", StringBuilderCache.release(sb));
        }
        LIZJ(j, list);
        Iterator<T> it = list.iterator();
        while (true) {
            idString = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            IBaseUser user = ((IChannelLinkUser) next).getUser();
            if (user != null) {
                idString = user.getIdString();
            }
            if (Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                idString = next;
                break;
            }
        }
        IChannelLinkUser iChannelLinkUser = (IChannelLinkUser) idString;
        if (iChannelLinkUser != null && iChannelLinkUser.getLinkStatus() == 2) {
            this.b.LIZ(iChannelLinkUser);
        }
        LIZ(j, 1000L, list);
    }

    public final void LIZJ(long j, List list) {
        String idString;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("version: ");
        sb2.append(j);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(" | ");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IChannelLinkUser iChannelLinkUser = (IChannelLinkUser) it.next();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("user_id: ");
            IBaseUser user = iChannelLinkUser.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            sb3.append(idString);
            sb3.append(", link_status: ");
            sb3.append(iChannelLinkUser.getLinkStatus());
            sb3.append(", silence_status: ");
            sb3.append(iChannelLinkUser.getSilenceStatus());
            sb3.append(", linker_reporter: ");
            sb3.append(iChannelLinkUser.getLinkerReportor());
            sb.append(StringBuilderCache.release(sb3));
            sb.append(", ");
        }
        InterfaceC2381841I5r value = this.a.el1().getValue();
        if (value != null) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            value.LJIILLIIL("UserInfoCenter", string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1I5T] */
    public C1I5Z(C1E2J dataContext, C1I5Q linkEngine, C2381731I5g centerCallback) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(linkEngine, "linkEngine");
        Intrinsics.checkNotNullParameter(centerCallback, "centerCallback");
        this.a = dataContext;
        this.b = centerCallback;
        BehaviorSubject<List<C2381691I5c>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.c = behaviorSubjectCreateDefault;
        BehaviorSubject<List<IChannelLinkUser>> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.d = behaviorSubjectCreateDefault2;
        this.e = new CopyOnWriteArrayList<>();
        this.k = new CompositeDisposable();
        linkEngine.LJFF(new C1I5M() { // from class: X.1I5T
            @Override // X.C1I5M
            public final void LIZJ(List<C2374801Hr1> speakers) {
                Intrinsics.checkNotNullParameter(speakers, "speakers");
                C1I5Z.LJ(this.LIZ, null, speakers, 1);
            }

            @Override // X.C1I5M
            public final void LIZ(String str) {
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRemoteUserJoined, rtcUserId = ");
                    sb.append(str);
                    interfaceC2381841I5rLIZ.LJIILLIIL("UserInfoCenter", StringBuilderCache.release(sb));
                }
                C1I5Z c1i5z = this.LIZ;
                if (str != null) {
                    if (!c1i5z.e.contains(str)) {
                        c1i5z.e.add(str);
                        return;
                    }
                    return;
                }
                c1i5z.getClass();
            }

            @Override // X.C1I5M
            public final void LIZIZ(String str) {
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRemoteUserLeave, rtcUserId = ");
                    sb.append(str);
                    interfaceC2381841I5rLIZ.LJIILLIIL("UserInfoCenter", StringBuilderCache.release(sb));
                }
                C1I5Z c1i5z = this.LIZ;
                if (str != null) {
                    if (c1i5z.e.contains(str)) {
                        c1i5z.e.remove(str);
                        return;
                    }
                    return;
                }
                c1i5z.getClass();
            }
        });
    }

    public final void LIZ(long j, long j2, List list) {
        boolean z;
        Object next;
        String idString;
        String idString2;
        String idString3;
        String idString4;
        IBaseUser user;
        if (list == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelLinkUserInfoCenter, currWrdsVersion: ");
        sb.append(this.f5021m);
        sb.append(", version: ");
        sb.append(j);
        sb.append(", msgId: ");
        sb.append(j2);
        ALogger.e("LinkService", StringBuilderCache.release(sb));
        LIZJ(j, list);
        if (this.f5021m > j) {
            return;
        }
        this.f5021m = j;
        Iterator it = list.iterator();
        while (true) {
            z = false;
            if (it.hasNext()) {
                next = it.next();
                if (((IChannelLinkUser) next).getLinkerReportor() == 1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IChannelLinkUser iChannelLinkUser = (IChannelLinkUser) next;
        if (iChannelLinkUser != null) {
            IChannelLinkUser iChannelLinkUser2 = this.f;
            if (iChannelLinkUser2 != null && (user = iChannelLinkUser2.getUser()) != null) {
                idString3 = user.getIdString();
            } else {
                idString3 = null;
            }
            IBaseUser user2 = iChannelLinkUser.getUser();
            if (user2 != null) {
                idString4 = user2.getIdString();
            } else {
                idString4 = null;
            }
            if (!Intrinsics.areEqual(idString3, idString4)) {
                this.b.LIZIZ(iChannelLinkUser, this.f);
                this.f = iChannelLinkUser;
            }
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            IBaseUser user3 = ((IChannelLinkUser) next2).getUser();
            if (user3 != null) {
                idString2 = user3.getIdString();
            } else {
                idString2 = null;
            }
            if (Intrinsics.areEqual(idString2, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                if (next2 == null) {
                    break;
                }
            }
        }
        this.b.LIZJ(null, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((IChannelLinkUser) obj).getLinkStatus() == 2) {
                arrayList.add(obj);
            }
        }
        LJ(this, arrayList, null, 2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((IChannelLinkUser) obj2).getLinkStatus() == 1) {
                arrayList2.add(obj2);
            }
        }
        List<IChannelLinkUser> value = this.d.getValue();
        if (value != null) {
            List<IChannelLinkUser> list2 = value;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
            for (Object obj3 : list2) {
                linkedHashMap.put(((IChannelLinkUser) obj3).getRtcUserId(), obj3);
            }
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            if (list2.size() != arrayList2.size()) {
                z = true;
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            IChannelLinkUser iChannelLinkUser3 = null;
            while (it3.hasNext()) {
                IChannelLinkUser iChannelLinkUser4 = (IChannelLinkUser) it3.next();
                Object obj4 = linkedHashMap.get(iChannelLinkUser4.getRtcUserId());
                if (obj4 == null) {
                    z = true;
                }
                IBaseUser user4 = iChannelLinkUser4.getUser();
                if (user4 != null) {
                    idString = user4.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, currentUserIdStr) && iChannelLinkUser4 != obj4) {
                    iChannelLinkUser3 = iChannelLinkUser4;
                }
                arrayList3.add(iChannelLinkUser4);
            }
            if (z) {
                this.d.onNext(arrayList3);
            }
            if (iChannelLinkUser3 != null) {
                this.b.LIZJ(new C2381691I5c(iChannelLinkUser3, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT), 1);
                return;
            }
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C1I5Z r13, java.util.List r14, java.util.List r15, int r16) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1I5Z.LJ(X.1I5Z, java.util.List, java.util.List, int):void");
    }
}
