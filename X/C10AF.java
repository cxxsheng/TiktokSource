package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelSectionHeaderType;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10AF, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10AF {
    public static final Map<PadChannelSectionHeaderType, Integer> LIZ = MapsKt__MapsKt.mapOf(new Pair(PadChannelSectionHeaderType.MIX, Integer.valueOf(R.id.sup)), new Pair(PadChannelSectionHeaderType.MORE, Integer.valueOf(R.id.suq)), new Pair(PadChannelSectionHeaderType.REFRESH, Integer.valueOf(R.id.sug)), new Pair(PadChannelSectionHeaderType.BUTTON, Integer.valueOf(R.id.sum)));

    public static int LIZ(C10CJ pageKey, C10CJ c10cj) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        if (C10CH.LIZIZ(pageKey, c10cj)) {
            return R.id.sul;
        }
        return R.id.sug;
    }

    public static void LIZIZ(View view, PadChannelSectionHeaderType headerType, C10CJ pageKey, C10CJ c10cj) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(headerType, "headerType");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        if (view != null) {
            for (PadChannelSectionHeaderType padChannelSectionHeaderType : LIZ.keySet()) {
                if (padChannelSectionHeaderType == PadChannelSectionHeaderType.REFRESH) {
                    numValueOf = Integer.valueOf(LIZ(pageKey, c10cj));
                } else {
                    numValueOf = LIZ.get(padChannelSectionHeaderType);
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    if (padChannelSectionHeaderType == headerType) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iIntValue);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                        }
                    } else {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iIntValue);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                        }
                    }
                }
            }
        }
    }
}
