package X;

import android.content.res.Resources;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpExp;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewRouteExp;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1DgX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266381DgX {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZLLL(Aweme aweme) {
        if (((Boolean) JxLandscapeMoveUpExp.LIZIZ.getValue()).booleanValue()) {
            return ((Number) JxLandscapeMoveUpExp.LIZ.getValue()).floatValue();
        }
        ILongVideoPlusService.LIZ.getClass();
        if (ILongVideoPlusService.Companion.LIZ().LIZIZ(aweme)) {
            return ILongVideoPlusService.Companion.LIZ().LJ().LIZLLL();
        }
        return 3.28f;
    }

    public static int LIZIZ(int i, int i2) throws Resources.NotFoundException {
        int iRoundToInt;
        if (i > 0 && i2 > 0) {
            int iRoundToInt2 = i2 - i;
            if (C14HE.LJIIJJI() == 0) {
                iRoundToInt2 -= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                iRoundToInt = ScreenUtils.getStatusBarHeight();
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            return (iRoundToInt2 - iRoundToInt) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return 0;
    }

    public static boolean LIZJ(Aweme aweme, String str) {
        ILongVideoPlusService.LIZ.getClass();
        if (ILongVideoPlusService.Companion.LIZ().LIZIZ(aweme)) {
            return true;
        }
        if (LongerVideoSizeUtils.LIZ(aweme)) {
            return false;
        }
        if (aweme != null && (aweme.isStory() || aweme.isFamiliarGroup())) {
            return false;
        }
        if (Intrinsics.areEqual(str, "homepage_mediumvideo") && MLChannelNewRouteExp.LIZ()) {
            C1670630tT0.LIZ.getClass();
            if (C1670630tT0.LIZJ(aweme) && MLChannelNewRouteExp.LJI) {
                return true;
            }
            return false;
        }
        C1670630tT0.LIZ.getClass();
        return C1670630tT0.LIZJ(aweme);
    }

    public static int LIZ(String str, int i, int i2, Aweme aweme) {
        String nickname;
        if (str == null || aweme == null || i <= 0 || i2 <= 0 || !LIZJ(aweme, str)) {
            return 0;
        }
        float f = i2;
        int i3 = (int) ((f / 2.0f) - (i / 2.0f));
        int iLIZLLL = ((int) ((f * LIZLLL(aweme)) / 100)) + i3;
        int iLIZIZ = LIZIZ(i, i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottomMargin = ");
        sb.append(iLIZLLL);
        sb.append(", defaultMargin = ");
        sb.append(i3);
        sb.append(", height = ");
        sb.append(i);
        sb.append(", parentHeight = ");
        sb.append(i2);
        sb.append(", maxBottomMargin = ");
        sb.append(iLIZIZ);
        sb.append(", ");
        User author = aweme.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        return Math.min(iLIZLLL, iLIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJ(final int r11, final int r12, final android.view.View r13, final com.ss.android.ugc.aweme.feed.model.Aweme r14, final java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2266381DgX.LJ(int, int, android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):int");
    }
}
