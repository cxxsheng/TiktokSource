package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ITrafficSceneMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.incentiveinfo.model.CarouselTabType;
import com.bytedance.android.live.room.incentiveinfo.viewholder.DouPlusHolder;
import com.bytedance.android.live.room.incentiveinfo.viewholder.RoomIndicatorHolder;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605300rld implements InterfaceC1605380rll<C1605160rlP, InterfaceC1605390rlm> {
    public final List<C1605160rlP> LIZ;
    public final DataCenter LIZIZ;
    public final View LIZJ;
    public final Map<CarouselTabType, Integer> LIZLLL;
    public InterfaceC1605040rlD<C1605160rlP> LJ;

    @Override // X.InterfaceC1605380rll
    public final int getItemSize() {
        return this.LIZ.size();
    }

    @Override // X.InterfaceC1605380rll
    public final void LIZ(C1605350rli c1605350rli) {
        this.LJ = c1605350rli;
    }

    @Override // X.InterfaceC1605380rll
    public final C1605160rlP LJFF(int i) {
        return (C1605160rlP) C1605310rle.LIZLLL(i, this.LIZ);
    }

    @Override // X.InterfaceC1605380rll
    public final int s(C1605160rlP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.LIZ.indexOf(data);
    }

    @Override // X.InterfaceC1605380rll
    public final int getItemViewType(int i) {
        CarouselTabType carouselTabType;
        C1605160rlP c1605160rlP = (C1605160rlP) C1605310rle.LIZLLL(i, this.LIZ);
        if (c1605160rlP != null) {
            carouselTabType = c1605160rlP.LIZ;
        } else {
            carouselTabType = null;
        }
        Integer num = this.LIZLLL.get(carouselTabType);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1605380rll
    public final void LIZIZ(InterfaceC1605390rlm vh, int i) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindHolder, holder type: ");
        sb.append(vh.getItemType());
        ALogger.d("IncentiveInfoAdapter", StringBuilderCache.release(sb));
        vh.LIZJ((C1605160rlP) C1605310rle.LIZLLL(i, this.LIZ));
    }

    public C1605300rld(List dataList, DataCenter dataCenter, View parentView) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ = dataList;
        this.LIZIZ = dataCenter;
        this.LIZJ = parentView;
        this.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to(CarouselTabType.DOU_PLUS, 1), TuplesKt.to(CarouselTabType.FRESHMAN_SUPPORT, 2), TuplesKt.to(CarouselTabType.ANCHOR_TRAFFIC_SUPPORT, 3), TuplesKt.to(CarouselTabType.ROOM_INDICATOR, 4));
    }

    @Override // X.InterfaceC1605380rll
    public final AbstractC1605600rm7 LIZJ(ViewGroup parent, final int i, final Integer num) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create carousel holder type: ");
        sb.append(i);
        ALogger.e("IncentiveInfoAdapter", StringBuilderCache.release(sb));
        if (i == CarouselTabType.DOU_PLUS.getValue()) {
            DataCenter dataCenter = this.LIZIZ;
            View parentView = this.LIZJ;
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            Intrinsics.checkNotNullParameter(parentView, "parentView");
            return new DouPlusHolder(dataCenter, C0WAW.LIZ(parent), i, parentView);
        }
        if (i == CarouselTabType.FRESHMAN_SUPPORT.getValue()) {
            DataCenter dataCenter2 = this.LIZIZ;
            View parentView2 = this.LIZJ;
            Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
            Intrinsics.checkNotNullParameter(parentView2, "parentView");
            return new C1606020rmn(dataCenter2, C0WAW.LIZ(parent), i, parentView2);
        }
        if (i == CarouselTabType.ANCHOR_TRAFFIC_SUPPORT.getValue()) {
            final DataCenter dataCenter3 = this.LIZIZ;
            final View parentView3 = this.LIZJ;
            Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
            Intrinsics.checkNotNullParameter(parentView3, "parentView");
            final View viewLIZ = C0WAW.LIZ(parent);
            return new C1606020rmn(dataCenter3, viewLIZ, i, parentView3, num) { // from class: X.0rm8
                public static final /* synthetic */ int LJJJ = 0;
                public final Integer LJJIZ;

                @Override // X.AbstractC1605600rm7, X.InterfaceC1605390rlm
                public final Integer getSubType() {
                    return this.LJJIZ;
                }

                @Override // X.C1606020rmn, X.InterfaceC1605390rlm
                public final void LIZJ(C1605160rlP c1605160rlP) {
                    IMessage iMessage;
                    ITrafficSceneMessage iTrafficSceneMessage;
                    boolean zBooleanValue;
                    int iLongValue;
                    int iLongValue2;
                    Long status = null;
                    if (c1605160rlP != null) {
                        iMessage = c1605160rlP.LIZIZ;
                    } else {
                        iMessage = null;
                    }
                    if (iMessage instanceof ITrafficSceneMessage) {
                        iTrafficSceneMessage = (ITrafficSceneMessage) iMessage;
                    } else {
                        iTrafficSceneMessage = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("process holder binding, status: ");
                    if (iTrafficSceneMessage != null) {
                        status = iTrafficSceneMessage.getStatus();
                    }
                    sb2.append(status);
                    sb2.append(", curStatus: ");
                    sb2.append(this.LJIIJJI);
                    sb2.append(", showStatus: ");
                    sb2.append(this.LJIIJ);
                    ALogger.d("AnchorTrafficSupportHolder", StringBuilderCache.release(sb2));
                    if (iTrafficSceneMessage == null) {
                        return;
                    }
                    Boolean bool = c1605160rlP.LIZJ;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    this.LJFF = zBooleanValue;
                    Long status2 = iTrafficSceneMessage.getStatus();
                    int iLongValue3 = 0;
                    if (status2 != null && ((int) status2.longValue()) == 1 && this.LJIIJ == 0 && !this.LJIILJJIL) {
                        this.LJIIJJI = 1;
                        LJIIIZ();
                        Long number = iTrafficSceneMessage.getNumber();
                        if (number != null && (iLongValue2 = (int) number.longValue()) > 0) {
                            this.LJIIL = iLongValue2;
                            return;
                        }
                        return;
                    }
                    Long status3 = iTrafficSceneMessage.getStatus();
                    if (status3 != null && ((int) status3.longValue()) == 2 && this.LJIIJ == 1) {
                        this.LJIIJJI = 2;
                        Long number2 = iTrafficSceneMessage.getNumber();
                        if (number2 != null && (iLongValue = (int) number2.longValue()) > this.LJIIL) {
                            this.LJIIL = iLongValue;
                        }
                        LJIIJ(this.LJIIL);
                        LJIIIIZZ();
                        return;
                    }
                    Long status4 = iTrafficSceneMessage.getStatus();
                    if (status4 != null && ((int) status4.longValue()) == 1 && this.LJIIJ == 1) {
                        Long number3 = iTrafficSceneMessage.getNumber();
                        if (number3 != null) {
                            this.LJIIL = (int) number3.longValue();
                        }
                        if (this.LJIIJJI == 2) {
                            this.LJIIJJI = 1;
                            LJIIL();
                        }
                        Long number4 = iTrafficSceneMessage.getNumber();
                        if (number4 != null) {
                            iLongValue3 = (int) number4.longValue();
                        }
                        LJIIJ(iLongValue3);
                        this.LJIIJJI = 1;
                        return;
                    }
                    LJI(0);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(dataCenter3, viewLIZ, i, parentView3);
                    Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                    Intrinsics.checkNotNullParameter(viewLIZ, "itemView");
                    Intrinsics.checkNotNullParameter(parentView3, "parentView");
                    this.LJJIZ = num;
                }
            };
        }
        if (i == CarouselTabType.ROOM_INDICATOR.getValue()) {
            DataCenter dataCenter4 = this.LIZIZ;
            View parentView4 = this.LIZJ;
            Intrinsics.checkNotNullParameter(dataCenter4, "dataCenter");
            Intrinsics.checkNotNullParameter(parentView4, "parentView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3e24, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new RoomIndicatorHolder(dataCenter4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, i, parentView4, num);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("不符合预期的itemType：");
        sb2.append(i);
        ALogger.e("IncentiveInfoAdapter", StringBuilderCache.release(sb2));
        DataCenter dataCenter5 = this.LIZIZ;
        View parentView5 = this.LIZJ;
        Intrinsics.checkNotNullParameter(dataCenter5, "dataCenter");
        Intrinsics.checkNotNullParameter(parentView5, "parentView");
        return new C1606020rmn(dataCenter5, C0WAW.LIZ(parent), i, parentView5);
    }
}
