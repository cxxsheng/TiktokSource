package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJ9, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJ9 extends C0CHT {
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public ILinkMicQuickInteract LJFF;
    public boolean LJI;
    public final C0CJC LJII;

    @Override // X.C0CHM
    public final void detach() {
        this.LIZIZ.B(this.LJII);
    }

    @Override // X.C0CHM
    public final void LIZIZ() {
        this.LIZIZ.K(this.LJII);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call attach, store = ");
        sb.append(C311230C1u.LIZ);
        C0Q4F.LJ("FanTicketUpdateHandler", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0CJC] */
    public C0CJ9(ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter) {
        Intrinsics.checkNotNullParameter(linkUserCenter, "linkUserCenter");
        this.LIZIZ = linkUserCenter;
        this.LIZJ = "";
        this.LJI = true;
        this.LJII = new C310000Byl() { // from class: X.0CJC
            @Override // X.C310000Byl, X.C0CAI
            public final void LJIILL(String userId, long j, String str, ILinkMicQuickInteract iLinkMicQuickInteract) {
                Intrinsics.checkNotNullParameter(userId, "userId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTicketUpdated, userId: ");
                sb.append(userId);
                sb.append(", ticketStr: ");
                sb.append(str);
                C307660Buz.LIZ("RemoteFanTicketUpdateHandler", StringBuilderCache.release(sb), false);
                C0CJ9 c0cj9 = this.a;
                c0cj9.LJI = true;
                c0cj9.LIZJ = userId;
                c0cj9.LIZLLL = j;
                c0cj9.LJ = str;
                c0cj9.LJFF = iLinkMicQuickInteract;
                c0cj9.LIZLLL();
            }
        };
    }

    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.0CI3, com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v3, types: [X.0CI3, X.0CIt] */
    /* JADX WARN: Type inference failed for: r12v5 */
    @Override // X.C0CHT, X.C0CHM
    public final C315210CHc LIZ(List<C0CI6> oldMergeDataList) {
        String idString;
        boolean z;
        C0CI6 c0ci6LIZ;
        String str;
        Pair pair;
        String str2;
        String idString2;
        String idString3;
        boolean z2;
        C0CI6 c0ci6LIZ2;
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldMergeDataList, 10));
        Iterator<T> it = oldMergeDataList.iterator();
        C315640CIt c315640CIt = 0;
        boolean z3 = false;
        C0CI6 c0ci6 = null;
        while (true) {
            String str3 = "";
            if (!it.hasNext()) {
                break;
            }
            C0CI6 c0ci62 = (C0CI6) it.next();
            if (this.LJI) {
                IBaseUser user = c0ci62.LIZ.getUser();
                if (user != null) {
                    idString3 = user.getIdString();
                } else {
                    idString3 = c315640CIt;
                }
                if (Intrinsics.areEqual(idString3, this.LIZJ) && !c0ci62.LIZ.getFanTicketDisplayStr().equals(this.LJ)) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridgeCopy = ILinkPlayerInfoBridgeKt.copy(c0ci62.LIZ);
                    String str4 = this.LJ;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    iLinkPlayerInfoBridgeCopy.setFanTicketDisplayStr(str3);
                    iLinkPlayerInfoBridgeCopy.setFanTicket(this.LIZLLL);
                    HashMap map = new HashMap(c0ci62.LIZLLL);
                    String str5 = this.LJ;
                    if (str5 != null) {
                        map.put("EXT_KEY_QUICK_INTERACT_MESSAGE", new QuickInteractTask(this.LIZJ, str5, 0, this.LJFF));
                    }
                    c0ci6LIZ2 = C0CI6.LIZ(c0ci62, iLinkPlayerInfoBridgeCopy, c315640CIt, c315640CIt, map, 6);
                    z2 = true;
                } else {
                    z2 = false;
                    c0ci6LIZ2 = c0ci62;
                }
                pair = new Pair(c0ci6LIZ2, Boolean.valueOf(z2));
                str2 = c315640CIt;
            } else {
                IBaseUser user2 = c0ci62.LIZ.getUser();
                if (user2 != null) {
                    idString = user2.getIdString();
                } else {
                    idString = c315640CIt;
                }
                if (Intrinsics.areEqual(idString, c315640CIt)) {
                    HashMap map2 = new HashMap(c0ci62.LIZLLL);
                    map2.put("EXT_KEY_QUICK_INTERACT_TASK", c315640CIt);
                    c0ci62 = c0ci62;
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c315640CIt;
                    ?? r12 = c315640CIt;
                    c0ci6LIZ = C0CI6.LIZ(c0ci62, iLinkPlayerInfoBridge, r12, r12, map2, 7);
                    z = true;
                    str = r12;
                } else {
                    z = false;
                    c0ci6LIZ = c0ci62;
                    str = c315640CIt;
                }
                pair = new Pair(c0ci6LIZ, Boolean.valueOf(z));
                str2 = str;
            }
            if (((Boolean) pair.getSecond()).booleanValue()) {
                z3 = true;
            }
            C0CI6 c0ci63 = (C0CI6) pair.getFirst();
            IBaseUser user3 = c0ci63.LIZ.getUser();
            if (user3 != null) {
                idString2 = user3.getIdString();
            } else {
                idString2 = str2;
            }
            if (Intrinsics.areEqual(idString2, C307660Buz.LIZJ()) && c0ci63 != c0ci62) {
                c0ci6 = c0ci63;
            }
            arrayList.add(c0ci63);
            c315640CIt = str2;
        }
        if (!z3) {
            C307660Buz.LIZ("RemoteFanTicketUpdateHandler", "clearCache", false);
            this.LIZJ = "";
            this.LIZLLL = 0L;
            this.LJ = c315640CIt;
            this.LJFF = c315640CIt;
        }
        return new C315210CHc(z3, arrayList, c0ci6);
    }
}
