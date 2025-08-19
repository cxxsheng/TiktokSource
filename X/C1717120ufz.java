package X;

import android.content.Context;
import android.text.SpannableString;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGroupAIDoubleFuncSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.span.CenterImageSpan;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ufz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717120ufz {
    @JvmStatic
    public static final String LIZIZ(C1716740ufN c1716740ufN) {
        if (c1716740ufN == null) {
            return null;
        }
        try {
            return GsonUtil.LJIIJJI(new C1717110ufy(c1716740ufN.LIZ.toString(), c1716740ufN.LIZLLL, c1716740ufN.LIZIZ, c1716740ufN.LIZJ, c1716740ufN.LJ, c1716740ufN.LJFF, c1716740ufN.LJI));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.dra36", "str32", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object] */
    @JvmStatic
    public static final C1716740ufN LIZ(String str) {
        C1717110ufy c1717110ufy;
        Range rangeLIZIZ;
        Range rangeLIZIZ2;
        Range rangeLIZ;
        String strLIZLLL;
        CenterImageSpan centerImageSpanLIZ;
        try {
            str = GsonUtil.LJ(C1717110ufy.class, str);
            c1717110ufy = str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.dra36", "padr", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
            c1717110ufy = str;
        }
        if (!(c1717110ufy instanceof C1717110ufy)) {
            return new C1716740ufN(new SpannableString(""), null);
        }
        C1717110ufy c1717110ufy2 = c1717110ufy;
        String strLIZIZ = c1717110ufy2.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            Context contextLJ = C1740710vI2.LJ();
            if (contextLJ == null && (contextLJ = PlatformAbility.LIZIZ.getApplication().getTopActivity()) == null) {
                contextLJ = C1740710vI2.LIZJ();
            }
            SpannableString spannableString = new SpannableString(c1717110ufy2.LIZIZ());
            List<C1717130ug0> listLIZLLL = c1717110ufy2.LIZLLL();
            if (listLIZLLL != null) {
                for (C1717130ug0 c1717130ug0 : listLIZLLL) {
                    Range rangeLIZJ = c1717130ug0.LIZJ();
                    if (rangeLIZJ != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1717130ug0, rangeLIZJ.getFrom(), rangeLIZJ.getTo(), 33);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, C1717130ug0.LJFF(contextLJ), rangeLIZJ.getFrom(), rangeLIZJ.getTo(), 33);
                        if (c1717130ug0.LJI() && (IMGroupAIDoubleFuncSetting.LIZ() & 8) == 8 && (strLIZLLL = c1717130ug0.LIZLLL()) != null && StringsKt__StringsJVMKt.endsWith$default(strLIZLLL, " ", false, 2, null) && (centerImageSpanLIZ = C1747050vSG.LIZ(contextLJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJ, R.color.__res_0x7f0601f2), 12, false, false)) != null) {
                            int to = rangeLIZJ.getTo() - 1;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, centerImageSpanLIZ, to, to + 1, 33);
                        }
                    }
                }
            }
            C1717210ug8 c1717210ug8LJFF = c1717110ufy2.LJFF();
            if (c1717210ug8LJFF != null && (rangeLIZ = c1717210ug8LJFF.LIZ()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1717210ug8LJFF, rangeLIZ.getFrom(), rangeLIZ.getTo(), 33);
            }
            C1717200ug7 c1717200ug7LIZ = c1717110ufy2.LIZ();
            if (c1717200ug7LIZ != null && (rangeLIZIZ2 = c1717200ug7LIZ.LIZIZ()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, C1717200ug7.LIZJ(contextLJ), rangeLIZIZ2.getFrom(), rangeLIZIZ2.getTo(), 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1717200ug7LIZ, rangeLIZIZ2.getFrom(), rangeLIZIZ2.getTo(), 33);
            }
            C1717220ug9 c1717220ug9LJ = c1717110ufy2.LJ();
            if (c1717220ug9LJ != null && (rangeLIZIZ = c1717220ug9LJ.LIZIZ()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c1717220ug9LJ, rangeLIZIZ.getFrom(), rangeLIZIZ.getTo(), 33);
            }
            return new C1716740ufN(spannableString, c1717110ufy2.LIZJ());
        }
        return new C1716740ufN(new SpannableString(""), c1717110ufy2.LIZJ());
    }
}
