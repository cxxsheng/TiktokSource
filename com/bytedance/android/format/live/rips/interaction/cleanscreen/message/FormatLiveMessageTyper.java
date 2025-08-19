package com.bytedance.android.format.live.rips.interaction.cleanscreen.message;

import X.C1E1A;
import X.C1E1M;
import X.InterfaceC2279041E2h;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes46.dex */
public final class FormatLiveMessageTyper {
    public C1E1A LIZIZ;
    public C1E1M LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(0));
    public final List<Pair<Integer, Integer>> LIZLLL = new ArrayList();

    public final void LIZIZ() {
        String str;
        C1E1A c1e1a = this.LIZIZ;
        if (c1e1a != null && (str = c1e1a.LJIIL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" interrupt");
            ALogger.i("FormatLiveMessageTyper", StringBuilderCache.release(sb));
            InterfaceC2279041E2h interfaceC2279041E2h = (InterfaceC2279041E2h) this.LIZ.getValue();
            if (interfaceC2279041E2h != null) {
                interfaceC2279041E2h.LIZLLL(str);
            }
        }
    }

    public final Spannable LIZ(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), 0, str.length(), 33);
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            if (iIntValue >= 0 && iIntValue < iIntValue2 && iIntValue2 < str.length()) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF")), iIntValue, iIntValue2 + 1, 33);
            }
        }
        return spannableStringBuilder;
    }
}
