package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.ItemEntVIPChargeInfo;
import com.ss.ugc.aweme.ItemEntVIPConfig;
import com.ss.ugc.aweme.LimitFreeStruct;
import com.ss.ugc.aweme.MarketingInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0u4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694170u4y extends AbstractC1694160u4x {
    public final Aweme LIZIZ;

    @Override // X.AbstractC1694160u4x, X.InterfaceC1694180u4z
    public final String description() {
        return "vmember";
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZIZ() {
        return LIZLLL(this.LIZIZ);
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZ() {
        boolean z;
        ItemEntVIPChargeInfo itemEntVIPChargeInfo;
        List<ItemEntVIPConfig> list;
        EntertainmentProductStruct entertainmentProductStruct;
        MarketingInfo marketingInfo;
        LimitFreeStruct limitFreeStruct;
        Aweme aweme = this.LIZIZ;
        if (aweme != null && (entertainmentProductStruct = aweme.entertainmentProductInfo) != null && (marketingInfo = entertainmentProductStruct.marketInfo) != null && (limitFreeStruct = marketingInfo.limitFree) != null && limitFreeStruct.inFree) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "success";
        }
        if (aweme != null && (itemEntVIPChargeInfo = aweme.entVipChargeInfo) != null && (list = itemEntVIPChargeInfo.entVipConfigs) != null) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return "lock";
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ItemEntVIPConfig) it.next()).hasPaid) {
                    return "success";
                }
            }
            return "lock";
        }
        return "lock";
    }

    public C1694170u4y(Aweme aweme, InterfaceC1694180u4z interfaceC1694180u4z) {
        super(interfaceC1694180u4z);
        this.LIZIZ = aweme;
    }
}
