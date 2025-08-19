package com.bytedance.android.live.profit.vip;

import X.C07VH;
import X.C1486800ogV;
import X.C1584160rDX;
import X.C1635670sYc;
import X.C1643180skj;
import X.C17HY;
import X.InterfaceC1486810ogW;
import X.InterfaceC1487320ohL;
import X.InterfaceC1605870rmY;
import X.InterfaceC1635660sYb;
import X.InterfaceC1640640sgd;
import X.InterfaceC1642330sjM;
import X.InterfaceC1644100smD;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.ALambdaS25S1100100_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes27.dex */
public final class VipRepository implements C07VH {
    public final InterfaceC1605870rmY a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC1640640sgd d;
    public final InterfaceC1635660sYb e;
    public final InterfaceC1644100smD f;
    public final CompositeDisposable g;
    public final long h;
    public final String i;
    public final String j;
    public final PropertyOwner<C1584160rDX> k;
    public final PropertyOwner l;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.g.dispose();
    }

    public final void LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.d.Fd0() && !this.d.n9()) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = this.h;
            String anchorId = this.i;
            Intrinsics.checkNotNullExpressionValue(anchorId, "anchorId");
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
            c1635670sYc.LIZ("anchor_id", anchorId);
            c1635670sYc.LIZ("source", source);
            RxUtilKt.LIZIZ(RxUtilKt.LJ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/privilege/subscribe/info/", TypesJVMKt.getJavaType(Reflection.typeOf(IInfoResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ)).map(new AFunctionS464S0100000_32((Function1) AFLambdaS357S0000000_5.get$arr$(34), 4)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS25S1100100_32(jUptimeMillis, this, source, 0), 56), new AConsumerS119S0100000_32((Function1) new ALambdaS157S1100000_32(this, source, 1), 56)), this.g);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query condition not passed: ");
        sb.append(this.d.Fd0());
        ALogger.d("VipRepository", StringBuilderCache.release(sb));
    }

    public VipRepository(InterfaceC1605870rmY inst, InterfaceC1642330sjM roomDataService, InterfaceC1487320ohL roomService, InterfaceC1640640sgd vsService, InterfaceC1635660sYb hostTeamManager, InterfaceC1644100smD paidLiveService) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(vsService, "vsService");
        Intrinsics.checkNotNullParameter(hostTeamManager, "hostTeamManager");
        Intrinsics.checkNotNullParameter(paidLiveService, "paidLiveService");
        this.a = inst;
        this.b = roomDataService;
        this.c = roomService;
        this.d = vsService;
        this.e = hostTeamManager;
        this.f = paidLiveService;
        this.g = new CompositeDisposable();
        this.h = roomDataService.k6().getRoomId();
        String anchorId = roomDataService.k6().getAnchorId();
        this.i = anchorId;
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        this.j = idString;
        Intrinsics.areEqual(anchorId, idString);
        PropertyOwner<C1584160rDX> propertyOwner = new PropertyOwner<>(new C1584160rDX(null, 0, false, 0, false, false, null, false, 0, 0L, 0, 4095));
        this.k = propertyOwner;
        this.l = propertyOwner;
    }
}
