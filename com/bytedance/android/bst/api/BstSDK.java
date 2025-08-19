package com.bytedance.android.bst.api;

import X.C1F28;
import X.C1F2E;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.bst.api.ab.EmptyBstAbPageControlService;
import com.bytedance.android.bst.api.ab.IBstAbPageControl;
import com.bytedance.android.bst.api.claymore.ClayMoreInjects;
import com.bytedance.android.bst.api.config.PageConfig;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.api.lynx.LynxInjectData;
import com.bytedance.android.btm.api.claymore.ClaymoreServiceLoaderKt;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BstSDK {
    public static final BstSDK INSTANCE = new BstSDK();
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    @Deprecated(message = "已废弃，请勿使用", replaceWith = @ReplaceWith(expression = "无可替代接口", imports = {}))
    @JvmStatic
    public static final IBstAbPageControl getABPageControl() {
        IBstAbPageControl iBstAbPageControl = (IBstAbPageControl) ClaymoreServiceLoaderKt.load(IBstAbPageControl.class);
        if (iBstAbPageControl == null) {
            return new EmptyBstAbPageControlService();
        }
        return iBstAbPageControl;
    }

    public static final synchronized C1F2E LIZIZ() {
        C1F2E c1f2e;
        if (!LIZIZ) {
            if (LIZ) {
                ExtKt.bstLog("BstSDK", "use lazy inject");
                ClayMoreInjects.LIZIZ();
            } else {
                ExtKt.bstLog("BstSDK", "use normal inject");
                ClayMoreInjects.LIZ();
            }
            LIZIZ = true;
        }
        c1f2e = (C1F2E) ClaymoreServiceLoaderKt.load(C1F2E.class);
        if (c1f2e == null) {
            c1f2e = C1F28.LIZIZ;
        }
        return c1f2e;
    }

    @Deprecated(message = "已废弃，请勿使用", replaceWith = @ReplaceWith(expression = "无替代接口", imports = {}))
    @JvmStatic
    public static final void LIZ(View view) {
        LIZIZ().forbidBubble(view);
    }

    public final void autoShowTrack(BstItem bstItem) {
        LIZIZ().autoShowTrack(bstItem);
    }

    public final void clickTrack(BstItem bstItem) {
        LIZIZ().clickTrack(bstItem);
    }

    @JvmStatic
    public static final String getBstTag(String str) {
        return LIZIZ().getBstTag(str);
    }

    @Deprecated(message = "已废弃，请勿使用", replaceWith = @ReplaceWith(expression = "autoShowTrack", imports = {}))
    @JvmStatic
    public static final void bindView(BstBindItem bstBindItem) {
        BaseBstModel baseBstModel = bstBindItem.LIZ;
        if (baseBstModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
        }
        LIZIZ().bindView(bstBindItem.LJII, bstBindItem.LJIIIIZZ, baseBstModel, bstBindItem, bstBindItem.LIZIZ);
    }

    @JvmStatic
    public static final void clearViewStatusCache(View view, int i) {
        LIZIZ().clearViewStatusCache(view, i);
    }

    @JvmStatic
    public static final void configPage(Activity activity, PageConfig pageConfig) {
        LIZIZ().configPage(activity, pageConfig);
    }

    @Deprecated(message = "已废弃，请勿使用", replaceWith = @ReplaceWith(expression = "trackClick", imports = {}))
    @JvmStatic
    public static final void trackClick(BtmItemBuilder btmItemBuilder, BaseBstModel baseBstModel) {
        LIZIZ().trackClick(btmItemBuilder, baseBstModel);
    }

    @JvmStatic
    public static final LynxInjectData createLynxInjectRawData(View view, Object obj) {
        if (ExtKt.getActivity(view) == null) {
            ExtKt.LIZJ("BstSDK", AFLambdaS348S0000000_50.get$arr$(19));
            return null;
        }
        return LIZIZ().createLynxInjectRawData(obj);
    }

    @Deprecated(message = "已废弃，请勿使用", replaceWith = @ReplaceWith(expression = "无替代接口", imports = {}))
    @JvmStatic
    public static final void sendEvent(View view, String str) {
        LIZIZ().sendEvent(view, str, new LinkedHashMap(), false, null, null);
    }

    @Deprecated(message = "已废弃，请勿使用", replaceWith = @ReplaceWith(expression = "无替代接口", imports = {}))
    @JvmStatic
    public static final void sendEvent(View view, String str, Map<String, ? extends Object> map, boolean z) {
        LIZIZ().sendEvent(view, str, map, z, null, null);
    }
}
