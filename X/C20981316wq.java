package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.aio.impl.AutoMatchService;
import com.bytedance.android.live.revlink.impl.pk.service.RingDrawable;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchDataContext;
import com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.ILinkAutoMatchModel;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20981316wq implements InterfaceC20983216x9 {
    public final /* synthetic */ PkAutoMatchDataContext a;

    @Override // X.InterfaceC20983216x9
    public final void v5() {
    }

    @Override // X.InterfaceC20983216x9
    public final void k7() {
        InterfaceC20887716hk interfaceC20887716hkFl1 = this.a.fl1();
        if (interfaceC20887716hkFl1 != null) {
            interfaceC20887716hkFl1.Dc();
        }
    }

    public C20981316wq(PkAutoMatchDataContext pkAutoMatchDataContext) {
        this.a = pkAutoMatchDataContext;
    }

    @Override // X.InterfaceC20983216x9
    public final void Y8(ILinkerMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(message);
        boolean z = false;
        if (iBattleLinkerInviteMessageExtraLIZ != null && ((int) iBattleLinkerInviteMessageExtraLIZ.getInviteType()) == 13) {
            z = true;
        }
        Integer numValueOf = null;
        if (z) {
            PkAutoMatchDataContext pkAutoMatchDataContext = this.a;
            IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ2 = C20887516hi.LIZ(message);
            if (iBattleLinkerInviteMessageExtraLIZ2 != null) {
                numValueOf = Integer.valueOf((int) iBattleLinkerInviteMessageExtraLIZ2.getInviteType());
            }
            pkAutoMatchDataContext.nl1("inviter", numValueOf, C20948816rb.LIZ(message));
            return;
        }
        PkAutoMatchDataContext pkAutoMatchDataContext2 = this.a;
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ3 = C20887516hi.LIZ(message);
        if (iBattleLinkerInviteMessageExtraLIZ3 != null) {
            numValueOf = Integer.valueOf((int) iBattleLinkerInviteMessageExtraLIZ3.getInviteType());
        }
        pkAutoMatchDataContext2.nl1("invitee", numValueOf, C20948816rb.LIZ(message));
    }

    @Override // X.InterfaceC20983216x9
    public final void D8(AutoMatchSource source) {
        C20903816kL c20903816kLN;
        C20926216nx c20926216nxLLLIILIL;
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC20887716hk interfaceC20887716hkFl1 = this.a.fl1();
        if (interfaceC20887716hkFl1 != null) {
            interfaceC20887716hkFl1.Fc(String.valueOf(R.string.__res_0x7f119cc0));
        }
        PkAutoMatchDataContext pkAutoMatchDataContext = this.a;
        pkAutoMatchDataContext.getClass();
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new AutoMatchSource[]{AutoMatchSource.ReceiveReplyWhenMatching, AutoMatchSource.ReceiveMultiInviteWhenMatching, AutoMatchSource.ReceiveDoubleInviteWhenMatching, AutoMatchSource.ReceivePrecisionMatchMsg}).contains(source)) {
            pkAutoMatchDataContext.kl1(source);
        }
        this.a.dl1().LIZ(Boolean.TRUE);
        PkAutoMatchDataContext pkAutoMatchDataContext2 = this.a;
        C20926216nx c20926216nxLLLIILIL2 = null;
        pkAutoMatchDataContext2.u = null;
        pkAutoMatchDataContext2.v = null;
        pkAutoMatchDataContext2.cl1();
        InterfaceC20901816k1 interfaceC20901816k1 = this.a.d;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null && c20903816kLN.LIZJ() == 0) {
            PkAutoMatchDataContext pkAutoMatchDataContext3 = this.a;
            if (!pkAutoMatchDataContext3.f6123J) {
                InterfaceC20983416xB interfaceC20983416xBIl1 = pkAutoMatchDataContext3.il1();
                if (interfaceC20983416xBIl1 != null) {
                    interfaceC20983416xBIl1.LJJI(0);
                }
                InterfaceC20901816k1 interfaceC20901816k12 = this.a.d;
                if (interfaceC20901816k12 != null) {
                    c20926216nxLLLIILIL2 = interfaceC20901816k12.LLLIILIL();
                }
                if (c20926216nxLLLIILIL2 != null) {
                    c20926216nxLLLIILIL2.LIZLLL = "";
                }
                InterfaceC20901816k1 interfaceC20901816k13 = this.a.d;
                if (interfaceC20901816k13 != null && (c20926216nxLLLIILIL = interfaceC20901816k13.LLLIILIL()) != null) {
                    c20926216nxLLLIILIL.LJ = "";
                }
                C20982316x0 c20982316x0B0 = this.a.b0();
                if (c20982316x0B0 != null) {
                    c20982316x0B0.LJII = "";
                }
            }
        }
        PkAutoMatchDataContext pkAutoMatchDataContext4 = this.a;
        pkAutoMatchDataContext4.E = false;
        pkAutoMatchDataContext4.f6123J = false;
    }

    @Override // X.InterfaceC20983216x9
    public final void LLIIIJ(int i, int i2) {
        if (i == AutoMatchService.AutoMatchEvent.START.ordinal()) {
            C20982316x0 c20982316x0B0 = this.a.b0();
            if (c20982316x0B0 != null) {
                c20982316x0B0.LJI = true;
            }
            InterfaceC20983416xB interfaceC20983416xBIl1 = this.a.il1();
            if (interfaceC20983416xBIl1 != null) {
                interfaceC20983416xBIl1.v3(RingDrawable.ttlive_ic_pk_random_normal_circle);
            }
            InterfaceC20887716hk interfaceC20887716hkFl1 = this.a.fl1();
            if (interfaceC20887716hkFl1 != null) {
                interfaceC20887716hkFl1.Dc();
                return;
            }
            return;
        }
        C20982316x0 c20982316x0B02 = this.a.b0();
        if (c20982316x0B02 != null) {
            c20982316x0B02.LJI = false;
        }
        InterfaceC20983416xB interfaceC20983416xBIl12 = this.a.il1();
        if (interfaceC20983416xBIl12 == null) {
            return;
        }
        interfaceC20983416xBIl12.z3(true);
    }

    @Override // X.InterfaceC20983216x9
    public final void LLLIILIL(long j, long j2, IAutoMatchPreviewUser previewUser) {
        long jValueOf;
        Intrinsics.checkNotNullParameter(previewUser, "previewUser");
        this.a.A.setValue(Long.valueOf(j2));
        MutableLiveData<Long> mutableLiveData = this.a.C;
        long j3 = j - j2;
        if (j3 >= 0) {
            jValueOf = Long.valueOf(j3);
        } else {
            jValueOf = 0L;
        }
        mutableLiveData.setValue(jValueOf);
        InterfaceC20983416xB interfaceC20983416xBIl1 = this.a.il1();
        if (interfaceC20983416xBIl1 != null) {
            interfaceC20983416xBIl1.D3(previewUser.getAvatar());
        }
    }

    @Override // X.InterfaceC20983216x9
    public final void rf(boolean z, boolean z2, AutoMatchSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (z) {
            if (z2) {
                if (this.a.K == 12) {
                    C21198317qk.LIZ(R.string.__res_0x7f11aae3, 1);
                } else {
                    C21198317qk.LIZ(R.string.__res_0x7f11aae4, 1);
                }
            }
            this.a.bl1(source);
        } else {
            this.a.cl1();
            if (z2) {
                if (this.a.K == 12) {
                    C21198317qk.LIZ(R.string.__res_0x7f11aae3, 1);
                } else {
                    C21198317qk.LIZ(R.string.__res_0x7f11aae4, 1);
                }
            }
            this.a.bl1(source);
            this.a.dl1().LIZ(Boolean.TRUE);
        }
        InterfaceC20983416xB interfaceC20983416xBIl1 = this.a.il1();
        if (interfaceC20983416xBIl1 != null) {
            interfaceC20983416xBIl1.LJJI(0);
        }
        PkAutoMatchDataContext pkAutoMatchDataContext = this.a;
        pkAutoMatchDataContext.u = null;
        pkAutoMatchDataContext.v = null;
        pkAutoMatchDataContext.M = 0;
        pkAutoMatchDataContext.kl1(source);
        PkAutoMatchDataContext pkAutoMatchDataContext2 = this.a;
        pkAutoMatchDataContext2.L = null;
        pkAutoMatchDataContext2.K = 1;
    }

    @Override // X.InterfaceC20983216x9
    public final void J6(InterfaceC20984116xI autoMatch, String activityName, C20954716sY c20954716sY) {
        IBattleAttachedInfo iBattleAttachedInfo;
        Intrinsics.checkNotNullParameter(autoMatch, "autoMatch");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        PkAutoMatchDataContext pkAutoMatchDataContext = this.a;
        pkAutoMatchDataContext.u = autoMatch;
        pkAutoMatchDataContext.v = c20954716sY;
        pkAutoMatchDataContext.i = true;
        pkAutoMatchDataContext.f6123J = true;
        C20982316x0 c20982316x0B0 = pkAutoMatchDataContext.b0();
        if (c20982316x0B0 != null) {
            c20982316x0B0.LIZIZ(AutoMatchSource.MatchSuccess);
        }
        this.a.cl1();
        PkAutoMatchDataContext pkAutoMatchDataContext2 = this.a;
        if (c20954716sY != null) {
            iBattleAttachedInfo = c20954716sY.LIZ;
        } else {
            iBattleAttachedInfo = null;
        }
        pkAutoMatchDataContext2.nl1("inviter", 0, iBattleAttachedInfo);
        if (this.a.s.getValue() != null) {
            C210148175j value = this.a.s.getValue();
            if (value != null && value.LIZIZ != null) {
                this.a.Zk1(null);
                C1148580fsz c1148580fsz = new C1148580fsz();
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_random_instead_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
            return;
        }
        PkAutoMatchDataContext pkAutoMatchDataContext3 = this.a;
        pkAutoMatchDataContext3.u = null;
        pkAutoMatchDataContext3.v = null;
        pkAutoMatchDataContext3.jl1(autoMatch, pkAutoMatchDataContext3.K, activityName, pkAutoMatchDataContext3.L);
        PkAutoMatchDataContext pkAutoMatchDataContext4 = this.a;
        pkAutoMatchDataContext4.K = 1;
        pkAutoMatchDataContext4.M = 0;
    }

    @Override // X.InterfaceC20983216x9
    public final void Gc(ILinkAutoMatchModel iLinkAutoMatchModel, boolean z, String activityName) {
        InterfaceC20984616xN config;
        InterfaceC20983416xB interfaceC20983416xBIl1;
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        C20982316x0 c20982316x0B0 = this.a.b0();
        if (c20982316x0B0 != null && c20982316x0B0.LJI) {
            PkAutoMatchDataContext pkAutoMatchDataContext = this.a;
            InterfaceC20948216rV interfaceC20948216rV = pkAutoMatchDataContext.N;
            if (interfaceC20948216rV != null) {
                InterfaceC20887716hk interfaceC20887716hkFl1 = pkAutoMatchDataContext.fl1();
                if (interfaceC20887716hkFl1 != null) {
                    interfaceC20887716hkFl1.LJIILL();
                }
                interfaceC20948216rV.LIZ();
                pkAutoMatchDataContext.N = null;
            }
            if (z) {
                this.a.u = iLinkAutoMatchModel;
                iLinkAutoMatchModel.getCanHighWay();
                PkAutoMatchDataContext pkAutoMatchDataContext2 = this.a;
                pkAutoMatchDataContext2.getClass();
                pkAutoMatchDataContext2.A.setValue(0L);
                if (iLinkAutoMatchModel.getShowNewTips() && pkAutoMatchDataContext2.K == 13) {
                    pkAutoMatchDataContext2.ql1(iLinkAutoMatchModel.getExpectTime());
                } else {
                    InterfaceC20984416xL interfaceC20984416xL = pkAutoMatchDataContext2.f6126t;
                    if (interfaceC20984416xL != null && (config = interfaceC20984416xL.getConfig()) != null && ((int) config.getPkAutoMatchIndex()) == PkAutoMatchDataContext.PKAutoMatchType.AUTO_MATCH_TYPE_SLOW.getValue()) {
                        InterfaceC1616790s4A<String> interfaceC1616790s4AHl1 = pkAutoMatchDataContext2.hl1();
                        C20982416x1 c20982416x1 = C20982416x1.LIZ;
                        c20982416x1.getClass();
                        interfaceC1616790s4AHl1.LIZ(((InterfaceC20983816xF) C20982416x1.LIZLLL.getValue(c20982416x1, C20982416x1.LIZIZ[1])).getMExpandScopePopupMessage());
                    } else if (pkAutoMatchDataContext2.K == 12) {
                        InterfaceC1616790s4A<String> interfaceC1616790s4AHl12 = pkAutoMatchDataContext2.hl1();
                        C20982416x1 c20982416x12 = C20982416x1.LIZ;
                        c20982416x12.getClass();
                        interfaceC1616790s4AHl12.LIZ(((InterfaceC20983816xF) C20982416x1.LIZLLL.getValue(c20982416x12, C20982416x1.LIZIZ[1])).getMGameMatchPopupMessage());
                    } else {
                        InterfaceC1616790s4A<String> interfaceC1616790s4AHl13 = pkAutoMatchDataContext2.hl1();
                        C20982416x1 c20982416x13 = C20982416x1.LIZ;
                        c20982416x13.getClass();
                        interfaceC1616790s4AHl13.LIZ(((InterfaceC20983816xF) C20982416x1.LIZLLL.getValue(c20982416x13, C20982416x1.LIZIZ[1])).getMPkValuePopupMessage());
                    }
                }
                pkAutoMatchDataContext2.A.setValue(0L);
                pkAutoMatchDataContext2.C.setValue(Long.valueOf(pkAutoMatchDataContext2.el1()));
                pkAutoMatchDataContext2.x = activityName;
                pkAutoMatchDataContext2.y.setValue(C20985316xU.LIZ);
                if (pkAutoMatchDataContext2.f6125m == null) {
                    long j = 1000;
                    Scheduler schedulerComputation = Schedulers.computation();
                    Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                    Observable<Long> observableInterval = Observable.interval(j, j, TimeUnit.MILLISECONDS, schedulerComputation);
                    Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(startDelayMilli….MILLISECONDS, scheduler)");
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    pkAutoMatchDataContext2.f6125m = observableInterval.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(pkAutoMatchDataContext2, iLinkAutoMatchModel, 86), 820));
                }
                if (pkAutoMatchDataContext2.n == null) {
                    if ((!iLinkAutoMatchModel.getPreviewUserList().isEmpty()) && (interfaceC20983416xBIl1 = pkAutoMatchDataContext2.il1()) != null) {
                        interfaceC20983416xBIl1.D3(iLinkAutoMatchModel.getPreviewUserList().get(0).getAvatar());
                    }
                    long j2 = 2300;
                    Scheduler schedulerComputation2 = Schedulers.computation();
                    Intrinsics.checkNotNullExpressionValue(schedulerComputation2, "computation()");
                    Observable<Long> observableInterval2 = Observable.interval(j2, j2, TimeUnit.MILLISECONDS, schedulerComputation2);
                    Intrinsics.checkNotNullExpressionValue(observableInterval2, "interval(startDelayMilli….MILLISECONDS, scheduler)");
                    Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread2, "mainThread()");
                    pkAutoMatchDataContext2.n = observableInterval2.observeOn(schedulerMainThread2).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(pkAutoMatchDataContext2, iLinkAutoMatchModel, 89), 851));
                }
            }
            this.a.getClass();
        }
    }
}
