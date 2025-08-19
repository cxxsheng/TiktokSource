package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0SvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740950SvC {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 220, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 51, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    public static int LIZ(C738060SqX textStickerKeva) {
        Intrinsics.checkNotNullParameter(textStickerKeva, "textStickerKeva");
        int iLIZLLL = textStickerKeva.LIZLLL();
        int i = LIZ;
        if (iLIZLLL >= i) {
            return LIZIZ + iLIZLLL;
        }
        return i;
    }

    public static int LIZIZ(Context context, C738060SqX textStickerKeva, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textStickerKeva, "textStickerKeva");
        int i2 = 0;
        if (C0SIO.LIZ()) {
            int iLIZ = LIZ(textStickerKeva) + LIZLLL;
            if (z) {
                i2 = LIZJ;
            }
            return iLIZ + i2;
        }
        int iLIZ2 = LIZ(textStickerKeva);
        if (z) {
            i = LIZJ;
        } else {
            i = LIZLLL;
        }
        return iLIZ2 + i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C767190TwQ LIZJ(Context context, InfiniWindowsPreviewApi previewApi, CreationData creationData, C738060SqX textStickerKeva) {
        float fLJI;
        int originWidthOnSurface;
        int originalHeightOnSurface;
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(textStickerKeva, "textStickerKeva");
        InterfaceC741680SwN interfaceC741680SwNR5 = previewApi.r5();
        PreviewRenderInfo previewInfo = interfaceC741680SwNR5.getEditor().LJIIJ().LJJIII().getPreviewInfo();
        Pair pairLIZIZ = C2276561Dwx.LIZIZ(creationData);
        if (C0SIO.LIZ()) {
            fLJI = C706770RhA.LJI(context) / C706770RhA.LJIIIZ(context);
        } else {
            fLJI = 1.7777778f;
        }
        boolean zLLLZ = CreationReviewerExtKt.LLLZ(creationData);
        if (interfaceC741680SwNR5.LJJIIZ() && !zLLLZ) {
            originWidthOnSurface = interfaceC741680SwNR5.getData().getSyntheticData().getCanvasWidthOnSurface();
            originalHeightOnSurface = (int) (interfaceC741680SwNR5.getData().getSyntheticData().getCanvasWidthOnSurface() * fLJI);
        } else if (InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwNR5.getData())) {
            originWidthOnSurface = interfaceC741680SwNR5.getData().getSyntheticData().getCanvasWidthOnSurface();
            originalHeightOnSurface = interfaceC741680SwNR5.getData().getSyntheticData().getCanvasHeightOnSurface();
        } else {
            originWidthOnSurface = previewInfo.getOriginWidthOnSurface();
            originalHeightOnSurface = previewInfo.getOriginalHeightOnSurface();
        }
        int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
        if (zLLLZ) {
            C736770SoS c736770SoS = (C736770SoS) previewApi.f9().getValue();
            if (c736770SoS != null) {
                i2 = c736770SoS.LIZIZ;
            } else {
                i2 = 0;
            }
            C736770SoS c736770SoS2 = (C736770SoS) previewApi.f9().getValue();
            if (c736770SoS2 != null) {
                i3 = c736770SoS2.LIZLLL;
            } else {
                i3 = 0;
            }
            i = i2 - i3;
        } else {
            i = 0;
        }
        int iLJI = (C706770RhA.LJI(context) - LIZIZ(context, new C738060SqX(), true)) - i;
        int iLIZIZ = LIZIZ(context, textStickerKeva, true);
        int iIntValue2 = ((Number) pairLIZIZ.getSecond()).intValue();
        float f3 = iLJI;
        float f4 = iIntValue2;
        float f5 = f3 / f4;
        float f6 = originalHeightOnSurface;
        float f7 = f3 / f6;
        float f8 = iIntValue;
        float f9 = originWidthOnSurface;
        float f10 = f8 / f9;
        float f11 = f9 / f6;
        float f12 = f8 / f3;
        if (f11 <= f12) {
            f = f7;
        } else {
            f = f10;
        }
        if (f < 1.0f) {
            f2 = f5;
            if (f5 < f) {
                f5 = f;
            }
        } else {
            f2 = f5;
            f5 = 1.0001f;
        }
        float f13 = 1.0f - f5;
        float f14 = 2;
        float f15 = (f4 * f13) / f14;
        float f16 = ((iIntValue2 - originalHeightOnSurface) * f5) / f14;
        float f17 = (f3 - (f6 * f5)) / f14;
        float f18 = 0;
        int i4 = (int) (((f15 + f16) - f18) - f17);
        int i5 = (int) ((f18 + f17) - f16);
        int i6 = (int) ((f8 * f13) / f14);
        C0S6T c0s6t = C0S6T.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sourceWidth:");
        sb.append(originWidthOnSurface);
        sb.append(":sourceHeight:");
        sb.append(originalHeightOnSurface);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("previewWidth:");
        sb2.append(iIntValue);
        sb2.append(":previewHeight:");
        sb2.append(iLJI);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("contentRatio:");
        sb3.append(f11);
        sb3.append(":previewRatio:");
        sb3.append(f12);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("previewTopMargin:");
        sb4.append(0);
        sb4.append(":previewBottomMargin:");
        sb4.append(iLIZIZ);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("scaleW:");
        sb5.append(f10);
        sb5.append(":scaleH:");
        sb5.append(f7);
        sb5.append(":realScale:");
        sb5.append(f);
        sb5.append(":defaultScale:");
        sb5.append(f2);
        sb5.append(":targetScale:");
        sb5.append(f5);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("surfaceViewHeight:");
        sb6.append(iIntValue2);
        sb6.append(":transY1:");
        sb6.append(f15);
        sb6.append(":transY2:");
        sb6.append(f16);
        sb6.append(":transY3:");
        sb6.append(f17);
        sb6.append(":targetTransY:");
        sb6.append(i4);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("realTopMargin:");
        sb7.append(i5);
        C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb7));
        if (!StickerHelpBoxBtnOpt.LIZ() && f5 != 1.0f && f5 != 0.0f) {
            BaseSticker.I = (1 / f5) * MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return new C767190TwQ(false, i5, iLIZIZ, 0L, UIAreaManagerReason.PreviewScale, true, f5, i4, i6, false, false, false, 0, false, false, null, 261632);
    }
}
