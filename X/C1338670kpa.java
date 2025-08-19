package X;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractStickerCheckUtils;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.flashmob.FeedInteractStickerDefaultArea;
import com.ss.android.ugc.aweme.setting.StickerContainerOptResize;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.StickerAttrStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338670kpa {
    public static final StickerAttrStruct LIZJ(InteractStickerStruct interactStickerStruct) {
        if (interactStickerStruct == null) {
            return null;
        }
        try {
            return (StickerAttrStruct) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), interactStickerStruct.getAttr(), StickerAttrStruct.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.int51", "getStickerAttr", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final float LIZ(float f) {
        int i;
        float scaleMin = C739420Ssj.LIZ().getScaleMin();
        int i2 = 1;
        if (scaleMin > 0.0f && f < scaleMin) {
            i = 1;
        } else {
            scaleMin = f;
            i = 0;
        }
        float scaleMax = C739420Ssj.LIZ().getScaleMax();
        if (scaleMax > 0.0f && f > scaleMax) {
            scaleMin = scaleMax;
        } else {
            i2 = 0;
        }
        InteractStickerCheckUtils.INSTANCE.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("over_min", i);
        eventMapBuilderNewBuilder.appendParam("over_max", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flash_mob_feed_check_scale", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "mobFlashMobFeedCheckScale", "(ZZ)V", "0");
        return scaleMin;
    }

    public static final void LIZIZ(View view, InteractStickerContainer container, Integer num) {
        int iIntValue;
        Object parent;
        float x;
        Object parent2;
        float y;
        int i;
        float f;
        int i2;
        float f2;
        int i3;
        int i4;
        View view2;
        View view3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZIZ = C1501905na.LIZIZ(8);
        int iLIZ = C1501905na.LIZ(new FeedInteractStickerDefaultArea().getLeftMargin());
        int iLIZ2 = C1501905na.LIZ(new FeedInteractStickerDefaultArea().getTopMargin());
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int iLIZIZ2 = iLIZ2 + C1501905na.LIZIZ(iIntValue);
        int iLIZ3 = C1501905na.LIZ(new FeedInteractStickerDefaultArea().getRightMargin());
        int iLIZ4 = C1501905na.LIZ(new FeedInteractStickerDefaultArea().getBottomMargin());
        int i5 = view.getResources().getDisplayMetrics().widthPixels;
        int i6 = view.getResources().getDisplayMetrics().heightPixels;
        float f3 = 0.0f;
        float width = view.getWidth();
        float height = view.getHeight();
        float[] fArr = {0.0f, 0.0f, width, 0.0f, 0.0f, height, width, height};
        new Matrix(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view)).mapPoints(fArr);
        float f4 = i5;
        float f5 = i6;
        float f6 = f4;
        float f7 = f5;
        float f8 = 0.0f;
        int i7 = 0;
        do {
            int i8 = i7 * 2;
            float f9 = fArr[i8];
            if (f9 < f6) {
                f6 = f9;
            }
            if (f9 > f3) {
                f3 = f9;
            }
            float f10 = fArr[i8 + 1];
            if (f10 < f7) {
                f7 = f10;
            }
            if (f10 > f8) {
                f8 = f10;
            }
            i7++;
        } while (i7 < 4);
        ViewParent parent3 = container.getParent();
        if (parent3 != null) {
            parent = parent3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view3 = (View) parent) != null) {
            x = view3.getX();
        } else {
            x = 0.0f;
        }
        ViewParent parent4 = container.getParent();
        if (parent4 != null) {
            parent2 = parent4.getParent();
        } else {
            parent2 = null;
        }
        if ((parent2 instanceof View) && (view2 = (View) parent2) != null) {
            y = view2.getY();
        } else {
            y = 0.0f;
        }
        if (StickerContainerOptResize.isOpen()) {
            x = container.getX();
            y = container.getY();
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerUtils.kt: checkViewInScreen] sticker position, 计算offset, offsetX=");
        sb.append(x);
        sb.append(", offsetY=");
        sb.append(y);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        if (f6 + x < iLIZIZ) {
            f = (iLIZ - f6) - x;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[InteractStickerUtils.kt: checkViewInScreen] sticker position, 左边超出, dx=");
            sb2.append(f);
            sb2.append(", left=");
            sb2.append(f6);
            sb2.append(", offsetX=");
            sb2.append(x);
            sb2.append(", minLeft=");
            sb2.append(iLIZIZ);
            sb2.append(", defaultLeft=");
            sb2.append(iLIZ);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb2));
            i = 1;
        } else {
            i = 0;
            f = 0.0f;
        }
        float f11 = iLIZIZ2;
        if (f7 + y < f11) {
            f2 = (f11 - f7) - y;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[InteractStickerUtils.kt: checkViewInScreen] sticker position, 上边超出, dy=");
            sb3.append(f2);
            sb3.append(", top=");
            sb3.append(f7);
            sb3.append(", offsetY=");
            sb3.append(y);
            sb3.append(", minTop=");
            sb3.append(iLIZIZ2);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb3));
            i2 = 1;
        } else {
            i2 = 0;
            f2 = 0.0f;
        }
        float f12 = x + f3;
        if (f4 - f12 < iLIZ3) {
            f = (i5 - iLIZ3) - f12;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[InteractStickerUtils.kt: checkViewInScreen] sticker position, 右边超出, dx=");
            sb4.append(f);
            sb4.append(", right=");
            sb4.append(f3);
            sb4.append(", offsetY=");
            sb4.append(y);
            sb4.append(", minRight=");
            sb4.append(iLIZ3);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb4));
            i3 = 1;
        } else {
            i3 = 0;
        }
        float f13 = f8 + y;
        if (f5 - f13 < iLIZ4) {
            f2 = (i6 - iLIZ4) - f13;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[InteractStickerUtils.kt: checkViewInScreen] sticker position, 下边超出, dy=");
            sb5.append(f2);
            sb5.append(", bottom=");
            sb5.append(f8);
            sb5.append(", offsetY=");
            sb5.append(y);
            sb5.append(", minBottom=");
            sb5.append(iLIZ4);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb5));
            i4 = 1;
        } else {
            i4 = 0;
        }
        if (i != 0 && i3 != 0) {
            view.setRotation(0.0f);
            view.setScaleX(0.8f);
            view.setScaleY(0.8f);
            view.setX(iLIZ);
            view.setY(f11);
            ToolsLogUtil.i(c418520GMl, "[InteractStickerUtils.kt: checkViewInScreen] sticker position, 左右都超出，则恢复左上角默认位置");
        } else {
            view.setTranslationX(view.getTranslationX() + f);
            view.setTranslationY(view.getTranslationY() + f2);
        }
        if (view instanceof FlashMobInteractCommonStickerView) {
            InteractStickerCheckUtils.INSTANCE.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("over_left", i);
            eventMapBuilderNewBuilder.appendParam("over_top", i2);
            eventMapBuilderNewBuilder.appendParam("over_right", i3);
            eventMapBuilderNewBuilder.appendParam("over_bottom", i4);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("FLASH_MOB_FEED_POSITON_OVER_SAFE", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "mobFlashMobFeedCheckPosition", "(ZZZZ)V", "0");
        }
    }
}
