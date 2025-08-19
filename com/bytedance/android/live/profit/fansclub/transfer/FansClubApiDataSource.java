package com.bytedance.android.live.profit.fansclub.transfer;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C1635670sYc;
import X.C1643180skj;
import X.C17HY;
import X.C17XG;
import X.C17XH;
import X.C17XP;
import X.C20936016pX;
import X.C21078917Ua;
import X.C658270Pl8;
import X.InterfaceC1430390nDW;
import X.InterfaceC1486810ogW;
import X.InterfaceC20867216eR;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS0S2200200_43;
import kotlin.jvm.internal.ALambdaS5S2200100_43;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class FansClubApiDataSource {
    public final C17XH LIZ;

    public final Single<IGetFansclubHomepageResult> LIZIZ() {
        String str;
        String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        String strLIZ = this.LIZ.LIZ();
        long jLIZIZ = this.LIZ.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryFansClubData anchorId=");
        sb.append(strLIZ);
        C21078917Ua c21078917Ua = new C21078917Ua("FansClubApiDataSource", StringBuilderCache.release(sb));
        long jUptimeMillis = SystemClock.uptimeMillis();
        LIZ(false);
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        if (strLIZ == null) {
            str = "";
        } else {
            str = strLIZ;
        }
        c1635670sYc.LIZ("anchor_id", str);
        Integer num = 3;
        c1635670sYc.LIZ("source", num.toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(jLIZIZ).toString());
        Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/fansclub/homepage/", TypesJVMKt.getJavaType(Reflection.typeOf(IGetFansclubHomepageResult.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(18), 20)).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        Single<IGetFansclubHomepageResult> singleDoOnError = RxUtilKt.LJFF(singleSingleOrError).doOnSuccess(new AConsumerS130S0100000_43((Function1) new ALambdaS0S2200200_43(jUptimeMillis, currentUserId, strLIZ, jLIZIZ, this, c21078917Ua, 0), 101)).doOnError(new AConsumerS130S0100000_43((Function1) new ALambdaS5S2200100_43(currentUserId, strLIZ, jLIZIZ, this, c21078917Ua, 0), 101));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }

    public final Single<C17XP> LIZJ() {
        String str;
        String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        String strLIZ = this.LIZ.LIZ();
        long jLIZIZ = this.LIZ.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryFansClubData anchorId=");
        sb.append(strLIZ);
        C21078917Ua c21078917Ua = new C21078917Ua("FansClubApiDataSource", StringBuilderCache.release(sb));
        long jUptimeMillis = SystemClock.uptimeMillis();
        LIZ(false);
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        if (strLIZ == null) {
            str = "";
        } else {
            str = strLIZ;
        }
        c1635670sYc.LIZ("anchor_id", str);
        Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/fansclub/me/", TypesJVMKt.getJavaType(Reflection.typeOf(C17XP.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(19), 20)).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        Single<C17XP> singleDoOnError = RxUtilKt.LJFF(singleSingleOrError).doOnSuccess(new AConsumerS130S0100000_43((Function1) new ALambdaS0S2200200_43(jUptimeMillis, currentUserId, strLIZ, jLIZIZ, this, c21078917Ua, 1), 101)).doOnError(new AConsumerS130S0100000_43((Function1) new ALambdaS5S2200100_43(currentUserId, strLIZ, jLIZIZ, this, c21078917Ua, 1), 101));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }

    public final Single<C17XG> LIZLLL() {
        String strLIZ = this.LIZ.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryShopFansClubData anchorId=");
        sb.append(strLIZ);
        C21078917Ua c21078917Ua = new C21078917Ua("FansClubApiDataSource", StringBuilderCache.release(sb));
        LIZ(true);
        Single singleSingleOrError = ((FansClubLegacyApi) ((InterfaceC1430390nDW) C658270Pl8.LIZ(InterfaceC1430390nDW.class)).getService(FansClubLegacyApi.class)).queryShopFansClubMe(strLIZ, this.LIZ.LIZIZ(), 1, 10).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(20), 20)).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        Single<C17XG> singleDoOnError = RxUtilKt.LJFF(singleSingleOrError).doOnSuccess(new AConsumerS130S0100000_43((Function1) new ALambdaS916S0100000_32(c21078917Ua, 59), 101)).doOnError(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(c21078917Ua, 108), 101));
        Intrinsics.checkNotNullExpressionValue(singleDoOnError, "doOnError(...)");
        return singleDoOnError;
    }

    public FansClubApiDataSource(C17XH roomOrEpisode) {
        Intrinsics.checkNotNullParameter(roomOrEpisode, "roomOrEpisode");
        this.LIZ = roomOrEpisode;
    }

    public final void LIZ(boolean z) {
        String str;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(this.LIZ.LIZIZ()));
        pairArr[1] = TuplesKt.to("anchor_id", this.LIZ.LIZ());
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_ecom_fansclub", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_fansclub_api_call_rd", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
