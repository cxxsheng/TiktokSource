package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import com.ss.android.ugc.aweme.trade.goods.utils.GoodsBizCodeUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511840pKt {
    public static GoodsDetailBizContainerFragment LIZ(C1511830pKs params) {
        String string;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(params, "params");
        List<String> list = GoodsDetailBizContainerFragment.R4;
        long j = params.LIZ;
        boolean z = params.LIZIZ;
        boolean z2 = params.LIZJ;
        Uri uri = params.LIZLLL;
        C16Q2<View> c16q2 = params.LJ;
        DialogInterfaceOnCancelListenerC1334350kic dialogInterfaceOnCancelListenerC1334350kic = params.LJFF;
        InterfaceC20802716Lu interfaceC20802716Lu = params.LJI;
        String str = params.LJII;
        Boolean bool = params.LJIIIIZZ;
        C1501920p4t c1501920p4tLIZ = GoodsBizCodeUtil.LIZ(uri);
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = new GoodsDetailBizContainerFragment();
        Bundle bundle = new Bundle();
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        bundle.putString("router_uri", string);
        bundle.putBoolean("is_full", z);
        bundle.putString("dito_trace_session_id", str);
        bundle.putBoolean("behavior_influence_all_page", z2);
        bundle.putLong("launch_timestamps", j);
        bundle.putString("biz_code_from_independent_request", c1501920p4tLIZ.LIZ);
        bundle.putString("router_mode", String.valueOf(c1501920p4tLIZ.LIZIZ));
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        bundle.putBoolean("is_split_page", zBooleanValue);
        goodsDetailBizContainerFragment.setArguments(bundle);
        goodsDetailBizContainerFragment.G2 = c16q2;
        goodsDetailBizContainerFragment.N = dialogInterfaceOnCancelListenerC1334350kic;
        goodsDetailBizContainerFragment.H2 = interfaceC20802716Lu;
        return goodsDetailBizContainerFragment;
    }
}
