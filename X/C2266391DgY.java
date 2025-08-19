package X;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeCalcParamExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeJxMoveUpCalcOptExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeRelativePositionCalcExp;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1DgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266391DgY {
    public static final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((C816700Vu5) LandscapeCalcParamExp.LIZIZ.getValue()).LIZ();
    }

    public static final boolean LJFF(View view, Aweme aweme) {
        boolean z;
        boolean z2;
        Video video;
        if (aweme != null && (video = aweme.getVideo()) != null && (video.getHeight() * 1.0f) / video.getWidth() == 0.5625f) {
            z = true;
        } else {
            z = false;
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("jx_landscape_calc_params", 1).getInt("interaction_top", -1) != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (view != null && view.getContext() != null && z && z2) {
            return true;
        }
        return false;
    }

    public static final int LIZIZ(int i, int i2, int i3, int i4, Aweme aweme) throws Resources.NotFoundException {
        String nickname;
        User author;
        User author2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jxAbsoluteCalcVideoBottom, ");
        String nickname2 = null;
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        LJ(StringBuilderCache.release(sb));
        float f = i;
        int i5 = (int) ((f / 2.0f) - (i2 / 2.0f));
        int iLIZLLL = ((int) ((f * C2266381DgX.LIZLLL(aweme)) / 100)) + i5;
        int iLIZIZ = C2266381DgX.LIZIZ(i2, i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("viewPagerHeight = ");
        sb2.append(i);
        sb2.append(", bottomMargin = ");
        sb2.append(iLIZLLL);
        sb2.append(", defaultMargin = ");
        sb2.append(i5);
        sb2.append(", height = ");
        sb2.append(i2);
        sb2.append(", parentHeight = ");
        sb2.append(i3);
        sb2.append(", maxBottomMargin = ");
        sb2.append(iLIZIZ);
        sb2.append(", currentBottom= ");
        sb2.append(i4);
        sb2.append(", ");
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname2 = author.getNickname();
        }
        sb2.append(nickname2);
        LJ(StringBuilderCache.release(sb2));
        int iMin = Math.min(iLIZLLL, iLIZIZ);
        if (((Boolean) LandscapeJxMoveUpCalcOptExp.LIZ.getValue()).booleanValue()) {
            return Math.max(i4, iMin);
        }
        return iMin;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZJ(int r16, int r17, android.view.View r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2266391DgY.LIZJ(int, int, android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):int");
    }

    public static final void LIZLLL(View view, int i, int i2, int i3, int i4) {
        Context context;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        Context context2;
        int screenWidth = i3;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("jx_landscape_calc_params", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        C2266421Dgb c2266421DgbLIZ = LandscapeRelativePositionCalcExp.LIZ();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c2266421DgbLIZ.LIZIZ() - c2266421DgbLIZ.LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (view != null && (context2 = view.getContext()) != null) {
            screenWidth = (int) (((UIUtils.getScreenWidth(context2) * 1.0f) * 9.0f) / 16.0f);
        }
        int i5 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("interaction_top", -1);
        if (view != null && (context = view.getContext()) != null) {
            float f = screenWidth / 2.0f;
            float f2 = i + f;
            int i6 = (i + screenWidth) - (i4 - iRoundToInt);
            float f3 = i5 - i;
            float f4 = i2 + f;
            float f5 = iRoundToInt - (f4 - (screenWidth / 2));
            float f6 = i5 - i2;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("status_bar_height", DuxUnitExtensionKt.LIZ(Integer.valueOf(UIUtils.getStatusBarHeight(context))));
            eventMapBuilderNewBuilder.appendParam("screen_height", DuxUnitExtensionKt.LIZ(Integer.valueOf(UIUtils.getScreenHeight(context))));
            eventMapBuilderNewBuilder.appendParam("screen_width", DuxUnitExtensionKt.LIZ(Integer.valueOf(UIUtils.getScreenWidth(context))));
            eventMapBuilderNewBuilder.appendParam("android_dpi", UIUtils.getDpi(context));
            eventMapBuilderNewBuilder.appendParam("interactive_height", DuxUnitExtensionKt.LIZ(Integer.valueOf(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("interaction_top", -1))));
            eventMapBuilderNewBuilder.appendParam("danmaku_max_y", c2266421DgbLIZ.LIZIZ() - c2266421DgbLIZ.LIZJ());
            eventMapBuilderNewBuilder.appendParam("absolute_video_mid_y", DuxUnitExtensionKt.LIZ(Float.valueOf(f2)));
            float f7 = i4;
            eventMapBuilderNewBuilder.appendParam("absolute_video_mid_y_pct", Float.valueOf(f2 / f7));
            if (f3 > 0.0f) {
                objValueOf = Integer.valueOf(DuxUnitExtensionKt.LIZ(Float.valueOf(f3)));
            } else {
                objValueOf = Float.valueOf(0.0f);
            }
            eventMapBuilderNewBuilder.appendParam("absolute_interaction_overlap", objValueOf);
            if (i6 > 0) {
                objValueOf2 = Integer.valueOf(DuxUnitExtensionKt.LIZ(Float.valueOf(i6)));
            } else {
                objValueOf2 = Float.valueOf(0.0f);
            }
            eventMapBuilderNewBuilder.appendParam("absolute_danmaku_overlap", objValueOf2);
            eventMapBuilderNewBuilder.appendParam("relative_video_mid_y", DuxUnitExtensionKt.LIZ(Float.valueOf(f4)));
            eventMapBuilderNewBuilder.appendParam("relative_video_mid_y_pct", Float.valueOf(f4 / f7));
            if (f6 > 0.0f) {
                objValueOf3 = Integer.valueOf(DuxUnitExtensionKt.LIZ(Float.valueOf(f6)));
            } else {
                objValueOf3 = Float.valueOf(0.0f);
            }
            eventMapBuilderNewBuilder.appendParam("relative_interaction_overlap", objValueOf3);
            if (f5 > 0.0f) {
                objValueOf4 = Integer.valueOf(DuxUnitExtensionKt.LIZ(Float.valueOf(f5)));
            } else {
                objValueOf4 = Float.valueOf(0.0f);
            }
            eventMapBuilderNewBuilder.appendParam("relative_danmaku_overlap", objValueOf4);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_move_up_strategy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.utils.LandscapeVideoLowestStategyUtilKt", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.utils.LandscapeVideoLowestStategyUtilKt", "mobOverlayHeightOnce", "(IILandroid/view/View;II)V", ProfileManager.VERSION);
        }
    }

    public static final float LIZ(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        float fCoerceIn;
        boolean z;
        float f10 = 1;
        float f11 = (f10 - f7) * f;
        float f12 = f5 / 2;
        float f13 = f11 + f12;
        float f14 = (f10 - f8) * f;
        float f15 = (f10 - f9) * f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("idealCenterY = ");
        sb.append(f11);
        sb.append(", topMost = ");
        sb.append(f14);
        sb.append(", bottomMost = ");
        sb.append(f15);
        LJ(StringBuilderCache.release(sb));
        float f16 = (f11 - f12) - f3;
        if (f16 < f2) {
            fCoerceIn = RangesKt___RangesKt.coerceIn((f2 - f16) + f11, f14, f15);
        } else {
            float f17 = f - f13;
            if (f4 - f17 > 0.0f) {
                fCoerceIn = RangesKt___RangesKt.coerceIn(f11 - ((0 + f4) - f17), Math.max(f2 + f3 + f12, f14), f15);
            } else {
                fCoerceIn = f11;
            }
        }
        float f18 = f4 - (f - (fCoerceIn + f12));
        if (f18 >= 0.0f && f18 < f6) {
            float f19 = fCoerceIn - f18;
            float f20 = f19 - f6;
            float f21 = f19 + f6;
            if (Math.max(f2 + f3 + f12, f14) <= f20 && f20 <= f15) {
                fCoerceIn = f20;
            } else {
                fCoerceIn = Math.min(f21, f15);
            }
        }
        float f22 = f12 + fCoerceIn;
        if (f14 <= fCoerceIn && fCoerceIn <= f15) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            EnsureManager.ensureNotReachHere("landscape bottom relative strategy hit condition 1", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("topMost", String.valueOf(f14)), TuplesKt.to("bottomMost", String.valueOf(f15)), TuplesKt.to("idealCenterY", String.valueOf(fCoerceIn))));
        } else {
            f11 = fCoerceIn;
        }
        float f23 = f - f22;
        float f24 = f4 - f23;
        if (f24 >= 0.0f && f24 < f6) {
            EnsureManager.ensureNotReachHere("landscape bottom relative strategy hit condition 2", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("iHeight", String.valueOf(f4)), TuplesKt.to("idealBottom", String.valueOf(f23)), TuplesKt.to("iOverlapRange", String.valueOf(f6))));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("return idealCenterY = ");
        sb2.append(f11);
        sb2.append(" percentage = ");
        sb2.append(f10 - ((1.0f * f11) / f));
        LJ(StringBuilderCache.release(sb2));
        return f11;
    }
}
