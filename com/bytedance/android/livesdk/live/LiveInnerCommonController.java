package com.bytedance.android.livesdk.live;

import X.AbstractC272200Aet;
import X.C274970AjM;
import X.InterfaceC275220Ajl;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideStrategy;
import com.bytedance.android.livesdk.slideuptip.LiveSlideUpTipsGuideUtil;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes52.dex */
public final class LiveInnerCommonController {
    public String LIZIZ;
    public String LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(261));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(262));

    public final LiveSlideUpTipsGuideStrategy LIZ() {
        return (LiveSlideUpTipsGuideStrategy) this.LIZLLL.getValue();
    }

    public final boolean LIZJ() {
        List<String> listLIZJ;
        if (!((C274970AjM) this.LIZ.getValue()).LIZIZ()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append('-');
        sb.append(this.LIZJ);
        String lowerCase = StringBuilderCache.release(sb).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        C274970AjM c274970AjM = (C274970AjM) this.LIZ.getValue();
        if (c274970AjM != null && (listLIZJ = c274970AjM.LIZJ()) != null && (!listLIZJ.isEmpty())) {
            for (String str : listLIZJ) {
                if (Intrinsics.areEqual(str, lowerCase) || Intrinsics.areEqual(str, "*")) {
                    return true;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(str, "*", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(lowerCase, StringsKt__StringsJVMKt.replace$default(str, "*", "", false, 4, (Object) null), false, 2, null)) {
                    return true;
                }
                if (StringsKt__StringsJVMKt.endsWith$default(str, "*", false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(lowerCase, StringsKt__StringsJVMKt.replace$default(str, "*", "", false, 4, (Object) null), false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LIZIZ(InterfaceC275220Ajl interfaceC275220Ajl, String str) {
        Fragment fragment;
        Bundle arguments;
        boolean z = false;
        if (LIZJ() && str != null && str.length() != 0) {
            if (interfaceC275220Ajl != null && (fragment = interfaceC275220Ajl.getFragment()) != null && (arguments = fragment.getArguments()) != null) {
                z = arguments.getBoolean("live_inner_is_enter_room", false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isFirstClickRoom: ");
            sb.append(z);
            ALogger.i("LiveInnerCommonController", StringBuilderCache.release(sb));
        }
        return z;
    }

    public final void LIZLLL(int i, boolean z) {
        LiveSlideUpTipsGuideStrategy liveSlideUpTipsGuideStrategyLIZ = LIZ();
        liveSlideUpTipsGuideStrategyLIZ.LJIIIIZZ = true;
        if (!z) {
            liveSlideUpTipsGuideStrategyLIZ.LJIIIZ = false;
            liveSlideUpTipsGuideStrategyLIZ.LJIILIIL = false;
            liveSlideUpTipsGuideStrategyLIZ.LJ("onPageSelected");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected, position: ");
        sb.append(i);
        sb.append(", isFirstRun: ");
        sb.append(z);
        sb.append(", isLiveGuideWidgetShown: ");
        sb.append(liveSlideUpTipsGuideStrategyLIZ.LJIILIIL);
        LiveSlideUpTipsGuideStrategy.LIZJ(StringBuilderCache.release(sb));
        liveSlideUpTipsGuideStrategyLIZ.LJIIJ = i;
    }

    public final void LJ(LiveVerticalViewPager liveVerticalViewPager, AbstractC272200Aet abstractC272200Aet) {
        Bundle bundleLJIIJJI;
        if (!LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append('_');
            sb.append(this.LIZJ);
            if (!LiveSlideUpTipsGuideUtil.LIZ(StringBuilderCache.release(sb))) {
                return;
            }
        }
        if (liveVerticalViewPager != null && abstractC272200Aet != null && (bundleLJIIJJI = abstractC272200Aet.LJIIJJI(liveVerticalViewPager.getCurrentItem())) != null) {
            bundleLJIIJJI.putBoolean("live_inner_is_enter_room", true);
        }
    }
}
