package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.text.TextBackgroundConfigSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0REl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696720REl {
    public static final C696720REl LJ = new C696720REl();
    public final List<C696660REf> LIZ;
    public int LIZIZ;
    public int LIZJ = -1;
    public final List<C696660REf> LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(LIZIZ("#FFF4C95C", "#FFEB5A54"), LIZIZ("#FF55CAD2", "#FF2BC731"), LIZIZ("#FFAD64F6", "#FF3881E5"), LIZIZ("#FFE1E5E3", "#FF97A5CB"), LIZIZ("#FF1E1E1E", "#FF1E1E1E"));

    public final C696660REf LIZJ() {
        if (this.LIZIZ >= this.LIZ.size()) {
            this.LIZIZ = 0;
        }
        return this.LIZ.get(RangesKt___RangesKt.coerceAtMost(this.LIZIZ, r2.size() - 1));
    }

    public C696720REl() {
        TextBackgroundConfigSetting.TextBackgroundConfig[] textBackgroundConfigArr;
        String str;
        boolean zBooleanValue;
        int length;
        List<String> urlList;
        try {
            textBackgroundConfigArr = (TextBackgroundConfigSetting.TextBackgroundConfig[]) SettingsManager.getInstance().getValue("text_record_mode_backgrounds", TextBackgroundConfigSetting.TextBackgroundConfig[].class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tex.tex53", "gtebacon", "java/lang/Exception", ProfileManager.VERSION);
            textBackgroundConfigArr = null;
        }
        this.LIZ = new ArrayList();
        if (textBackgroundConfigArr != null && textBackgroundConfigArr.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(textBackgroundConfigArr);
            while (it.hasNext()) {
                TextBackgroundConfigSetting.TextBackgroundConfig textBackgroundConfig = (TextBackgroundConfigSetting.TextBackgroundConfig) it.next();
                List<C696660REf> list = this.LIZ;
                int iLIZ = LIZ(textBackgroundConfig.getFontColor());
                int iLIZ2 = LIZ(textBackgroundConfig.getHintColor());
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.tex.tex17", "con1d", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (textBackgroundConfig.getBgImageUrls() != null && (urlList = textBackgroundConfig.getBgImageUrls().getUrlList()) != null) {
                    str = urlList.get(0);
                } else {
                    str = null;
                }
                try {
                    Boolean boolIsColorBg = textBackgroundConfig.isColorBg();
                    if (boolIsColorBg != null) {
                        zBooleanValue = boolIsColorBg.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fa.tex.tex17", "con1d", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    zBooleanValue = true;
                }
                String[] bgColors = textBackgroundConfig.getBgColors();
                if (bgColors != null) {
                    length = bgColors.length;
                } else {
                    length = 0;
                }
                int[] iArr = new int[length];
                if (length != 0) {
                    try {
                        String[] bgColors2 = textBackgroundConfig.getBgColors();
                        Intrinsics.checkNotNull(bgColors2);
                        int length2 = bgColors2.length;
                        for (int i = 0; i < length2; i++) {
                            iArr[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringsKt__StringsJVMKt.replace$default(textBackgroundConfig.getBgColors()[i], "0x", "#", false, 4, (Object) null));
                        }
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.fa.tex.tex17", "con1d", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                    }
                }
                list.add(new C696660REf(iLIZ, iLIZ2, str, zBooleanValue, iArr));
            }
            return;
        }
        this.LIZ = this.LIZLLL;
    }

    public static int LIZ(String str) {
        String strReplace$default;
        try {
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    strReplace$default = null;
                } else {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "0x", "#", false, 4, (Object) null);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strReplace$default);
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.tex.tex17", "con1str2coltint3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return -1;
        }
    }

    public static C696660REf LIZIZ(String str, String str2) {
        return new C696660REf(-1, -1, null, true, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2)});
    }
}
