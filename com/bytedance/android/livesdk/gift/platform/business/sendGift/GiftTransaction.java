package com.bytedance.android.livesdk.gift.platform.business.sendGift;

import X.AbstractC1644770snI;
import X.AbstractC1644790snK;
import X.AbstractC1644900snV;
import X.C1640280sg3;
import X.C1640740sgn;
import X.C1641850sia;
import X.C1642800sk7;
import X.C1644670sn8;
import X.C1644730snE;
import X.C1644780snJ;
import X.C1644840snP;
import X.C1644870snS;
import X.C1644890snU;
import X.C1644910snW;
import X.C1644920snX;
import X.C1644940snZ;
import X.C1644950sna;
import X.C1644970snc;
import X.C1644980snd;
import X.C1645340soD;
import X.C1645650soi;
import X.C1646420spx;
import X.C1650630swk;
import X.C20896016j5;
import X.C21198317qk;
import X.C21223317um;
import X.C21236917wy;
import X.C790800UtP;
import X.C946800adX;
import X.InterfaceC1641350shm;
import X.InterfaceC1644740snF;
import X.InterfaceC1644880snT;
import X.InterfaceC1644990sne;
import X.InterfaceC1645360soF;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.IPropConsumeResult;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.model.SeriesGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftStrategy;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.DialogAfterSendService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.FePageAfterSendService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftTransaction implements InterfaceC1645360soF {
    public final C1645340soD LIZ;
    public final IRoom LIZIZ;
    public final DataCenter LIZJ;
    public final boolean LIZLLL;
    public final C1644890snU LJ;
    public boolean LJFF;
    public boolean LJI;
    public AbstractC1644790snK LJII;
    public final PublishSubject<ExtraResponse<ISendGiftResult, ? extends Extra>> LJIIIIZZ;
    public final PublishSubject<ExtraResponse<IPropConsumeResult, Extra>> LJIIIZ;
    public final List<InterfaceC1644740snF> LJIIJ;
    public final List<InterfaceC1644740snF> LJIIJJI;
    public final List<InterfaceC1644740snF> LJIIL;
    public final List<InterfaceC1644880snT> LJIILIIL;
    public C790800UtP LJIILJJIL;
    public final List<AbstractC1644900snV> LJIILL;
    public boolean LJIILLIIL;
    public ISendGiftResult LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public final Map<Integer, Disposable> LJIJJLI;
    public int LJIL;
    public int LJJ;
    public String LJJI;
    public boolean LJJIFFI;
    public String LJJII;

    @Override // X.InterfaceC1645360soF
    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1645360soF
    public final C1645340soD LJFF() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1645360soF
    public final boolean LJIIIIZZ() {
        return this.LJJIFFI;
    }

    @Override // X.InterfaceC1645360soF
    public final boolean isDisposed() {
        return this.LJFF;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJI(int r47, boolean r48) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.sendGift.GiftTransaction.LJIJI(int, boolean):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0a09 A[PHI: r4
      0x0a09: PHI (r4v37 java.lang.Long) = (r4v36 java.lang.Long), (r4v39 java.lang.Long) binds: [B:277:0x0853, B:279:0x0863] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0a4c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.bytedance.android.livesdk.gift.model.ISendGiftResult r36, int r37, int r38, long r39, long r41) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.sendGift.GiftTransaction.LJIIJJI(com.bytedance.android.livesdk.gift.model.ISendGiftResult, int, int, long, long):void");
    }

    @Override // X.InterfaceC1645360soF
    public final void finish() {
        LJIILL(C1644920snX.LIZIZ, 0);
    }

    @Override // X.InterfaceC1645360soF
    public final C1644730snE LIZIZ() {
        return new C1644730snE(GiftManagerKt.LJIIIIZZ(this.LIZ.LIZ, null), this.LJIJI, this.LIZJ, this.LJJI);
    }

    @Override // X.InterfaceC1645360soF
    public final ISendGiftResult LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get final result called, final result is ");
        sb.append(this.LJIIZILJ);
        sb.append('.');
        C21223317um.LIZJ(4, "GiftTransaction", StringBuilderCache.release(sb), null);
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1645360soF
    public final List<AbstractC1644900snV> LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get plugin custom result called, current plugin custom results are ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LJIILL, null, null, null, 0, null, AFLambdaS390S0000000_32.get$arr$(148), 31, null));
        C21223317um.LIZJ(4, "GiftTransaction", StringBuilderCache.release(sb), null);
        return this.LJIILL;
    }

    public final void LJIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start Create Transaction, params is ");
        sb.append(this.LIZ);
        C21223317um.LIZJ(4, "GiftTransaction", StringBuilderCache.release(sb), null);
        this.LJIILJJIL = new C790800UtP(((ArrayList) this.LJIIJ).iterator(), 1);
        this.LJIILLIIL = true;
        LJIILJJIL(C1644920snX.LIZIZ, new ALambdaS916S0100000_32(this, 393));
    }

    @Override // X.InterfaceC1645360soF
    public final Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> LIZ() {
        Throwable illegalStateException;
        C1644780snJ c1644780snJ;
        if (this.LJI) {
            AbstractC1644790snK abstractC1644790snK = this.LJII;
            if (!(abstractC1644790snK instanceof C1644780snJ) || (c1644780snJ = (C1644780snJ) abstractC1644790snK) == null || (illegalStateException = c1644780snJ.LIZLLL) == null) {
                illegalStateException = new IllegalStateException(this.LJII.toString());
            }
            Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> observableError = Observable.error(illegalStateException);
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        if (this.LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get observable when transaction disposed, count = ");
            sb.append(this.LJIJI);
            C21223317um.LIZJ(4, "GiftTransaction", StringBuilderCache.release(sb), null);
            Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> observableError2 = Observable.error(new IllegalStateException(this.LJII.toString()));
            Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
            return observableError2;
        }
        return this.LJIIIIZZ;
    }

    public final void LJIJ() {
        C1645340soD c1645340soD = this.LIZ;
        int i = c1645340soD.LJIILL;
        if (i == 1 && c1645340soD.LJIILJJIL != SendGiftStrategy.ONE_SEND_ONE_REQUEST) {
            i = this.LJIJJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start reorder, needSendNum = ");
        sb.append(i);
        sb.append(", needOrderNum = ");
        sb.append(this.LJIJJ);
        C21223317um.LIZLLL("GiftTransaction", StringBuilderCache.release(sb));
        if (1 <= i && i <= this.LJIJJ) {
            this.LJIJJ -= i;
            LJIJI(i, true);
        }
        if (this.LJFF) {
            LJIILL(this.LJII, 0);
        }
    }

    public final long LJIILLIIL() {
        Object objLJFF;
        long buffDiamondCount;
        long diamondCount;
        IGiftBuffInfo iGiftBuffInfoLJIIIIZZ;
        int diamondCount2;
        List<SeriesGift> list = this.LIZ.LJJI;
        Object objLJFF2 = null;
        if (list != null) {
            Iterator<SeriesGift> it = list.iterator();
            long j = 0;
            while (it.hasNext()) {
                IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(it.next().getGiftId(), null);
                if (iGiftLJIIIIZZ != null) {
                    diamondCount2 = iGiftLJIIIIZZ.getDiamondCount();
                } else {
                    diamondCount2 = 0;
                }
                j += diamondCount2;
            }
            if (j != 0) {
                return j;
            }
        }
        int i = this.LIZ.LJIIJ;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
        } else {
            objLJFF = null;
        }
        GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
        if (giftExtraRepo != null && (iGiftBuffInfoLJIIIIZZ = giftExtraRepo.LJIIIIZZ(i, this.LIZ.LIZ)) != null) {
            buffDiamondCount = iGiftBuffInfoLJIIIIZZ.getBuffDiamondCount();
        } else {
            buffDiamondCount = 0;
        }
        ILiteGiftProtocol iLiteGiftProtocol = LIZIZ().LIZ;
        if (iLiteGiftProtocol != null) {
            diamondCount = iLiteGiftProtocol.getDiamondCount();
        } else {
            diamondCount = 0;
        }
        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, GiftExtraRepo.class);
        }
        GiftExtraRepo giftExtraRepo2 = (GiftExtraRepo) objLJFF2;
        if (giftExtraRepo2 != null) {
            C1645340soD c1645340soD = this.LIZ;
            long jLJIILJJIL = giftExtraRepo2.LJIILJJIL(c1645340soD.LIZ, diamondCount, c1645340soD.LJIIL);
            if (jLJIILJJIL > 0) {
                return jLJIILJJIL;
            }
        }
        return diamondCount + buffDiamondCount;
    }

    @Override // X.InterfaceC1645360soF
    public final int LJII(int i) {
        this.LJIJ += i;
        return LJIJI(i, false);
    }

    @Override // X.InterfaceC1645360soF
    public final void LIZJ(InterfaceC1644880snT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJI) {
            listener.LIZIZ(this, this.LJII);
        } else {
            ((ArrayList) this.LJIILIIL).add(listener);
        }
    }

    @Override // X.InterfaceC1645360soF
    public final void LJIIIZ(C1644910snW pluginCustomResult) {
        Intrinsics.checkNotNullParameter(pluginCustomResult, "pluginCustomResult");
        if (this.LJIILJJIL.LIZIZ == 3) {
            C21223317um.LIZJ(4, "GiftTransaction", "Invalid use of addPluginCustomResult, do not use it when timing comes to after transaction finish. ", null);
        } else {
            ((ArrayList) this.LJIILL).add(pluginCustomResult);
        }
    }

    public final void LJIILIIL(AbstractC1644790snK abstractC1644790snK) {
        C21223317um.LIZJ(4, "GiftTransaction", "Start beforeFinish", null);
        this.LJIILJJIL = new C790800UtP(((ArrayList) this.LJIIJJI).iterator(), 2);
        this.LJIILLIIL = true;
        LJIILJJIL(abstractC1644790snK, new ALambdaS916S0100000_32(this, 394));
    }

    public final void LJIILJJIL(AbstractC1644790snK abstractC1644790snK, Function1<? super AbstractC1644790snK, Unit> function1) {
        if (abstractC1644790snK instanceof C1644970snc) {
            return;
        }
        if (abstractC1644790snK instanceof C1644980snd) {
            this.LJFF = false;
            this.LJIILLIIL = false;
            LJIJ();
            this.LJIILJJIL = new C790800UtP(null, 0);
            this.LJII = C1644920snX.LIZIZ;
            return;
        }
        if (abstractC1644790snK instanceof AbstractC1644770snI) {
            if (this.LJIILJJIL.LIZIZ == 1) {
                this.LJIILLIIL = false;
                LJIJ();
                LJIILL(abstractC1644790snK, 0);
                return;
            }
            LJIIZILJ(abstractC1644790snK, function1);
            return;
        }
        if (abstractC1644790snK instanceof C1644920snX) {
            LJIIZILJ(abstractC1644790snK, function1);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void LJIILL(AbstractC1644790snK abstractC1644790snK, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish with reason: ");
        sb.append(abstractC1644790snK);
        sb.append(", sendCount = ");
        sb.append(this.LJIJI);
        sb.append(", needOrderNum = ");
        sb.append(this.LJIJJ);
        sb.append(", requireSendCount = ");
        sb.append(this.LJIJ);
        C21223317um.LIZJ(4, "GiftTransaction", StringBuilderCache.release(sb), null);
        if (this.LJI) {
            return;
        }
        this.LJFF = true;
        if (this.LJII instanceof C1644920snX) {
            this.LJII = abstractC1644790snK;
        }
        if (abstractC1644790snK instanceof AbstractC1644770snI) {
            C1645650soi.LJJJ(((AbstractC1644770snI) abstractC1644790snK).LIZJ, i, this.LIZ.LIZ);
        }
        if (abstractC1644790snK instanceof C1644950sna) {
            LJIILIIL(abstractC1644790snK);
        } else {
            if ((!((HashMap) this.LJIJJLI).isEmpty()) || this.LJIILLIIL) {
                return;
            }
            LJIILIIL(abstractC1644790snK);
        }
    }

    public final void LJIIZILJ(AbstractC1644790snK abstractC1644790snK, Function1<? super AbstractC1644790snK, Unit> function1) {
        C790800UtP c790800UtP = this.LJIILJJIL;
        Iterator<InterfaceC1644740snF> it = c790800UtP.LIZ;
        if (it != null && c790800UtP.LIZIZ != 0) {
            if (it.hasNext()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ChangeTask currentPipeline is ");
                sb.append(this.LJIILJJIL.LIZIZ);
                C21223317um.LIZJ(4, "GiftTransaction", StringBuilderCache.release(sb), null);
                int i = this.LJIILJJIL.LIZIZ;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            this.LJIILJJIL = new C790800UtP(null, 0);
                        } else {
                            it.next().LIZJ(this, this.LJIIZILJ, this.LJIILIIL, AFLambdaS390S0000000_32.get$arr$(149));
                        }
                    } else {
                        abstractC1644790snK = it.next().LIZ(this, abstractC1644790snK, this.LJIILIIL, new ALambdaS505S0200000_32(this, (GiftTransaction) function1, (Function1<? super AbstractC1644790snK, Unit>) 118));
                    }
                } else {
                    abstractC1644790snK = it.next().LIZIZ(this, this.LJIILIIL, new ALambdaS505S0200000_32(this, (GiftTransaction) function1, (Function1<? super AbstractC1644790snK, Unit>) 117));
                }
                LJIILJJIL(abstractC1644790snK, function1);
                return;
            }
            this.LJIILJJIL = new C790800UtP(null, 0);
            function1.invoke(abstractC1644790snK);
            return;
        }
        C21223317um.LIZJ(4, "GiftTransaction", "next plugin when pipeline idle", null);
    }

    public GiftTransaction(C1645340soD giftParams, IRoom room, DataCenter dataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(giftParams, "giftParams");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = giftParams;
        this.LIZIZ = room;
        this.LIZJ = dataCenter;
        this.LIZLLL = z;
        this.LJ = new C1644890snU(new ALambdaS863S0100000_32(this, 168));
        this.LJII = C1644920snX.LIZIZ;
        PublishSubject<ExtraResponse<ISendGiftResult, ? extends Extra>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIIIZZ = publishSubjectCreate;
        PublishSubject<ExtraResponse<IPropConsumeResult, Extra>> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIIIZ = publishSubjectCreate2;
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJIILIIL = new ArrayList();
        this.LJIILJJIL = new C790800UtP(null, 0);
        this.LJIILL = new ArrayList();
        this.LJIJJLI = new HashMap();
        this.LJJI = "";
    }

    public final void LJIIJ(int i, int i2, String str, Throwable th) throws JSONException {
        String str2;
        Object objLJFF;
        Object objLJFF2;
        Object objLJFF3;
        Exception exc;
        AbstractC1644790snK c1644840snP;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", i);
        jSONObject.put("requestIndex", i2);
        jSONObject.put("throwable", th.getMessage());
        if (str == null) {
            str2 = "0";
        } else {
            str2 = str;
        }
        C1642800sk7.LJJIJIL(str2, jSONObject);
        if (str != null && str.length() != 0) {
            C1640280sg3.LJFF(str);
        }
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, DialogAfterSendService.class);
        } else {
            objLJFF = null;
        }
        DialogAfterSendService dialogAfterSendService = (DialogAfterSendService) objLJFF;
        if (dialogAfterSendService != null) {
            dialogAfterSendService.LIZ();
        }
        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, FePageAfterSendService.class);
        } else {
            objLJFF2 = null;
        }
        FePageAfterSendService fePageAfterSendService = (FePageAfterSendService) objLJFF2;
        if (fePageAfterSendService != null) {
            fePageAfterSendService.LIZIZ();
            fePageAfterSendService.LIZ();
        }
        if ((th instanceof Exception) && (exc = (Exception) th) != null) {
            Intrinsics.checkNotNullParameter(this, "info");
            long j = this.LIZ.LIZ;
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null) {
                HashSet hashSet = new HashSet(1);
                hashSet.add(Long.valueOf(j));
                Iterator<InterfaceC1644990sne> it = giftContextLIZIZ.ql1().getValue().iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(new C20896016j5(hashSet, 0L, false, exc, null));
                }
            }
            C1645340soD c1645340soD = this.LIZ;
            if (c1645340soD.LJIILLIIL) {
                C1640740sgn c1640740sgn = C1640740sgn.LIZ;
                long j2 = c1645340soD.LIZ;
                long jLIZLLL = c1645340soD.LIZLLL();
                JSONObject jSONObject2 = new JSONObject();
                C1640740sgn.LJIJJ(jSONObject2, "room_id", Long.valueOf(jLIZLLL));
                C1640740sgn.LJIJJ(jSONObject2, "prop_id", Long.valueOf(j2));
                C1640740sgn.LJIJJ(jSONObject2, "error_code", Integer.valueOf(C21236917wy.LIZ(exc)));
                String message = exc.getMessage();
                if (message == null) {
                    message = "";
                }
                C1640740sgn.LJIJJ(jSONObject2, "error_msg", message);
                c1640740sgn.LJIILLIIL("ttlive_prop_send_status", jSONObject2);
            } else {
                C1640740sgn.LIZ.LJIIJJI(c1645340soD.LIZ, c1645340soD.LIZLLL(), exc, this.LIZ.LJFF());
            }
            Disposable disposable = (Disposable) ((HashMap) this.LJIJJLI).remove(Integer.valueOf(i2));
            if (disposable != null) {
                disposable.dispose();
            }
            InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
            if (interfaceC1641350shmLIZJ != null && interfaceC1641350shmLIZJ.getContext() != null) {
                if (exc instanceof ApiServerException) {
                    ApiException apiException = (ApiException) exc;
                    if (apiException.getErrorCode() == 40001) {
                        c1644840snP = new C1644870snS((ApiException) exc, i);
                    } else if (apiException.getErrorCode() != 4006080 && apiException.getErrorCode() != 4006081 && apiException.getErrorCode() != 4006082) {
                        if (apiException.getErrorCode() == 4006085) {
                            final ApiException apiException2 = (ApiException) exc;
                            c1644840snP = new C1644780snJ(apiException2) { // from class: X.0snR
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(apiException2, true, 104);
                                    Intrinsics.checkNotNullParameter(apiException2, "originException");
                                }
                            };
                        } else {
                            c1644840snP = new C1644780snJ((ApiException) exc, false, 302);
                        }
                    } else {
                        final ApiException apiException3 = (ApiException) exc;
                        c1644840snP = new C1644780snJ(apiException3) { // from class: X.0snQ
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(apiException3, false, 103);
                                Intrinsics.checkNotNullParameter(apiException3, "originException");
                            }
                        };
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("gift exception");
                    sb.append(exc.getStackTrace());
                    C21223317um.LIZJ(4, "giftException", StringBuilderCache.release(sb), null);
                    if (!this.LIZ.LJIILLIIL && ((Boolean) C1646420spx.LIZLLL.getValue(null, C1646420spx.LIZ[2])).booleanValue() && (exc instanceof IOException)) {
                        c1644840snP = C1644940snZ.LIZLLL;
                    } else {
                        if (this.LIZ.LJIILLIIL) {
                            objLJFF3 = null;
                            if (((Boolean) C1646420spx.LJ.getValue(null, C1646420spx.LIZ[3])).booleanValue() && (exc instanceof IOException)) {
                                c1644840snP = C1644940snZ.LIZLLL;
                            }
                        } else {
                            objLJFF3 = null;
                        }
                        C21198317qk.LIZ(R.string.__res_0x7f11af09, 0);
                        c1644840snP = new C1644840snP(303, "other failure");
                    }
                }
                objLJFF3 = null;
            } else {
                objLJFF3 = null;
                c1644840snP = new C1644840snP(301, "context null");
            }
            LJIILL(c1644840snP, C21236917wy.LIZ(exc));
            if (C1646420spx.LJI()) {
                LJIJ();
            }
        } else {
            objLJFF3 = null;
            Disposable disposable2 = (Disposable) ((HashMap) this.LJIJJLI).remove(Integer.valueOf(i2));
            if (disposable2 != null) {
                disposable2.dispose();
            }
            LJIILL(new C1644840snP(304, "unknown reason"), -1);
            if (C1646420spx.LJI()) {
                LJIJ();
            }
        }
        long jLIZIZ = C946800adX.LIZIZ();
        GiftScope giftScopeLIZIZ3 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ3 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF3 = ScopeManager.LJFF(giftScopeLIZIZ3, C1641850sia.class);
        }
        C1641850sia c1641850sia = (C1641850sia) objLJFF3;
        if (c1641850sia != null) {
            c1641850sia.d = jLIZIZ;
        }
    }
}
