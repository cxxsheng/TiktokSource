package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJA, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJA extends C0CHR {
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> b;
    public String c;
    public long d;
    public String e;
    public ILinkMicQuickInteract f;
    public QuickInteractTask g;
    public boolean h;
    public final C0CJB i;

    @Override // X.C0CHV
    public final void detach() {
        this.b.B(this.i);
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        this.b.K(this.i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call attach, store = ");
        sb.append(C311230C1u.LIZ);
        C0Q4F.LJ("FanTicketUpdateHandler", StringBuilderCache.release(sb));
        C307980BvV c307980BvV = C311230C1u.LIZ;
        if (c307980BvV != null) {
            c307980BvV.LJLLLL(C0CJE.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0CJD
                @Override // X.InterfaceC308020BvZ
                public final void LIZ(AbstractC307990BvW store, Object obj) {
                    Intrinsics.checkNotNullParameter(store, "store");
                    if (obj instanceof C0CJF) {
                        C0CJA c0cja = this.LIZ;
                        c0cja.h = false;
                        c0cja.g = ((C0CJF) obj).LIZ;
                        c0cja.LJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("OnReceiveInteractTask, task: ");
                        sb2.append(this.LIZ.g);
                        C307660Buz.LIZ("FanTicketUpdateHandler", StringBuilderCache.release(sb2), false);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0CJB] */
    public C0CJA(ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter) {
        Intrinsics.checkNotNullParameter(linkUserCenter, "linkUserCenter");
        this.b = linkUserCenter;
        this.c = "";
        this.h = true;
        this.i = new C310000Byl() { // from class: X.0CJB
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIILL(String userId, long j, String str, ILinkMicQuickInteract iLinkMicQuickInteract) {
                String ownerUserIdString;
                IRoom value;
                Intrinsics.checkNotNullParameter(userId, "userId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTicketUpdated, userId: ");
                sb.append(userId);
                sb.append(", ticketStr: ");
                sb.append(str);
                C307660Buz.LIZ("FanTicketUpdateHandler", StringBuilderCache.release(sb), false);
                C0CJA c0cja = this.a;
                c0cja.h = true;
                c0cja.c = userId;
                c0cja.d = j;
                c0cja.e = str;
                c0cja.f = iLinkMicQuickInteract;
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    ownerUserIdString = value.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                if (Intrinsics.areEqual(userId, ownerUserIdString)) {
                    C309360Bxj.LJFF().LJJIFFI();
                }
                this.a.LJ();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge] */
    /* JADX WARN: Type inference failed for: r12v3, types: [X.0CI3, X.0CIt] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.0CIt] */
    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        Object idString;
        Object obj;
        boolean z;
        C0CI6 c0ci6LIZ;
        C0CI3 c0ci3;
        Pair pair;
        C0CI3 c0ci32;
        Object idString2;
        Object idString3;
        boolean z2;
        C0CI6 c0ci6LIZ2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        C0CI3 c0ci33 = null;
        boolean z3 = false;
        C0CI6 c0ci6 = null;
        for (C0CI6 c0ci62 : oldMergeDataList) {
            if (this.h) {
                IBaseUser user = c0ci62.LIZ.getUser();
                if (user != null) {
                    idString3 = user.getIdString();
                } else {
                    idString3 = c0ci33;
                }
                if (Intrinsics.areEqual(idString3, this.c) && !c0ci62.LIZ.getFanTicketDisplayStr().equals(this.e)) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridgeCopy = ILinkPlayerInfoBridgeKt.copy(c0ci62.LIZ);
                    String str = this.e;
                    if (str == null) {
                        str = "";
                    }
                    iLinkPlayerInfoBridgeCopy.setFanTicketDisplayStr(str);
                    iLinkPlayerInfoBridgeCopy.setFanTicket(this.d);
                    HashMap map = new HashMap(c0ci62.LIZLLL);
                    String str2 = this.e;
                    if (str2 != null) {
                        map.put("EXT_KEY_QUICK_INTERACT_MESSAGE", new QuickInteractTask(this.c, str2, 0, this.f));
                    }
                    c0ci6LIZ2 = C0CI6.LIZ(c0ci62, iLinkPlayerInfoBridgeCopy, c0ci33, c0ci33, map, 6);
                    z2 = true;
                } else {
                    z2 = false;
                    c0ci6LIZ2 = c0ci62;
                }
                pair = new Pair(c0ci6LIZ2, Boolean.valueOf(z2));
                c0ci32 = c0ci33;
            } else {
                IBaseUser user2 = c0ci62.LIZ.getUser();
                if (user2 != null) {
                    idString = user2.getIdString();
                } else {
                    idString = c0ci33;
                }
                QuickInteractTask quickInteractTask = this.g;
                if (quickInteractTask != null) {
                    obj = quickInteractTask.LIZ;
                } else {
                    obj = c0ci33;
                }
                if (Intrinsics.areEqual(idString, obj)) {
                    HashMap map2 = new HashMap(c0ci62.LIZLLL);
                    map2.put("EXT_KEY_QUICK_INTERACT_TASK", this.g);
                    c0ci62 = c0ci62;
                    ?? r11 = c0ci33;
                    ?? r12 = c0ci33;
                    c0ci6LIZ = C0CI6.LIZ(c0ci62, r11, r12, r12, map2, 7);
                    z = true;
                    c0ci3 = r12;
                } else {
                    z = false;
                    c0ci6LIZ = c0ci62;
                    c0ci3 = c0ci33;
                }
                pair = new Pair(c0ci6LIZ, Boolean.valueOf(z));
                c0ci32 = c0ci3;
            }
            if (((Boolean) pair.getSecond()).booleanValue()) {
                z3 = true;
            }
            C0CI6 c0ci63 = (C0CI6) pair.getFirst();
            IBaseUser user3 = c0ci63.LIZ.getUser();
            if (user3 != null) {
                idString2 = user3.getIdString();
            } else {
                idString2 = c0ci32;
            }
            if (Intrinsics.areEqual(idString2, C307660Buz.LIZJ()) && c0ci63 != c0ci62) {
                c0ci6 = c0ci63;
            }
            arrayList.add(c0ci63);
            c0ci33 = c0ci32;
        }
        return new C315210CHc(z3, arrayList, c0ci6);
    }
}
