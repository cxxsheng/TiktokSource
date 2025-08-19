package X;

import X.C1486800ogV;
import X.C1640740sgn;
import X.C1648000ssV;
import X.C1649740svJ;
import X.C1650630swk;
import X.C21236917wy;
import X.InterfaceC1643320skx;
import Y.AConsumerS119S0100000_32;
import android.os.SystemClock;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.android.livesdk.revenue.message.IRevUplinkClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;

/* renamed from: X.0ssV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648000ssV {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZJ(long j) {
        String anchorId;
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null || (anchorId = room.getAnchorId()) == null) {
            anchorId = "";
        }
        LIZIZ(1, j, j, anchorId);
    }

    @JvmStatic
    public static final void LIZIZ(final int i, final long j, final long j2, final String toUserId) {
        IRevUplinkClient iRevUplinkClient;
        boolean z;
        Observable<ExtraResponse<C1649740svJ, Extra>> observableLJJIZ;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        final long jUptimeMillis = SystemClock.uptimeMillis();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1648100ssf interfaceC1648100ssf = (InterfaceC1648100ssf) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1648100ssf.class);
        if (interfaceC1648100ssf != null) {
            iRevUplinkClient = interfaceC1648100ssf.get();
        } else {
            iRevUplinkClient = null;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (((Boolean) C1646440spz.LJJLIIIJL.getValue(null, C1646440spz.LIZ[63])).booleanValue() && iRevUplinkClient != null) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("room_id", String.valueOf(j));
            linkedHashMap.put("prop_scene", String.valueOf(i));
            linkedHashMap.put("to_room_id", String.valueOf(j2));
            linkedHashMap.put("to_uid", toUserId);
            ((InterfaceC1648060ssb) C1486800ogV.LIZ(InterfaceC1648060ssb.class)).I("/webcast/props/mine/", linkedHashMap);
            Intrinsics.checkNotNull(iRevUplinkClient);
            observableLJJIZ = iRevUplinkClient.syncPropList(linkedHashMap);
        } else {
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            c1635670sYc.LIZ("room_id", Long.valueOf(j).toString());
            c1635670sYc.LIZ("prop_scene", Integer.valueOf(i).toString());
            c1635670sYc.LIZ("to_room_id", Long.valueOf(j2).toString());
            c1635670sYc.LIZ("to_uid", toUserId);
            observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/props/mine/", TypesJVMKt.getJavaType(Reflection.typeOf(C1649740svJ.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableLJJIZ.compose(new C945080aal()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<ExtraResponse<C1649740svJ, Extra>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.PropListRepo$syncPropList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExtraResponse<C1649740svJ, Extra> extraResponse) throws JSONException {
                Object objLJFF;
                ExtraResponse<C1649740svJ, Extra> extraResponse2 = extraResponse;
                List<IProp> list = extraResponse2.LIZJ.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j3 = extraResponse2.LIZLLL.now;
                Iterator<IProp> it = list.iterator();
                while (it.hasNext()) {
                    it.next().setNowTimeDiff((j3 - jCurrentTimeMillis) / 1000);
                }
                int size = list.size();
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, PropListService.class);
                } else {
                    objLJFF = null;
                }
                PropListService propListService = (PropListService) objLJFF;
                if (propListService != null) {
                    Intrinsics.checkNotNull(list);
                    propListService.LJII(list);
                }
                InterfaceC1643320skx interfaceC1643320skx = (InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class);
                Intrinsics.checkNotNull(list);
                ArrayList arrayList = new ArrayList();
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    IGift gift = ((IProp) it2.next()).getGift();
                    if (gift != null) {
                        arrayList.add(gift);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (((IGift) next).getId() > 0) {
                        arrayList2.add(next);
                    }
                }
                interfaceC1643320skx.LLLILZJ(arrayList2);
                C1640740sgn.LJIIJ(size, SystemClock.uptimeMillis() - jUptimeMillis, booleanRef.element);
                if (booleanRef.element) {
                    C1648000ssV.LIZ(j, toUserId, i, j2, extraResponse2.LIZJ, null, 32);
                }
                return Unit.INSTANCE;
            }
        }, 199), new AConsumerS119S0100000_32((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.PropListRepo$syncPropList$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Object objLJFF;
                Throwable error = th;
                Intrinsics.checkNotNullParameter(error, "error");
                if (error instanceof Exception) {
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, PropListService.class);
                    } else {
                        objLJFF = null;
                    }
                    PropListService propListService = (PropListService) objLJFF;
                    if (propListService != null) {
                        propListService.LJII(new ArrayList());
                    }
                }
                C1640740sgn.LJIIIZ(C21236917wy.LIZ(error), Boolean.valueOf(booleanRef.element), error.getMessage());
                if (booleanRef.element) {
                    C1648000ssV.LIZ(j, toUserId, i, j2, null, error, 16);
                }
                return Unit.INSTANCE;
            }
        }, 199), new Action() { // from class: X.0ssk
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    public static void LIZ(long j, String str, int i, long j2, C1649740svJ c1649740svJ, Throwable th, int i2) {
        if ((i2 & 16) != 0) {
            c1649740svJ = null;
        }
        if ((i2 & 32) != 0) {
            th = null;
        }
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncPropListFailed, roomId = ");
            sb.append(j);
            sb.append(", toUserId = ");
            sb.append(str);
            sb.append(", scene = ");
            sb.append(i);
            sb.append(", toRoomId = ");
            sb.append(j2);
            sb.append(", throwable.msg = ");
            sb.append(C284160AyB.LIZ(th));
            sb.append(", throwable.errorcode = ");
            sb.append(C21236917wy.LIZ(th));
            C21223317um.LIZ("PropListRepo", StringBuilderCache.release(sb));
            return;
        }
        if (c1649740svJ == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("syncPropListSuccess, roomId = ");
        sb2.append(j);
        sb2.append(", toUserId = ");
        sb2.append(str);
        sb2.append(", scene = ");
        sb2.append(i);
        sb2.append(", toRoomId = ");
        sb2.append(j2);
        sb2.append(", propListResult=");
        sb2.append(GsonProtectorUtils.toJson(GsonHelper.get(), c1649740svJ));
        C21223317um.LIZ("PropListRepo", StringBuilderCache.release(sb2));
    }
}
