package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverSwitchHelper;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.livesdk.interactivity.api.IGroupLiveService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645850sp2 implements C07VH {
    public final GiftReceiverRepoService a;
    public final GiftLogService b;
    public final InterfaceC1642330sjM c;
    public String d;
    public final Map<String, String> e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d = "";
    }

    public final IBaseUser LIZ() {
        IBaseUser owner = this.c.getRoom().getOwner();
        if (owner == null) {
            return (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        }
        return owner;
    }

    public final IBaseUser LIZIZ() {
        Object next;
        String anchorIdBeforeJump;
        IGroupLiveService iGroupLiveService;
        if (!((Boolean) GiftReceiverSwitchHelper.LIZJ.getValue()).booleanValue()) {
            C21223317um.LIZJ(4, "GiftRecommendReceiverService", "switch is closed", null);
            return LIZ();
        }
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        String anchorIdBeforeJump2 = this.d;
        if (anchorIdBeforeJump2.length() <= 0 && ((iGroupLiveService = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class)) == null || (anchorIdBeforeJump2 = iGroupLiveService.getAnchorIdBeforeJump()) == null)) {
            anchorIdBeforeJump2 = "";
        }
        Iterator<T> it = this.a.LJII().LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((IBaseUserBase) next).getIdString(), anchorIdBeforeJump2) && !Intrinsics.areEqual(anchorIdBeforeJump2, idString)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IBaseUser iBaseUser = (IBaseUser) next;
        IGroupLiveService iGroupLiveService2 = (IGroupLiveService) ServiceManager.getService(IGroupLiveService.class);
        if (iGroupLiveService2 != null) {
            anchorIdBeforeJump = iGroupLiveService2.getAnchorIdBeforeJump();
        } else {
            anchorIdBeforeJump = null;
        }
        if (Intrinsics.areEqual(anchorIdBeforeJump2, anchorIdBeforeJump)) {
            this.e.put("group_live_to_user_st", "throw");
        }
        if (iBaseUser == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use default receiver anchor ");
            sb.append(LIZ().getIdString());
            C21223317um.LIZJ(4, "GiftRecommendReceiverService", StringBuilderCache.release(sb), null);
            this.e.put("to_user_st", "to_anchor");
            return LIZ();
        }
        return iBaseUser;
    }

    public C1645850sp2(GiftReceiverRepoService giftReceiverRepoService, GiftLogService giftLogService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(giftReceiverRepoService, "giftReceiverRepoService");
        Intrinsics.checkNotNullParameter(giftLogService, "giftLogService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = giftReceiverRepoService;
        this.b = giftLogService;
        this.c = roomDataService;
        this.d = "";
        this.e = new LinkedHashMap();
    }

    public final void LIZJ(String targetUid, String reason, Map<String, String> map, Map<String, String> map2) {
        Intrinsics.checkNotNullParameter(targetUid, "targetUid");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!((Boolean) GiftReceiverSwitchHelper.LIZJ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch is closed, newReceiver: ");
            sb.append(targetUid);
            sb.append(", reason: ");
            sb.append(reason);
            C21223317um.LIZJ(4, "GiftRecommendReceiverService", StringBuilderCache.release(sb), null);
            return;
        }
        this.d = targetUid;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("receiver add success, newReceiver: ");
        sb2.append(targetUid);
        sb2.append(", reason: ");
        sb2.append(reason);
        C21223317um.LIZJ(4, "GiftRecommendReceiverService", StringBuilderCache.release(sb2), null);
        this.b.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("to_user_id", targetUid);
        linkedHashMap.put("to_user_type", GiftLogService.LJIIIIZZ(targetUid));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_show_send_recommend", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            if (map2 != null) {
                this.e.putAll(map2);
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
