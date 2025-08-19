package com.bytedance.android.live.profit.fansclub;

import X.C07VH;
import X.C0AR6;
import X.C1486800ogV;
import X.C1638170sce;
import X.C1639270seQ;
import X.C17NA;
import X.C17PT;
import X.C17Q8;
import X.C17WW;
import X.C17X0;
import X.C17X1;
import X.C17X2;
import X.C17X6;
import X.C17XG;
import X.C17XH;
import X.C20878916gK;
import X.C21085117Wk;
import X.C21086317Ww;
import X.C21086517Wy;
import X.C21086617Wz;
import X.C296130BcO;
import X.C658270Pl8;
import X.InterfaceC1486810ogW;
import X.InterfaceC1642330sjM;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IFansClubData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubInfoHomePage;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubParticipateIncentive;
import com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult;
import com.bytedance.android.live.profit.fansclub.backend.IGroupLiveInfo;
import com.bytedance.android.live.profit.fansclub.backend.IGuardInfo;
import com.bytedance.android.live.profit.fansclub.backend.IMainParticipateIncentive;
import com.bytedance.android.live.profit.fansclub.backend.IUserFansclubInfoHomePage;
import com.bytedance.android.live.profit.fansclub.transfer.FansClubApiDataSource;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS28S1100100_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FansClubRepository implements C07VH, C17WW {
    public final C17NA a;
    public final InterfaceC1642330sjM b;
    public final CompositeDisposable c;
    public final PropertyOwner<String> d;
    public final PropertyOwner e;
    public final PropertyOwner<Integer> f;
    public final PropertyOwner g;
    public boolean h;
    public long i;
    public final PropertyOwner<C17X2> j;
    public final PropertyOwner k;
    public final PropertyOwner<C17XG> l;

    /* renamed from: m, reason: collision with root package name */
    public final PropertyOwner f6044m;
    public final PropertyOwner<C21085117Wk> n;
    public final PropertyOwner o;
    public final PropertyOwner<Integer> p;
    public final PropertyOwner q;
    public C17XH r;
    public FansClubApiDataSource s;

    @Override // X.C17WW
    public final void LIZ() {
        this.h = false;
    }

    @Override // X.C17WW
    public final long LIZJ() {
        return this.i;
    }

    @Override // X.C17WW
    public final PropertyOwner LIZLLL() {
        return this.k;
    }

    @Override // X.C17WW
    public final boolean LJFF() {
        return this.h;
    }

    @Override // X.C17WW
    public final PropertyOwner LJII() {
        return this.e;
    }

    @Override // X.C17WW
    public final PropertyOwner getTotalFansCount() {
        return this.q;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
    }

    public final void LJIIIZ() {
        FansClubApiDataSource fansClubApiDataSource = this.s;
        if (fansClubApiDataSource == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiDataSource");
            fansClubApiDataSource = null;
        }
        RxUtilKt.LIZIZ(RxUtilKt.LJIIIIZZ(fansClubApiDataSource.LIZIZ(), new ALambdaS927S0100000_43(this, 105)), this.c);
    }

    @Override // X.C07VH
    public final void onStart() {
        C17XH c17xh;
        final Episode episodeMa0;
        C17NA c17na = this.a;
        C17XH c17xh2 = null;
        if (c17na.c.ye1() && (episodeMa0 = c17na.c.ma0()) != null) {
            c17xh = new C17XH(episodeMa0) { // from class: X.17XE
                public final IEpisode LIZIZ;

                @Override // X.C17XH
                public final boolean LIZJ() {
                    return true;
                }

                @Override // X.C17XH
                public final long LIZIZ() {
                    return this.LIZIZ.getRoomIdExt();
                }

                @Override // X.C17XH
                public final String LIZ() {
                    String idString;
                    IBaseUser ownerExt = this.LIZIZ.getOwnerExt();
                    if (ownerExt == null || (idString = ownerExt.getIdString()) == null) {
                        return "";
                    }
                    return idString;
                }

                {
                    Intrinsics.checkNotNullParameter(episodeMa0, "episode");
                    this.LIZIZ = episodeMa0;
                }
            };
        } else {
            final IRoom room = this.b.getRoom();
            Intrinsics.checkNotNullParameter(room, "room");
            c17xh = new C17XH(room) { // from class: X.17XD
                public final IRoom LIZIZ;

                @Override // X.C17XH
                public final long LIZIZ() {
                    return this.LIZIZ.getRoomId();
                }

                @Override // X.C17XH
                public final boolean LIZJ() {
                    return this.LIZIZ.isVsRoom();
                }

                @Override // X.C17XH
                public final String LIZ() {
                    String idString;
                    IBaseUser owner = this.LIZIZ.getOwner();
                    if (owner == null || (idString = owner.getIdString()) == null) {
                        return "";
                    }
                    return idString;
                }

                {
                    Intrinsics.checkNotNullParameter(room, "room");
                    this.LIZIZ = room;
                }
            };
        }
        this.r = c17xh;
        C17XH c17xh3 = this.r;
        if (c17xh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomOrEpisode");
        } else {
            c17xh2 = c17xh3;
        }
        this.s = new FansClubApiDataSource(c17xh2);
    }

    public final void LJIIJ() {
        C17XH c17xh = this.r;
        FansClubApiDataSource fansClubApiDataSource = null;
        if (c17xh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomOrEpisode");
            c17xh = null;
        }
        String strLIZ = c17xh.LIZ();
        C17XH c17xh2 = this.r;
        if (c17xh2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomOrEpisode");
            c17xh2 = null;
        }
        long jLIZIZ = c17xh2.LIZIZ();
        FansClubApiDataSource fansClubApiDataSource2 = this.s;
        if (fansClubApiDataSource2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiDataSource");
        } else {
            fansClubApiDataSource = fansClubApiDataSource2;
        }
        RxUtilKt.LIZIZ(fansClubApiDataSource.LIZLLL().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 107), 100), new AConsumerS130S0100000_43((Function1) new ALambdaS28S1100100_43(this, strLIZ, jLIZIZ, 0), 100)), this.c);
    }

    @Override // X.C17WW
    public final void LIZIZ(long j) {
        this.i = j;
    }

    public final void LJIIJJI(IBaseUser source) {
        String clubName;
        Intrinsics.checkNotNullParameter(source, "source");
        C0AR6 fansClub = source.getFansClub();
        if (fansClub == null) {
            return;
        }
        IFansClubData data = fansClub.getData();
        C17XH c17xh = this.r;
        if (c17xh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomOrEpisode");
            c17xh = null;
        }
        String strLIZ = c17xh.LIZ();
        if (data != null && (clubName = data.getClubName()) != null && clubName.length() != 0 && !Intrinsics.areEqual(data.getAnchorId(), strLIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anchorId ");
            sb.append(data.getAnchorId());
            sb.append(" does not match ");
            sb.append(strLIZ);
            C20878916gK.LJIIIIZZ("FansClubRepository", StringBuilderCache.release(sb));
            return;
        }
        this.j.LIZJ(C17X6.LIZJ(fansClub));
        ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().setFansClubExt(fansClub);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(IGetFansclubHomepageResult iGetFansclubHomepageResult) {
        C17X1 c17x1;
        String awardUnit;
        String popupData;
        IMainParticipateIncentive iMainParticipateIncentive;
        Long goldCoinsCount;
        Long totalFansCount;
        String clubName;
        int iLongValue;
        int iIntValue;
        int guardStatus;
        C296130BcO c296130BcO;
        C17X0 c17x0;
        C21086517Wy c21086517Wy;
        String homepageSchema;
        IFansclubInfoHomePage clubInfo = iGetFansclubHomepageResult.getClubInfo();
        int iLongValue2 = 0;
        C17XH c17xh = null;
        if (clubInfo != null && (homepageSchema = clubInfo.getHomepageSchema()) != null && homepageSchema.length() > 0) {
            this.d.LIZJ(homepageSchema);
        }
        PropertyOwner<C17X2> propertyOwner = this.j;
        C17X2 c17x2 = propertyOwner.c;
        C17X1 c17x12 = c17x2.LIZ;
        IUserFansclubInfoHomePage userInfo = iGetFansclubHomepageResult.getUserInfo();
        long jLongValue = 0;
        if (userInfo != null) {
            IFansclubInfoHomePage clubInfo2 = iGetFansclubHomepageResult.getClubInfo();
            if (clubInfo2 == null || (clubName = clubInfo2.getClubName()) == null) {
                clubName = "";
            }
            Long level = userInfo.getLevel();
            if (level != null) {
                iLongValue = (int) level.longValue();
            } else {
                iLongValue = 0;
            }
            Integer status = userInfo.getStatus();
            if (status != null) {
                iIntValue = status.intValue();
            } else {
                iIntValue = 0;
            }
            IGuardInfo guardInfo = iGetFansclubHomepageResult.getGuardInfo();
            if (guardInfo != null) {
                guardStatus = guardInfo.getGuardStatus();
            } else {
                guardStatus = 0;
            }
            C21086617Wz c21086617WzLIZ = C17X6.LIZ(iIntValue, guardStatus);
            if (c17x12 != null) {
                c296130BcO = c17x12.LIZLLL;
            } else {
                c296130BcO = null;
            }
            IGuardInfo guardInfo2 = iGetFansclubHomepageResult.getGuardInfo();
            if (guardInfo2 != null) {
                c17x0 = new C17X0(guardInfo2.getGuardStatus(), guardInfo2.getActiveGuardDay(), guardInfo2.getTotalGuardDay(), guardInfo2.getExpireTime());
            } else {
                c17x0 = new C17X0(0, 0L, 15);
            }
            boolean zAreEqual = Intrinsics.areEqual(iGetFansclubHomepageResult.isGroupLive(), Boolean.TRUE);
            IGroupLiveInfo groupLiveInfo = iGetFansclubHomepageResult.getGroupLiveInfo();
            if (groupLiveInfo != null) {
                c21086517Wy = new C21086517Wy(groupLiveInfo.getSelectAnchorId(), groupLiveInfo.isManualSelect());
            } else {
                c21086517Wy = new C21086517Wy(0);
            }
            c17x1 = new C17X1(clubName, iLongValue, c21086617WzLIZ, c296130BcO, c17x0, zAreEqual, c21086517Wy);
        } else {
            c17x1 = null;
        }
        propertyOwner.LIZJ(C17X2.LIZ(c17x2, c17x1));
        PropertyOwner<Integer> propertyOwner2 = this.p;
        IFansclubInfoHomePage clubInfo3 = iGetFansclubHomepageResult.getClubInfo();
        if (clubInfo3 != null && (totalFansCount = clubInfo3.getTotalFansCount()) != null) {
            iLongValue2 = (int) totalFansCount.longValue();
        }
        propertyOwner2.LIZJ(Integer.valueOf(iLongValue2));
        PropertyOwner<C21085117Wk> propertyOwner3 = this.n;
        IFansclubParticipateIncentive participateIncentive = iGetFansclubHomepageResult.getParticipateIncentive();
        if (participateIncentive != null && (goldCoinsCount = participateIncentive.getGoldCoinsCount()) != null) {
            jLongValue = goldCoinsCount.longValue();
        }
        IFansclubParticipateIncentive participateIncentive2 = iGetFansclubHomepageResult.getParticipateIncentive();
        if (participateIncentive2 != null) {
            awardUnit = participateIncentive2.getAwardUnit();
        } else {
            awardUnit = null;
        }
        IFansclubParticipateIncentive participateIncentive3 = iGetFansclubHomepageResult.getParticipateIncentive();
        if (participateIncentive3 != null && (iMainParticipateIncentive = (IMainParticipateIncentive) participateIncentive3.castToOrNull(IMainParticipateIncentive.class)) != null) {
            popupData = iMainParticipateIncentive.getPopupData();
        } else {
            popupData = null;
        }
        propertyOwner3.LIZJ(new C21085117Wk(jLongValue, awardUnit, popupData));
        try {
            C17Q8 c17q8 = C17Q8.LIZ;
            JsonObject jsonObject = new JsonObject();
            C17XH c17xh2 = this.r;
            if (c17xh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roomOrEpisode");
                c17xh2 = null;
            }
            jsonObject.addProperty("room_id", Long.valueOf(c17xh2.LIZIZ()));
            C17XH c17xh3 = this.r;
            if (c17xh3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roomOrEpisode");
            } else {
                c17xh = c17xh3;
            }
            jsonObject.addProperty("anchor_id", c17xh.LIZ());
            jsonObject.addProperty("user_id", String.valueOf(C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser())));
            jsonObject.addProperty("cache_timestamp", Long.valueOf(System.currentTimeMillis() / 1000));
            jsonObject.addProperty("data", GsonHelper.get().toJson(iGetFansclubHomepageResult));
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            c17q8.getClass();
            C17Q8.LJFF.setValue(c17q8, C17Q8.LIZIZ[4], string);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.fan1.fan14", "deafanclu1hom1pagres", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C21086317Ww.LJIIIIZZ(((C17X2) this.k.c).LIZ);
    }

    public FansClubRepository(C17NA loaderService, InterfaceC1642330sjM roomDataService) {
        Object value;
        Intrinsics.checkNotNullParameter(loaderService, "loaderService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = loaderService;
        this.b = roomDataService;
        boolean zIsAnchor = roomDataService.isAnchor();
        this.c = new CompositeDisposable();
        if (zIsAnchor) {
            value = C1638170sce.LIZJ.getValue(null, C1638170sce.LIZ[1]);
        } else {
            value = C1638170sce.LIZIZ.getValue(null, C1638170sce.LIZ[0]);
        }
        PropertyOwner<String> propertyOwner = new PropertyOwner<>(value);
        this.d = propertyOwner;
        this.e = propertyOwner;
        PropertyOwner<Integer> propertyOwner2 = new PropertyOwner<>(1);
        this.f = propertyOwner2;
        this.g = propertyOwner2;
        this.h = true;
        this.i = System.currentTimeMillis() / 1000;
        PropertyOwner<C17X2> propertyOwner3 = new PropertyOwner<>(new C17X2());
        this.j = propertyOwner3;
        this.k = propertyOwner3;
        PropertyOwner<C17XG> propertyOwner4 = new PropertyOwner<>(new C17XG());
        this.l = propertyOwner4;
        this.f6044m = propertyOwner4;
        PropertyOwner<C21085117Wk> propertyOwner5 = new PropertyOwner<>(new C21085117Wk(0L, (String) null, 7));
        this.n = propertyOwner5;
        this.o = propertyOwner5;
        PropertyOwner<Integer> propertyOwner6 = new PropertyOwner<>(0);
        this.p = propertyOwner6;
        this.q = propertyOwner6;
    }
}
