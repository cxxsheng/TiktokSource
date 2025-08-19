package com.bytedance.android.live.liveinteract.feedv2.datamerge;

import X.C0C58;
import X.C0CAL;
import X.C0CI6;
import X.C0Q80;
import X.C0Q85;
import X.C0Q89;
import X.C0Q8Q;
import X.C2530909pA;
import X.C307660Buz;
import X.C309430Bxq;
import X.C309440Bxr;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.CrossRoomLinkmicUIInfo;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.wrds.MultiPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes8.dex */
public final class LPMultiLinkRemoteOnlineUserListHandler extends C0Q89 implements OnWRDSDataUpdateListener {
    public final List<C0Q8Q> b;
    public final C0Q80 c;
    public final List<ILinkPlayerInfoBridge> d;
    public final CompositeDisposable e;
    public OnRoomDataSyncListener f;

    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
    public final OnRoomDataSyncListener getDataSyncListener() {
        return this.f;
    }

    @Override // X.C0Q8Q
    public final void LIZIZ() {
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            messageHub.addWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, this, true);
        }
        LJII();
    }

    @Override // X.C0Q8Q
    public final void detach() {
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            messageHub.removeWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, this);
        }
        this.e.clear();
    }

    public final void LJII() {
        if (this.c.S6() != 5 && this.c.S6() != 9 && this.c.S6() != 1) {
            return;
        }
        IRoom room = this.c.getRoom();
        LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
        long id = room.getId();
        long j = KtExtFunsKt.parseLong(room.getAnchorId());
        String anchorId = room.getAnchorId();
        Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
        this.e.add(linkAnchorApi.getLinkListV2(id, j, anchorId, true, room.isOfficialChannelRoom()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 123), 73), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 142), 73)));
    }

    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
    public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
        this.f = onRoomDataSyncListener;
    }

    @Override // X.C0Q89, X.C0Q8Q
    public final C0Q85 LIZ(List<C0CI6> oldMergeDataList) {
        C0CI6 c0ci6;
        String idString;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10)), 16));
        for (Object obj : oldMergeDataList) {
            linkedHashMap.put(((C0CI6) obj).LIZ.getInteractId(), obj);
        }
        List<ILinkPlayerInfoBridge> list = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        boolean z = false;
        C0CI6 c0ci62 = null;
        while (it.hasNext()) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) it.next();
            C0CI6 c0ci63 = (C0CI6) linkedHashMap.get(iLinkPlayerInfoBridge.getInteractId());
            boolean z2 = true;
            if (c0ci63 != null) {
                if (c0ci63.LIZIZ(iLinkPlayerInfoBridge)) {
                    z2 = z;
                    c0ci6 = c0ci63;
                } else {
                    c0ci6 = C0CI6.LIZ(c0ci63, iLinkPlayerInfoBridge, null, null, null, 14);
                }
            } else {
                c0ci6 = new C0CI6(iLinkPlayerInfoBridge);
            }
            IBaseUser user = c0ci6.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, C307660Buz.LIZJ()) && c0ci6 != c0ci63) {
                c0ci62 = c0ci6;
            }
            arrayList.add(c0ci6);
            z = z2;
        }
        return new C0Q85(z, arrayList, c0ci62);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LPMultiLinkRemoteOnlineUserListHandler(List<? extends C0Q8Q> childHandlers, C0Q80 configProvider) {
        Intrinsics.checkNotNullParameter(childHandlers, "childHandlers");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        this.b = childHandlers;
        this.c = configProvider;
        this.d = new ArrayList();
        this.e = new CompositeDisposable();
    }

    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
    public final void LIZLLL(Object obj, String syncKey) {
        IRoomLinkMicSyncData iRoomLinkMicSyncData;
        Map.Entry entryLIZIZ;
        IRoomLinkerContentBridge iRoomLinkerContentBridge;
        List<IAnchorLinkUserBridge> linkedUsers;
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        List<ILinkPlayerInfoBridge> mutableList = null;
        if ((obj instanceof IRoomLinkMicSyncData) && (iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj) != null) {
            Map<Long, IRoomLinkerContentBridge> linkerContentMap = iRoomLinkMicSyncData.getLinkerContentMap();
            if (linkerContentMap != null && (entryLIZIZ = KotlinUtilsKt.LIZIZ(linkerContentMap)) != null && (iRoomLinkerContentBridge = (IRoomLinkerContentBridge) entryLIZIZ.getValue()) != null && (linkedUsers = iRoomLinkerContentBridge.getLinkedUsers()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedUsers, 10));
                Iterator<T> it = linkedUsers.iterator();
                while (it.hasNext()) {
                    arrayList.add(C309430Bxq.LJJJLZIJ((IAnchorLinkUserBridge) it.next(), true));
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                if (mutableList != null) {
                    Iterator<T> it2 = mutableList.iterator();
                    while (it2.hasNext()) {
                        C309440Bxr.LIZIZ((ILinkPlayerInfoBridge) it2.next(), iRoomLinkMicSyncData.getLinkerContentMap());
                    }
                }
            }
            LJI(mutableList, iRoomLinkMicSyncData.getLinkerContentMap(), iRoomLinkMicSyncData.getClientUIInfo());
        }
    }

    public final void LJI(List<ILinkPlayerInfoBridge> list, Map<Long, ? extends IRoomLinkerContentBridge> map, ClientUIInfo clientUIInfo) {
        Integer numValueOf;
        CrossRoomLinkmicUIInfo crossRoomLinkmic;
        String idString;
        C0C58.LJIIL().LJIILLIIL(map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoteOnlineListChanged: list.size = ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (list != null) {
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : list) {
                if (C0CAL.LIZ.getValue().booleanValue() && iLinkPlayerInfoBridge != null) {
                    int i = Integer.MIN_VALUE;
                    iLinkPlayerInfoBridge.setClientUIPosition(Integer.MIN_VALUE);
                    if (clientUIInfo != null && (crossRoomLinkmic = clientUIInfo.getCrossRoomLinkmic()) != null) {
                        Map<String, C2530909pA> userInfoString = crossRoomLinkmic.getUserInfoString();
                        if (userInfoString != null) {
                            IBaseUser user = iLinkPlayerInfoBridge.getUser();
                            if (user != null) {
                                idString = user.getIdString();
                            } else {
                                idString = null;
                            }
                            C2530909pA c2530909pA = userInfoString.get(idString);
                            if (c2530909pA != null) {
                                i = (int) c2530909pA.b;
                            }
                        }
                        iLinkPlayerInfoBridge.setClientUIPosition(i);
                    }
                }
                iLinkPlayerInfoBridge.setLinkRoomUser(true);
            }
        }
        if (!C307660Buz.LJFF(this.d, list)) {
            ((ArrayList) this.d).clear();
            if (list != null) {
                ((ArrayList) this.d).addAll(list);
            }
            C0Q85 c0q85LIZ = LIZ(LJ().LJJLJLI());
            boolean z = c0q85LIZ.LIZ;
            Iterator<C0Q8Q> it = this.b.iterator();
            while (it.hasNext()) {
                c0q85LIZ = it.next().LIZ(c0q85LIZ.LIZIZ);
                if (c0q85LIZ.LIZ) {
                    z = true;
                }
            }
            if (z) {
                c0q85LIZ.LIZ = true;
                LJ().LJLILLLLZI(c0q85LIZ);
            }
        }
    }
}
