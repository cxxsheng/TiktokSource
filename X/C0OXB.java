package X;

import Y.AConsumerS102S0100000_15;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.ec.core.utils.OptCardUtil;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.event.ECEventUtilsV2;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OXB, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OXB {
    public static final boolean LJIIIZ;
    public static final boolean LJIIJ;
    public static final boolean LJIIJJI;
    public static final boolean LJIIL;
    public static final HashMap<String, C0OXB> LJIILIIL;
    public boolean LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public ECUIPromotion LIZLLL;
    public volatile boolean LJ;
    public Disposable LJFF;
    public volatile Function1<? super ECUIPromotion, Unit> LJI;
    public boolean LJII;
    public WeakReference<Context> LJIIIIZZ;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (EComABUtils.cardLoadOptV3Api() == 1) {
            z = true;
        } else {
            z = false;
        }
        LJIIIZ = z;
        if (EComABUtils.cardLoadOptV3Layout() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJIIJ = z2;
        if (EComABUtils.cardLoadOptV3Event() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LJIIJJI = z3;
        if (EComABUtils.cardLoadOptV3Image() == 1) {
            z4 = true;
        }
        LJIIL = z4;
        LJIILIIL = new HashMap<>();
    }

    public final void LIZ(final String roomId, final String anchorId, final Map eventParams, JSONObject ecomLiveParams) {
        Activity activityByLevel;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("optCardLoadV3Api: ");
        boolean z = LJIIIZ;
        sb.append(z);
        sb.append(",optCardLoadV3Layout: ");
        boolean z2 = LJIIJ;
        sb.append(z2);
        sb.append(",optCardLoadV3Event: ");
        sb.append(LJIIJJI);
        sb.append(",optCardLoadV3Image: ");
        sb.append(LJIIL);
        sb.append("\necomLiveParams: ");
        sb.append(ecomLiveParams);
        sb.append("\n eventParams: ");
        sb.append(GsonProtectorUtils.toJson(C19871112iA.LIZ, eventParams));
        OptCardUtil.debug("roomEnter", StringBuilderCache.release(sb));
        if (!this.LIZ && !this.LJ && this.LJFF == null) {
            if (z) {
                final HashMap map = new HashMap();
                Iterator<String> itKeys = ecomLiveParams.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, ecomLiveParams.optString(next));
                }
                InterfaceC624370OUe interfaceC624370OUe = new InterfaceC624370OUe() { // from class: X.0OTb
                    @Override // X.InterfaceC624370OUe
                    public final String LIZ() {
                        return "";
                    }

                    @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                    public final String broadcastSecId() {
                        return "0";
                    }

                    @Override // X.InterfaceC624370OUe
                    public final boolean isAnchor() {
                        return false;
                    }

                    @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                    public final String broadcastId() {
                        return anchorId;
                    }

                    @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                    public final String roomId() {
                        return roomId;
                    }

                    @Override // X.InterfaceC624370OUe
                    public final String LIZIZ() {
                        return ControllerCenter.LIZLLL(roomId, null).LJJIZ();
                    }

                    @Override // X.InterfaceC624370OUe
                    public final String getGroupId() {
                        return eventParams.get("group_id");
                    }

                    @Override // X.InterfaceC624370OUe
                    public final String LIZJ(String carrierType) {
                        Intrinsics.checkNotNullParameter(carrierType, "carrierType");
                        ECEventUtilsV2 eCEventUtilsV2 = ECEventUtilsV2.LIZ;
                        Map<String, String> map2 = eventParams;
                        Map<String, String> map3 = map;
                        String strLIZJ = C0OTZ.LIZJ(map3);
                        eCEventUtilsV2.getClass();
                        return ECEventUtilsV2.LIZIZ(carrierType, null, null, strLIZJ, map2, map3);
                    }
                };
                ExplainCardRemoteDataSource explainCardRemoteDataSource = new ExplainCardRemoteDataSource();
                this.LIZ = true;
                this.LIZIZ = Long.valueOf(SystemClock.elapsedRealtime());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (Intrinsics.areEqual(entry.getKey(), "store_id")) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!(!linkedHashMap.isEmpty())) {
                    linkedHashMap = null;
                }
                this.LJFF = explainCardRemoteDataSource.LIZJ(interfaceC624370OUe, false, false, true, null, linkedHashMap, null).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS237S0300000_14(this, (C0OXB) map, (Map<String, String>) interfaceC624370OUe, (InterfaceC624370OUe) 25), 315), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 723), 315));
                return;
            }
            return;
        }
        if (z2 && !this.LJII && (activityByLevel = ECAppInfoService.INSTANCE.getActivityByLevel(0)) != null) {
            this.LJII = true;
            this.LJIIIIZZ = new WeakReference<>(activityByLevel);
            boolean z3 = C0OXC.LJFF;
            C624830OVy.LIZ(activityByLevel);
        }
    }
}
