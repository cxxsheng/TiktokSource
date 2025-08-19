package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectResultUtils;
import com.ss.android.ugc.aweme.trends.collect.TrendsCollectTopPopoverComponent$showCollectPop$1;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0klg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336250klg<RS> implements InterfaceC1340810kt2<C1335420kkL, BaseIconCollectView, RS> {
    public BaseIconCollectView a;
    public C1335420kkL b;

    @Override // X.InterfaceC1340810kt2
    public final void LIZJ(boolean z) {
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC1340810kt2
    public final void unBind() {
        this.a = null;
    }

    public final Map<String, String> LJ() {
        TrendsInfo trendsInfo;
        boolean z;
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1335420kkL c1335420kkL = this.b;
        if (c1335420kkL != null && (trendsInfo = c1335420kkL.LIZLLL) != null) {
            Long lValueOf = Long.valueOf(trendsInfo.id);
            if (lValueOf.longValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (string = lValueOf.toString()) != null) {
                linkedHashMap.put("trends_id", string);
            }
            String str = trendsInfo.title;
            if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                linkedHashMap.put("trends_name", str);
            }
            String str2 = trendsInfo.flashMobId;
            if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                linkedHashMap.put("flash_mob_id", str2);
            }
            String str3 = trendsInfo.flashMobTitle;
            if (str3 != null && (!StringsKt__StringsKt.isBlank(str3))) {
                linkedHashMap.put("flash_mob_title", str3);
            }
            linkedHashMap.put("trends_type", TrendsDetailMobUtils.LJI(trendsInfo));
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZ(Object obj, boolean z) {
        View viewRootView;
        if (!z) {
            return;
        }
        BaseIconCollectView baseIconCollectView = this.a;
        Context context = null;
        if (baseIconCollectView != null) {
            viewRootView = baseIconCollectView.rootView();
            if (viewRootView != null) {
                context = viewRootView.getContext();
            }
        } else {
            viewRootView = null;
        }
        if (context instanceof Activity) {
            Lazy lazy = TrendsDetailMobUtils.LIZ;
            TrendsDetailMobUtils.LJIIIZ("favorite_notice_show", "trends_page", "flash", LJ());
            TrendsCollectResultUtils trendsCollectResultUtils = TrendsCollectResultUtils.LIZ;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            TrendsCollectTopPopoverComponent$showCollectPop$1 trendsCollectTopPopoverComponent$showCollectPop$1 = new TrendsCollectTopPopoverComponent$showCollectPop$1(this);
            trendsCollectResultUtils.getClass();
            TrendsCollectResultUtils.LIZ((Activity) context, viewRootView, iRoundToInt, iRoundToInt2, trendsCollectTopPopoverComponent$showCollectPop$1);
        }
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZIZ(InterfaceC1340780ksz interfaceC1340780ksz, InterfaceC1340790kt0 interfaceC1340790kt0, InterfaceC1340110kru client) {
        BaseIconCollectView collectView = (BaseIconCollectView) interfaceC1340780ksz;
        C1335420kkL collectData = (C1335420kkL) interfaceC1340790kt0;
        Intrinsics.checkNotNullParameter(collectView, "collectView");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = collectView;
        this.b = collectData;
    }
}
