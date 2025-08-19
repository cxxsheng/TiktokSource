package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.bottom.constants.ReadingBarSceneSwitchAB;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("article_anchor_bar_abtest")
/* renamed from: X.01Ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C349101Ha {
    public static final C349101Ha LIZ = new C349101Ha();

    @JvmStatic
    public static final boolean LIZ(String eventType) {
        int[] iArr;
        Integer num;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        ReadingBarSceneSwitchAB.LIZ.getClass();
        try {
            iArr = (int[]) ABManager.getInstance().getValue(true, "reading_bar_scenes", 31744, int[].class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.bot.con51.rea45", "gva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (iArr == null) {
            iArr = ReadingBarSceneSwitchAB.ONLY_RECOMMEND;
        }
        if (!ArraysKt___ArraysKt.contains(iArr, 0) && ((num = ReadingBarSceneSwitchAB.LIZIZ.get(eventType)) == null || !ArraysKt___ArraysKt.contains(iArr, num.intValue()))) {
            return false;
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(1, 2, 3);
        LIZ.getClass();
        return listMutableListOf.contains(Integer.valueOf(ABManager.getInstance().getIntValue(true, "article_anchor_bar_abtest", 31744, 1)));
    }
}
