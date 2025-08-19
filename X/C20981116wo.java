package X;

import Y.AConsumerS129S0100000_42;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS133S0000000_42;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.livesdk.link.model.BattleNotifyMessageType;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleAutoMatchMessage;
import com.bytedance.android.livesdk.link.model.IBattleLargeMatchBizExtra;
import com.bytedance.android.livesdk.link.model.IBattleLargeMatchUser;
import com.bytedance.android.livesdk.link.model.IBattleMultiMatchMessage;
import com.bytedance.android.livesdk.link.model.IBattleNotifyPointMessage;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModelMsg;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerSwitchSceneContent;
import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfo;
import com.bytedance.android.livesdk.link.model.IRecommendAutoMatchInfoConfig;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleAutoMatchMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMultiMatchMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IBattleNotifyPointMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;

/* renamed from: X.16wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20981116wo {
    public final C20881916go LIZ;
    public final InterfaceC1487320ohL LIZIZ;
    public final InterfaceC20901816k1 LIZJ;
    public final InterfaceC1641590siA LIZLLL;
    public final InterfaceC20897816jN LJ;
    public final IRoom LJFF;
    public final CompositeDisposable LJI;
    public Disposable LJII;
    public Disposable LJIIIIZZ;
    public Disposable LJIIIZ;
    public final ArrayList<InterfaceC20983116x8> LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public boolean LJIILIIL;

    public final boolean LJIIJ() {
        return LJI().LIZ;
    }

    public final AbstractC20964916uC LJI() {
        return this.LIZ.cl1().getValue();
    }

    public final C20939416q5 LJII() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLLIILLL();
        }
        return null;
    }

    public final C20964516u8 LJIIIIZZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.N0();
        }
        return null;
    }

    public final String LJFF() {
        String value = this.LIZ.al1().getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final void LIZLLL() {
        if (!(LJI() instanceof C20965316uG)) {
            return;
        }
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        LJIILJJIL(new C20871516f8());
        Iterator<InterfaceC20983116x8> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            it.next().Q1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004d A[PHI: r1 r2
      0x004d: PHI (r1v10 X.16ke) = (r1v9 X.16ke), (r1v11 X.16ke) binds: [B:27:0x004b, B:21:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r2v14 java.lang.String) = (r2v10 java.lang.String), (r2v15 java.lang.String) binds: [B:27:0x004b, B:21:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072 A[PHI: r2
      0x0072: PHI (r2v12 java.lang.String) = (r2v10 java.lang.String), (r2v14 java.lang.String) binds: [B:27:0x004b, B:29:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.util.List<X.C779550UbG>, java.lang.Boolean> LJIIIZ() {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20981116wo.LJIIIZ():kotlin.Pair");
    }

    public final void LIZIZ(Disposable disposable) {
        this.LJI.add(disposable);
    }

    public static void LJIIJJI(IBattleNotifyPointMessage iBattleNotifyPointMessage) {
        boolean z;
        boolean z2 = true;
        if (iBattleNotifyPointMessage.getType() == BattleNotifyMessageType.LargeMatchStart.ordinal()) {
            z = true;
        } else {
            z = false;
        }
        String battleAttachedInfoStr = iBattleNotifyPointMessage.getBattleAttachedInfoStr();
        if (iBattleNotifyPointMessage.getType() != BattleNotifyMessageType.LargeMatchEnd.ordinal()) {
            z2 = false;
        }
        LJIIL(battleAttachedInfoStr, z, z2);
    }

    public final void LJIILJJIL(AbstractC20964916uC value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(LJI(), value)) {
            return;
        }
        if (!value.LIZ) {
            this.LJIIJJI = 0L;
        }
        if (!value.LIZJ) {
            this.LJIIL = 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchStatus change from ");
        sb.append(LJI());
        sb.append(" to ");
        sb.append(value);
        sb.append(' ');
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
        C21223317um.LJ("ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
        C20881916go c20881916go = this.LIZ;
        ((InterfaceC1162304Zu) c20881916go.d.LIZ(c20881916go, C20881916go.j[2])).setValue(LJI());
        this.LIZ.cl1().setValue(value);
    }

    public final void LIZ(Throwable th) {
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Observable observableLJ;
        Disposable disposableSubscribe;
        LJIILJJIL(new C20871516f8());
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIIIIZZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            int errorCode = apiServerException.getErrorCode();
            if (errorCode == 31012) {
                InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
                if (interfaceC20901816k1 != null && (interfaceC20981816wvLLZ = interfaceC20901816k1.LLZ()) != null && (observableLJ = interfaceC20981816wvLLZ.LJ()) != null) {
                    Scheduler schedulerIo = Schedulers.io();
                    Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                    Observable observableSubscribeOn = observableLJ.subscribeOn(schedulerIo);
                    if (observableSubscribeOn != null) {
                        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                        Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                        if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(166), 655), new AConsumerS129S0100000_42((Object) new AObjectS133S0000000_42(6), 110))) != null) {
                            LIZIZ(disposableSubscribe);
                        }
                    }
                }
            } else if (errorCode == 4004045) {
                C21198317qk.LIZIZ(apiServerException.getPrompt(), 0);
            } else {
                String prompt = apiServerException.getPrompt();
                if (prompt != null && prompt.length() > 0) {
                    C21198317qk.LIZIZ(apiServerException.getPrompt(), 0);
                }
            }
        } else if (th instanceof IllegalArgumentException) {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11a250, new Object[0]), 0);
        }
        Iterator<InterfaceC20983116x8> it = this.LJIIJ.iterator();
        while (it.hasNext()) {
            it.next().Rc(false);
        }
        LJIILL(this, 2, "matchError");
    }

    public final void LJIILIIL(InterfaceC1638720sdX interfaceC1638720sdX) {
        IBattleNotifyPointMessage iBattleNotifyPointMessage;
        IBattleLargeMatchBizExtra iBattleLargeMatchBizExtraLIZ;
        List<IBattleLargeMatchUser> inviteUsers;
        String string;
        String string2;
        Long userID;
        Long roomID;
        Long userID2;
        C20964516u8 c20964516u8LJIIIIZZ;
        Object objCreateFailure;
        IBattleAttachedInfo iBattleAttachedInfoLJ;
        ILinkerSwitchSceneContent switchSceneContent;
        ISwitchSceneData switchSceneData;
        if (interfaceC1638720sdX instanceof ILinkerMessageBridge) {
            ILinkerMessage iLinkerMessage = (ILinkerMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkerMessage.class);
            if (((int) C20872616fJ.LIZJ(iLinkerMessage)) == 31 && (switchSceneContent = iLinkerMessage.getSwitchSceneContent()) != null && (switchSceneData = switchSceneContent.getSwitchSceneData()) != null && switchSceneData.getToScene() == 1) {
                LJIILL(this, 0, "switch_to_pk");
                return;
            }
            return;
        }
        String str = "";
        Object obj = null;
        if (interfaceC1638720sdX instanceof IBattleAutoMatchMessageBridge) {
            ILinkAutoMatchModelMsg data = ((IBattleAutoMatchMessage) ((FlexModel) interfaceC1638720sdX).castTo(IBattleAutoMatchMessage.class)).getData();
            if (data == null || !LJI().LIZ || !C20964416u7.LIZLLL((int) data.getMatchType()) || C20954616sX.LIZ || data.getRivalRoom() == null) {
                return;
            }
            Disposable disposable = this.LJII;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.LJIIIIZZ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on matchsuccess");
            sb.append(data);
            C21223317um.LIZJ(4, "ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
            if (data.getRivalUserId() == null) {
                return;
            }
            String rivalUserId = data.getRivalUserId();
            if (rivalUserId != null) {
                str = rivalUserId;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            Iterator<InterfaceC20983116x8> it = this.LJIIJ.iterator();
            while (it.hasNext()) {
                it.next().C0(data, (int) data.getMatchType(), arrayList);
            }
            if (data.getBattleAttachedInfo().length() == 0) {
                iBattleAttachedInfoLJ = C20948816rb.LJ(IBattleAttachedInfo.Companion, LJFF());
            } else {
                try {
                    String battleAttachedInfo = data.getBattleAttachedInfo();
                    if (battleAttachedInfo != null) {
                        objCreateFailure = (IBattleAttachedInfo) Json.getGson().fromJson(battleAttachedInfo, TypesJVMKt.getJavaType(Reflection.typeOf(IBattleAttachedInfo.class)));
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mo.iba", "gbat1att1i", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                iBattleAttachedInfoLJ = (IBattleAttachedInfo) obj;
                if (iBattleAttachedInfoLJ == null) {
                    iBattleAttachedInfoLJ = (IBattleAttachedInfo) ((FlexModel) C21248617yr.LIZLLL(IBattleAttachedInfo.class));
                }
            }
            C20964516u8 c20964516u8LJIIIIZZ2 = LJIIIIZZ();
            if (c20964516u8LJIIIIZZ2 == null) {
                return;
            }
            C20964516u8.LJFF(c20964516u8LJIIIIZZ2, (int) data.getMatchType(), "inviter", false, true, false, iBattleAttachedInfoLJ, 16);
            return;
        }
        if (interfaceC1638720sdX instanceof IBattleMultiMatchMessageBridge) {
            IBattleMultiMatchMessage iBattleMultiMatchMessage = (IBattleMultiMatchMessage) ((FlexModel) interfaceC1638720sdX).castTo(IBattleMultiMatchMessage.class);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receive ");
            sb2.append(C0PH7.LIZ(iBattleMultiMatchMessage));
            sb2.append(", current=");
            sb2.append(LJI());
            C21223317um.LJ("ttlive_anchor_link_match", StringBuilderCache.release(sb2), null);
            if (C20954616sX.LIZ) {
                return;
            }
            if (iBattleMultiMatchMessage.getMatchStatus() == 0) {
                if (C20964416u7.LJI((int) iBattleMultiMatchMessage.getMatchType())) {
                    C21198317qk.LIZ(R.string.__res_0x7f11a76b, 0);
                } else if (((int) iBattleMultiMatchMessage.getMatchType()) != 11) {
                    C21198317qk.LIZ(R.string.__res_0x7f11a749, 0);
                }
                IRecommendAutoMatchInfo iRecommendAutoMatchInfo = (IRecommendAutoMatchInfo) ((FlexModel) C21248617yr.LIZLLL(IRecommendAutoMatchInfo.class));
                iRecommendAutoMatchInfo.setWaitSec(iBattleMultiMatchMessage.getExpectTime());
                iRecommendAutoMatchInfo.setDefaultWaitLimit(iBattleMultiMatchMessage.getDefaultWaitLimit());
                IRecommendAutoMatchInfoConfig iRecommendAutoMatchInfoConfig = (IRecommendAutoMatchInfoConfig) ((FlexModel) C21248617yr.LIZLLL(IRecommendAutoMatchInfoConfig.class));
                iRecommendAutoMatchInfoConfig.setInviteLimitSec(iBattleMultiMatchMessage.getInviteLimitSec());
                iRecommendAutoMatchInfo.setConfig(iRecommendAutoMatchInfoConfig);
                this.LIZ.el1().setValue(iRecommendAutoMatchInfo);
                final int matchType = (int) iBattleMultiMatchMessage.getMatchType();
                LJIILJJIL(new AbstractC20964916uC(matchType) { // from class: X.16uF
                    @Override // X.AbstractC20964916uC
                    public final String LIZ() {
                        return "PassiveMatching";
                    }
                });
                this.LJIIJJI = System.currentTimeMillis();
                Iterator<InterfaceC20983116x8> it2 = this.LJIIJ.iterator();
                while (it2.hasNext()) {
                    it2.next().H3(iBattleMultiMatchMessage);
                }
                long waitSec = iRecommendAutoMatchInfo.getWaitSec() + iRecommendAutoMatchInfo.getDefaultWaitLimit();
                Disposable disposable3 = this.LJIIIZ;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
                Scheduler schedulerComputation = Schedulers.computation();
                Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                Observable<Long> observableTimer = Observable.timer((waitSec + 1) * 1000, TimeUnit.MILLISECONDS, schedulerComputation);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                this.LJIIIZ = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, iBattleMultiMatchMessage, 55), 651));
                return;
            }
            Disposable disposable4 = this.LJIIIZ;
            if (disposable4 != null) {
                disposable4.dispose();
            }
            AbstractC20964916uC abstractC20964916uCLJI = LJI();
            abstractC20964916uCLJI.getClass();
            if (abstractC20964916uCLJI instanceof C20871516f8) {
                return;
            }
            this.LIZ.el1().setValue(null);
            if (iBattleMultiMatchMessage.getMatchStatus() == 1) {
                if (C20964416u7.LJI((int) iBattleMultiMatchMessage.getMatchType())) {
                    C21198317qk.LIZ(R.string.__res_0x7f11a76a, 0);
                } else {
                    C21198317qk.LIZ(R.string.__res_0x7f11a745, 0);
                }
            } else if (iBattleMultiMatchMessage.getMatchStatus() == 3) {
                C21198317qk.LIZ(R.string.__res_0x7f11aae4, 1);
                C20964516u8 c20964516u8LJIIIIZZ3 = LJIIIIZZ();
                if (c20964516u8LJIIIIZZ3 != null) {
                    c20964516u8LJIIIIZZ3.LJI(LJI().LIZIZ, LJI().LIZJ);
                }
                C20964516u8 c20964516u8LJIIIIZZ4 = LJIIIIZZ();
                if (c20964516u8LJIIIIZZ4 != null) {
                    c20964516u8LJIIIIZZ4.LJII(LJI().LIZIZ, AutoMatchSource.NoneOfMyBusiness);
                }
            }
            if (iBattleMultiMatchMessage.getMatchStatus() == 2 && (c20964516u8LJIIIIZZ = LJIIIIZZ()) != null) {
                C20964516u8.LJFF(c20964516u8LJIIIIZZ, (int) iBattleMultiMatchMessage.getMatchType(), "inviter", true, true, false, null, 16);
            }
            AbstractC20964916uC abstractC20964916uCLJI2 = LJI();
            if (abstractC20964916uCLJI2.LIZ && !abstractC20964916uCLJI2.LIZLLL) {
                LJIILL(this, 1, "othersCancelMatch");
            } else {
                LJIILJJIL(new C20871516f8());
            }
            Iterator<InterfaceC20983116x8> it3 = this.LJIIJ.iterator();
            while (it3.hasNext()) {
                it3.next().F6(iBattleMultiMatchMessage);
            }
            return;
        }
        if (!(interfaceC1638720sdX instanceof IBattleNotifyPointMessageBridge) || C20954616sX.LIZ || (iBattleNotifyPointMessage = (IBattleNotifyPointMessage) ((FlexModel) interfaceC1638720sdX).castToOrNull(IBattleNotifyPointMessage.class)) == null || (iBattleLargeMatchBizExtraLIZ = C0PMP.LIZ(iBattleNotifyPointMessage)) == null || !CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{4, 6, 9, 10, 11}).contains(Integer.valueOf((int) iBattleLargeMatchBizExtraLIZ.getMatchType()))) {
            return;
        }
        long type = iBattleNotifyPointMessage.getType();
        if (type == BattleNotifyMessageType.LargeMatchStart.ordinal()) {
            this.LJIILIIL = true;
            LJIIJJI(iBattleNotifyPointMessage);
            IBattleLargeMatchBizExtra iBattleLargeMatchBizExtraLIZ2 = C0PMP.LIZ(iBattleNotifyPointMessage);
            if (iBattleLargeMatchBizExtraLIZ2 == null || (inviteUsers = iBattleLargeMatchBizExtraLIZ2.getInviteUsers()) == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : inviteUsers) {
                IBattleLargeMatchUser iBattleLargeMatchUser = (IBattleLargeMatchUser) obj2;
                if (iBattleLargeMatchUser != null && iBattleLargeMatchUser.getUserID() != null && iBattleLargeMatchUser.getRoomID() != null && ((userID2 = iBattleLargeMatchUser.getUserID()) == null || userID2.longValue() != 0)) {
                    Long roomID2 = iBattleLargeMatchUser.getRoomID();
                    if (roomID2 == null || roomID2.longValue() != 0) {
                        arrayList2.add(obj2);
                    }
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                IBattleLargeMatchUser iBattleLargeMatchUser2 = (IBattleLargeMatchUser) it4.next();
                C1148580fsz c1148580fsz = new C1148580fsz();
                C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
                c1148680ft9.LIZ("invite_type", "anchor");
                c1148680ft9.LIZ("source", "pk_banner");
                c1148680ft9.LIZ("connection_type", "random_link");
                c1148680ft9.LIZ("anchor_connection_type", "invite");
                c1148680ft9.LIZ("if_strategy_invite", ProfileManager.VERSION);
                c1148680ft9.LIZ("invited_mode", "routine_pk");
                c1148680ft9.LIZ("is_oncemore", "0");
                c1148680ft9.LIZ("anchor_connect_status", "0");
                c1148680ft9.LIZ("audience_connect_cnt", String.valueOf(C20905316ka.LIZIZ()));
                c1148680ft9.LIZ("is_random_match", ProfileManager.VERSION);
                c1148680ft9.LIZ("is_random_link_match", "0");
                if (iBattleLargeMatchUser2 == null || (roomID = iBattleLargeMatchUser2.getRoomID()) == null || (string = roomID.toString()) == null) {
                    string = "";
                }
                c1148680ft9.LIZ("invitee_room_id", string);
                c1148680ft9.LIZ("list_num", "0");
                if (iBattleLargeMatchUser2 == null || (userID = iBattleLargeMatchUser2.getUserID()) == null || (string2 = userID.toString()) == null) {
                    string2 = "";
                }
                c1148680ft9.LIZ("invitee_id", string2);
                c1148680ft9.LIZ("invitee_list", "strategy_invite");
                c1148680ft9.LIZ("invitee_room_status", "live");
                c1148680ft9.LIZ("invitee_connect_cnt", "0");
                C20948816rb.LJI(c1148680ft9, C20948816rb.LJ(IBattleAttachedInfo.Companion, iBattleNotifyPointMessage.getBattleAttachedInfoStr()));
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
            return;
        }
        if (type != BattleNotifyMessageType.LargeMatchEnd.ordinal()) {
            return;
        }
        LJIIJJI(iBattleNotifyPointMessage);
    }

    public final void LIZJ(long j, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeMaxWaitingTime to ");
        sb.append(j);
        sb.append(", reason=");
        sb.append(reason);
        C21223317um.LIZJ(4, "ttlive_anchor_link_match", StringBuilderCache.release(sb), null);
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer((j + 1) * 1000, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LJIIIIZZ = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 343), 656));
    }

    public static void LJIIL(String str, boolean z, boolean z2) {
        String str2;
        String str3;
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("match_type", "single_link");
        c1148680ft9.LIZ("room_status", "live");
        if (z) {
            str2 = "strategy_invite";
        } else {
            str2 = "in_poll";
        }
        c1148680ft9.LIZ("strategy_type", str2);
        if (z2) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c1148680ft9.LIZ("if_faild_to_switch", str3);
        C20948816rb.LJI(c1148680ft9, C20948816rb.LJ(IBattleAttachedInfo.Companion, str));
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_match_strategy_result", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILL(X.C20981116wo r10, int r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20981116wo.LJIILL(X.16wo, int, java.lang.String):void");
    }

    public C20981116wo(C20881916go matchContext, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20897816jN interfaceC20897816jN) {
        IRoomBase iRoomBaseSF0;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(matchContext, "matchContext");
        this.LIZ = matchContext;
        this.LIZIZ = interfaceC1487320ohL;
        this.LIZJ = interfaceC20901816k1;
        this.LIZLLL = interfaceC1641590siA;
        this.LJ = interfaceC20897816jN;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        this.LJFF = (IRoom) iRoomBaseSF0;
        this.LJI = new CompositeDisposable();
        this.LJIIJ = new ArrayList<>();
    }

    public final void LJ(long j, final int i, final boolean z, final int i2, final boolean z2, final InterfaceC20984416xL interfaceC20984416xL, final Function1<? super C20954716sY, Unit> function1) throws JSONException {
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkO;
        boolean z3 = LJI().LIZJ;
        boolean z4 = LJI().LIZJ;
        Pair<List<C779550UbG>, Boolean> pairLJIIIZ = LJIIIZ();
        boolean zBooleanValue = pairLJIIIZ.getSecond().booleanValue();
        List<C779550UbG> first = pairLJIIIZ.getFirst();
        if (C20964416u7.LIZLLL(i)) {
            zBooleanValue = true;
        }
        if (!zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("params is invalid mode=");
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZJ;
            if (interfaceC20901816k1 != null && (interfaceC20887716hkO = interfaceC20901816k1.O()) != null) {
                iLIZJ = interfaceC20887716hkO.LIZJ();
            } else {
                iLIZJ = 0;
            }
            sb.append(iLIZJ);
            sb.append(" participantInfoStr=");
            sb.append(first);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("autoMatch failed: ");
            sb2.append(illegalArgumentException);
            C21223317um.LIZJ(4, "ttlive_anchor_link_match", StringBuilderCache.release(sb2), null);
            C20939416q5 c20939416q5LJII = LJII();
            if (c20939416q5LJII != null) {
                c20939416q5LJII.LJIILJJIL(i, illegalArgumentException);
            }
            LIZ(illegalArgumentException);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("autoMatch matchType:");
        sb3.append(i);
        sb3.append(" isFirst:");
        sb3.append(z);
        sb3.append(" isFlash=");
        sb3.append(z3);
        sb3.append(" speedUpLevel=");
        sb3.append(z4 ? 1 : 0);
        sb3.append(" participants:");
        sb3.append(first);
        C21223317um.LIZLLL("ttlive_anchor_link_match", StringBuilderCache.release(sb3));
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZJ;
        if (interfaceC20901816k12 != null && (interfaceC20981816wvLLZ = interfaceC20901816k12.LLZ()) != null) {
            Observable<ExtraResponse<ILinkAutoMatchModel, C0AU1>> observableLJJIJIIJIL = interfaceC20981816wvLLZ.LJJIJIIJIL(j, z ? 1 : 0, i, 2, z3, "", z4 ? 1 : 0, first, i2, LJFF(), "", "");
            if (observableLJJIJIIJIL != null) {
                Scheduler schedulerIo = Schedulers.io();
                Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                Observable<ExtraResponse<ILinkAutoMatchModel, C0AU1>> observableSubscribeOn = observableLJJIJIIJIL.subscribeOn(schedulerIo);
                if (observableSubscribeOn != null) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    Observable<ExtraResponse<ILinkAutoMatchModel, C0AU1>> observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                    if (observableObserveOn != null) {
                        final int i3 = z4 ? 1 : 0;
                        AConsumerS130S0100000_43 aConsumerS130S0100000_43 = new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.16ws
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:105:0x02d1  */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x00fc  */
                            /* JADX WARN: Removed duplicated region for block: B:33:0x0135  */
                            /* JADX WARN: Removed duplicated region for block: B:41:0x015a  */
                            /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Long] */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object invoke(java.lang.Object r29) {
                                /*
                                    Method dump skipped, instructions count: 743
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C20981516ws.invoke(java.lang.Object):java.lang.Object");
                            }
                        }, 652);
                        final int i4 = z4 ? 1 : 0;
                        Disposable disposableSubscribe = observableObserveOn.subscribe(aConsumerS130S0100000_43, new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.16ww
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) throws JSONException {
                                int i5;
                                C20899316jc c20899316jcA0;
                                C20939416q5 c20939416q5LJII2;
                                boolean z5 = z;
                                C20981116wo c20981116wo = this;
                                int i6 = i;
                                int i7 = i4;
                                Function1 function12 = function1;
                                Throwable th = (Throwable) obj;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("autoMatch failed: ");
                                sb4.append(th);
                                C21223317um.LIZJ(4, "ttlive_anchor_link_match", StringBuilderCache.release(sb4), null);
                                if (z5 && (c20939416q5LJII2 = c20981116wo.LJII()) != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("match_type", Integer.valueOf(i6));
                                    c20939416q5LJII2.LJFF(linkedHashMap);
                                    c20939416q5LJII2.LJIILIIL("start_multi_random_match", linkedHashMap);
                                }
                                InterfaceC20901816k1 interfaceC20901816k13 = c20981116wo.LIZJ;
                                if (interfaceC20901816k13 != null && (c20899316jcA0 = interfaceC20901816k13.a0()) != null) {
                                    i5 = i6;
                                    c20899316jcA0.LIZJ("linkmic/battle/auto_match/", new C20899416jd(i6, 0, 0, 0, null, !z5 ? 1 : 0, i7, null, null, null, null, 3998), th, 0L);
                                } else {
                                    i5 = i6;
                                }
                                C20939416q5 c20939416q5LJII3 = c20981116wo.LJII();
                                if (c20939416q5LJII3 != null) {
                                    c20939416q5LJII3.LJIILJJIL(i5, th);
                                }
                                Intrinsics.checkNotNull(th);
                                c20981116wo.LIZ(th);
                                if (function12 != null) {
                                    function12.invoke(null);
                                }
                                return Unit.INSTANCE;
                            }
                        }, 654));
                        if (disposableSubscribe != null) {
                            LIZIZ(disposableSubscribe);
                        }
                    }
                }
            }
        }
    }
}
