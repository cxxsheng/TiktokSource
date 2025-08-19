package com.bytedance.android.live.effect.utils;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.effect.api.IMiddlewareEffectService;
import com.bytedance.android.live.effect.api.IMiddlewareLiveEffectService;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.effect.sticker.ILiveStickerUtilsService;
import com.bytedance.android.live.pushstream.IEffectPerfToolsHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.effectmanager.EffectManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class EffectHelperKt {
    public static final ILiveStickerUtilsService liveStickerUtils() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveStickerUtilsService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (ILiveStickerUtilsService) iServiceLJIIJ;
    }

    public static final IEffectPerfToolsHelper perfToolHelper() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IEffectPerfToolsHelper.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IEffectPerfToolsHelper) iServiceLJIIJ;
    }

    public static final EffectManager effectManager(LiveEffectContextFactoryType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ((IMiddlewareEffectService) ServiceManager.LJIIJ(IMiddlewareEffectService.class)).effectContext(type).getEffectManager();
    }

    public static final IMiddlewareLiveEffectService effectService(LiveEffectContextFactoryType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return ((IMiddlewareEffectService) ServiceManager.LJIIJ(IMiddlewareEffectService.class)).effectContext(type).getEffectService();
    }
}
