package com.bytedance.android.live.liveinteract.feedv2.datamerge;

import X.C0CAL;
import X.C0CI6;
import X.C0Q6W;
import X.C0Q80;
import X.C0Q85;
import X.C0Q89;
import X.C0Q8Q;
import X.C2530909pA;
import X.C307660Buz;
import X.C309430Bxq;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.message.CrossRoomLinkmicUIInfo;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.wrds.MultiPreviewSyncDataType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes8.dex */
public final class LivePreviewMultiLinkOnlineUserListHandler extends C0Q89 implements OnMessageListener, OnWRDSDataUpdateListener {
    public final List<C0Q8Q> b;
    public final C0Q80 c;
    public final List<ILinkPlayerInfoBridge> d;
    public final List<ILinkPlayerInfoBridge> e;
    public List<LinkmicPositionItem> f;
    public final CompositeDisposable g;
    public OnRoomDataSyncListener h;

    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
    public final OnRoomDataSyncListener getDataSyncListener() {
        return this.h;
    }

    @Override // X.C0Q8Q
    public final void LIZIZ() {
        C0Q80 c0q80 = this.c;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach: MessageHub = ");
        sb.append(LJ().getMessageHub());
        c0q80.a8(iHashCode, "LivePreviewMultiLinkOnlineUserListHandler", StringBuilderCache.release(sb), true);
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            String key = MessageType.LINKER.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            messageHub.addMessageListener(key, this);
        }
        MessageHub messageHub2 = LJ().getMessageHub();
        if (messageHub2 != null) {
            String key2 = MessageType.LINK_MIC.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
            messageHub2.addMessageListener(key2, this);
        }
        MessageHub messageHub3 = LJ().getMessageHub();
        if (messageHub3 != null) {
            messageHub3.addWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, this, true);
        }
        LJIIIIZZ(true);
    }

    @Override // X.C0Q8Q
    public final void detach() {
        C0Q80 c0q80 = this.c;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detach: MessageHub = ");
        sb.append(LJ().getMessageHub());
        c0q80.a8(iHashCode, "LivePreviewMultiLinkOnlineUserListHandler", StringBuilderCache.release(sb), true);
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            String key = MessageType.LINKER.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            messageHub.removeMessageListener(key, this);
        }
        MessageHub messageHub2 = LJ().getMessageHub();
        if (messageHub2 != null) {
            String key2 = MessageType.LINK_MIC.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
            messageHub2.removeMessageListener(key2, this);
        }
        MessageHub messageHub3 = LJ().getMessageHub();
        if (messageHub3 != null) {
            messageHub3.removeWRDSListener(MultiPreviewSyncDataType.ROOM_LINK_MIC_SYNC_DATA, this);
        }
        this.g.clear();
    }

    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
    public final void setDataSyncListener(OnRoomDataSyncListener onRoomDataSyncListener) {
        this.h = onRoomDataSyncListener;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (this.c.S6() == 5 && (iMessage instanceof ILinkerMessageBridge)) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            if (iLinkerMessageBridge.getMType() == 12) {
                List<IAnchorLinkUserBridge> mLinkUsers = iLinkerMessageBridge.getMUpdateUser().getMLinkUsers();
                Intrinsics.checkNotNullExpressionValue(mLinkUsers, "getMLinkUsers(...)");
                LJII(C309430Bxq.LJJL(mLinkUsers, false), iLinkerMessageBridge.getMUpdateUser().getClientUiInfo());
            }
        }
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
        List<ILinkPlayerInfoBridge> list = this.e;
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

    @Override // X.C0Q89, X.C0Q8Q
    public final C0Q85 LIZJ(List<C0CI6> oldMergeDataList) {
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.util.List<? extends com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r8) {
        /*
            r7 = this;
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r7.f
            boolean r0 = X.C307660Buz.LJ(r0, r8)
            r5 = 1
            r4 = r0 ^ 1
            X.0Q80 r3 = r7.c
            int r2 = r7.hashCode()
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onLockListChanged: hasModified = "
            r6.append(r0)
            r6.append(r4)
            java.lang.String r0 = ", oldList = "
            r6.append(r0)
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r7.f
            r1 = 0
            if (r0 == 0) goto L72
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2d:
            r6.append(r0)
            java.lang.String r0 = ", newList = "
            r6.append(r0)
            if (r8 == 0) goto L3f
            int r0 = r8.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L3f:
            r6.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            java.lang.String r0 = "LivePreviewMultiLinkOnlineUserListHandler"
            r3.a8(r2, r0, r1, r5)
            if (r4 == 0) goto L90
            if (r8 == 0) goto L7a
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r8, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r8.iterator()
        L5e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r1.next()
            com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r0 = (com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem) r0
            com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem r0 = com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItemKt.copy(r0)
            r2.add(r0)
            goto L5e
        L72:
            r0 = r1
            goto L2d
        L74:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r2)
            if (r0 != 0) goto L7f
        L7a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L7f:
            r7.f = r0
            X.0Py5 r1 = r7.LJ()
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r7.f
            if (r0 != 0) goto L8d
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L8d:
            r1.LJJLIL(r0)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.feedv2.datamerge.LivePreviewMultiLinkOnlineUserListHandler.LJI(java.util.List):void");
    }

    public final void LJIIIIZZ(boolean z) {
        if (!z && this.c.S6() != 5 && this.c.S6() != 9 && this.c.S6() != 1) {
            return;
        }
        IRoom room = this.c.getRoom();
        LinkAnchorApi linkAnchorApi = (LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class);
        long id = room.getId();
        long j = KtExtFunsKt.parseLong(room.getAnchorId());
        String anchorId = room.getAnchorId();
        Intrinsics.checkNotNullExpressionValue(anchorId, "getAnchorId(...)");
        this.g.add(linkAnchorApi.getLinkListV2(id, j, anchorId, true, room.isOfficialChannelRoom()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 143), 74), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 144), 74)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LivePreviewMultiLinkOnlineUserListHandler(List<? extends C0Q8Q> childHandlers, C0Q80 configProvider) {
        Intrinsics.checkNotNullParameter(childHandlers, "childHandlers");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        this.b = childHandlers;
        this.c = configProvider;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new CompositeDisposable();
    }

    @Override // com.bytedance.android.livesdkapi.message.OnWRDSDataUpdateListener
    public final void LIZLLL(Object obj, String syncKey) {
        IRoomLinkMicSyncData iRoomLinkMicSyncData;
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
        if ((!((Boolean) C0Q6W.LLLLLILLIL.getValue(null, C0Q6W.LIZ[189])).booleanValue() || !this.c.getRoom().isOfficialChannelRoom()) && (obj instanceof IRoomLinkMicSyncData) && (iRoomLinkMicSyncData = (IRoomLinkMicSyncData) obj) != null) {
            List<IAnchorLinkUserBridge> mLinkUsers = iRoomLinkMicSyncData.getMLinkUsers();
            if (mLinkUsers != null) {
                LJII(C309430Bxq.LJJL(mLinkUsers, false), iRoomLinkMicSyncData.getClientUIInfo());
            }
            LJI(iRoomLinkMicSyncData.getLockedPositions());
        }
    }

    public final void LJII(List<ILinkPlayerInfoBridge> list, ClientUIInfo clientUIInfo) {
        CrossRoomLinkmicUIInfo crossRoomLinkmic;
        String idString;
        boolean z = !C307660Buz.LJFF(this.d, list);
        C0Q80 c0q80 = this.c;
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOnlineListChanged: hasModified = ");
        sb.append(z);
        sb.append(", oldList = ");
        sb.append(((ArrayList) this.d).size());
        sb.append(", newList = ");
        sb.append(Integer.valueOf(list.size()));
        c0q80.a8(iHashCode, "LivePreviewMultiLinkOnlineUserListHandler", StringBuilderCache.release(sb), true);
        if (z) {
            ((ArrayList) this.d).clear();
            ((ArrayList) this.d).addAll(list);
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
            }
            LJ().LJJLIIIJLLLLLLLZ(list);
            C0Q85 c0q85LIZJ = LIZJ(LJ().LJJLJ());
            boolean z2 = c0q85LIZJ.LIZ;
            Iterator<C0Q8Q> it = this.b.iterator();
            while (it.hasNext()) {
                c0q85LIZJ = it.next().LIZJ(c0q85LIZJ.LIZIZ);
                if (c0q85LIZJ.LIZ) {
                    z2 = true;
                }
            }
            if (z2) {
                c0q85LIZJ.LIZ = true;
                LJ().LJLIIL(c0q85LIZJ);
            }
        }
    }
}
