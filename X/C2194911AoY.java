package X;

import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.dsp.common.utils.LunaUserStatus;
import com.ss.android.ugc.aweme.dsp.common.utils.VIPStatus;
import com.ss.android.ugc.aweme.dsp.luna.event.LunaAfterVipStatusChangedEvent;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo;
import com.ss.android.ugc.aweme.miniluna.viprefactor.db.CommerceInfoActivityFreeEntity;
import com.ss.android.ugc.aweme.miniluna.viprefactor.db.CommerceInfoMemberShipEntity;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1AoY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194911AoY extends VipRefresher implements InterfaceC2195191Ap0 {
    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "VipRefresherV2";
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final LunaUserStatus LJFF() {
        return LunaUserStatus.UnKnow;
    }

    public C2194911AoY() {
        Lazy<CommerceInfoRepo> lazy = CommerceInfoRepo.LJIIIZ;
        C0KIF.LIZ().LIZ.add(this);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final String LIZLLL() {
        Lazy<CommerceInfoRepo> lazy = CommerceInfoRepo.LJIIIZ;
        String str = C0KIF.LIZ().LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final String LJI() throws JSONException {
        String vipStage;
        Lazy<CommerceInfoRepo> lazy = CommerceInfoRepo.LJIIIZ;
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntityLIZ = C0KIF.LIZ().LIZ();
        if (commerceInfoMemberShipEntityLIZ == null || (vipStage = commerceInfoMemberShipEntityLIZ.getVipStage()) == null) {
            return VIPStatus.FREE.getStatus();
        }
        return vipStage;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final boolean LJII() throws JSONException {
        Boolean boolIsPayingUser;
        Lazy<CommerceInfoRepo> lazy = CommerceInfoRepo.LJIIIZ;
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntityLIZ = C0KIF.LIZ().LIZ();
        if (commerceInfoMemberShipEntityLIZ != null && (boolIsPayingUser = commerceInfoMemberShipEntityLIZ.isPayingUser()) != null) {
            return boolIsPayingUser.booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final void LJIIIZ() {
        this.e = true;
        Lazy<CommerceInfoRepo> lazy = CommerceInfoRepo.LJIIIZ;
        CommerceInfoRepo.LJFF(C0KIF.LIZ(), CommerceInfoRepo.LJIIJ, false, 6);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final boolean LJIIIIZZ() throws JSONException {
        long jLongValue;
        Lazy<CommerceInfoRepo> lazy = CommerceInfoRepo.LJIIIZ;
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntityLIZ = C0KIF.LIZ().LIZ();
        if (commerceInfoMemberShipEntityLIZ == null || !Intrinsics.areEqual(commerceInfoMemberShipEntityLIZ.isVip(), Boolean.TRUE)) {
            return false;
        }
        Long expireDate = commerceInfoMemberShipEntityLIZ.getExpireDate();
        if (expireDate != null) {
            jLongValue = expireDate.longValue();
        } else {
            jLongValue = 10;
        }
        if (jLongValue < C102S.LIZIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final void LJIIJJI() throws JSONException {
        Lazy<CommerceInfoRepo> lazy = CommerceInfoRepo.LJIIIZ;
        CommerceInfoRepo commerceInfoRepoLIZ = C0KIF.LIZ();
        commerceInfoRepoLIZ.LJ.clear();
        QmiHandler.removeCallbacks2((Handler) commerceInfoRepoLIZ.LJIIIIZZ.getValue(), (Runnable) commerceInfoRepoLIZ.LJII.getValue());
        commerceInfoRepoLIZ.LJI = 0L;
        CommerceInfoMemberShipEntity commerceInfoMemberShipEntityLIZ = commerceInfoRepoLIZ.LIZ();
        CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity = commerceInfoRepoLIZ.LIZJ;
        commerceInfoRepoLIZ.LJII(null);
        commerceInfoRepoLIZ.LIZJ = null;
        commerceInfoRepoLIZ.LIZLLL = null;
        commerceInfoRepoLIZ.LJ(commerceInfoMemberShipEntityLIZ, true);
        commerceInfoRepoLIZ.LIZLLL(commerceInfoActivityFreeEntity);
        new C21712719rW("CommerceInfoRepo").LIZJ("resetStatus", null);
    }

    @Override // X.InterfaceC2195191Ap0
    public final void LIZIZ(CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity, CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity2) {
        if (!Intrinsics.areEqual(commerceInfoActivityFreeEntity, commerceInfoActivityFreeEntity2)) {
            Iterator<InterfaceC2195121Aot> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().tZ0();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        return r9.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if ((r2 / 86400000) > (r4 / 86400000)) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001f, code lost:
    
        if (X.C0KIF.LIZ().LJFF == true) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r9 == null) goto L23;
     */
    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LJIIL(kotlin.jvm.functions.Function0<? extends T> r9, kotlin.jvm.functions.Function0<? extends T> r10) throws java.text.ParseException {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto L4e
            kotlin.Lazy<com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo> r0 = com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo.LJIIIZ
            com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo r0 = X.C0KIF.LIZ()
            com.ss.android.ugc.aweme.miniluna.viprefactor.db.CommerceInfoActivityFreeEntity r2 = r0.LIZJ
            r1 = 1
            if (r2 != 0) goto L28
            com.ss.android.ugc.aweme.miniluna.viprefactor.CommerceInfoRepo r0 = X.C0KIF.LIZ()
            boolean r0 = r0.LJFF
            if (r0 != r1) goto L4e
        L21:
            if (r9 == 0) goto L55
            java.lang.Object r0 = r9.invoke()
            return r0
        L28:
            java.lang.String r0 = r2.getEndDate()
            if (r0 == 0) goto L4e
            long r6 = X.C1777880wFz.LIZ(r0)
            java.lang.String r0 = r2.getLatestApplyDate()
            if (r0 == 0) goto L4e
            long r4 = X.C1777880wFz.LIZ(r0)
            long r2 = X.C102S.LIZ()
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 > 0) goto L4e
            r0 = 86400000(0x5265c00, double:4.2687272E-316)
            long r2 = r2 / r0
            long r4 = r4 / r0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L4e
            goto L21
        L4e:
            if (r10 == 0) goto L55
            java.lang.Object r0 = r10.invoke()
            return r0
        L55:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194911AoY.LJIIL(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):java.lang.Object");
    }

    @Override // X.InterfaceC2195191Ap0
    public final void LIZ(CommerceInfoMemberShipEntity commerceInfoMemberShipEntity, CommerceInfoMemberShipEntity commerceInfoMemberShipEntity2, boolean z) throws JSONException {
        Boolean boolIsVip;
        Boolean boolIsVip2;
        Boolean boolIsVip3;
        C21712719rW c21712719rW = new C21712719rW("VipRefresherV2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMemberShipUpdated, old: ");
        Boolean boolIsVip4 = null;
        if (commerceInfoMemberShipEntity != null) {
            boolIsVip = commerceInfoMemberShipEntity.isVip();
        } else {
            boolIsVip = null;
        }
        sb.append(boolIsVip);
        sb.append(", new: ");
        if (commerceInfoMemberShipEntity2 != null) {
            boolIsVip2 = commerceInfoMemberShipEntity2.isVip();
        } else {
            boolIsVip2 = null;
        }
        sb.append(boolIsVip2);
        sb.append(", fromExpire:");
        sb.append(z);
        c21712719rW.LIZJ(StringBuilderCache.release(sb), null);
        if (commerceInfoMemberShipEntity != null) {
            boolIsVip3 = commerceInfoMemberShipEntity.isVip();
        } else {
            boolIsVip3 = null;
        }
        if (commerceInfoMemberShipEntity2 != null) {
            boolIsVip4 = commerceInfoMemberShipEntity2.isVip();
        }
        if (!Intrinsics.areEqual(boolIsVip3, boolIsVip4) || z || (commerceInfoMemberShipEntity != null && Intrinsics.areEqual(commerceInfoMemberShipEntity.isVip(), Boolean.TRUE) && commerceInfoMemberShipEntity2 != null && Intrinsics.areEqual(commerceInfoMemberShipEntity2.isVip(), Boolean.TRUE) && !Intrinsics.areEqual(commerceInfoMemberShipEntity.getExpireDate(), commerceInfoMemberShipEntity2.getExpireDate()))) {
            Iterator<InterfaceC2195121Aot> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().oP();
            }
            Iterator<InterfaceC2195121Aot> it2 = this.d.iterator();
            while (it2.hasNext()) {
                it2.next().HI0();
            }
            EventBusWrapper.post(new LunaAfterVipStatusChangedEvent());
        }
    }
}
