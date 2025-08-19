package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.experiment.FeedVideoBottomChapterSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672480tVz {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final Map<String, Boolean> LIZJ = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:162:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r17) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1672480tVz.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static boolean LIZ(Aweme aweme, String str) {
        List<ChapterInfo> list;
        if (aweme == null) {
            return false;
        }
        C19UD.LIZ.getClass();
        if ((!C19UD.LJI(aweme) && (aweme.chapterType != 1 || (list = aweme.chapterList) == null || list.isEmpty())) || !LongerVideoSizeUtils.isHorizontal(aweme)) {
            return false;
        }
        C1672490tW0 c1672490tW0 = (C1672490tW0) FeedVideoBottomChapterSettings.LIZIZ.getValue();
        if (!c1672490tW0.LIZ()) {
            return false;
        }
        if (Intrinsics.areEqual(str, "always_show")) {
            return true;
        }
        return ArraysKt___ArraysKt.contains(c1672490tW0.LIZIZ(), str);
    }
}
