package com.bytedance.android.live.core.utils;

import X.C1621630sBy;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* loaded from: classes23.dex */
public class SpannableStringUtils {
    public static SpannableString getDiffColorSpannable(String str, String str2, List<Pair<Integer, Integer>> list) {
        int iLJ;
        SpannableString spannableString = new SpannableString(str);
        try {
            for (Pair<Integer, Integer> pair : list) {
                try {
                    iLJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.spa4", "gforcol", "java/lang/Exception", ProfileManager.VERSION);
                    iLJ = C1621630sBy.LJ(R.color.__res_0x7f061cef);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iLJ), ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), 33);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.ut.spa4", "gdifcolspa1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return spannableString;
    }

    public static SpannableString getDiffColorSpannable(String str, int i, int i2, int i3) {
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(i3), i, i2, 33);
        return spannableString;
    }
}
