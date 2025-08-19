package com.bytedance.android.anniex.lite.utils;

import android.net.Uri;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXLuckyPropsProvider extends IAnnieXBizPropsProvider {
    public final ILynxGlobalConfigService a = (ILynxGlobalConfigService) ServiceCenter.Companion.instance().get("BDUG_BID", ILynxGlobalConfigService.class);

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider
    public final Map<String, Object> LIZIZ(KitType kitType, String bid, Uri uri) {
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(Uri.class, uri);
        ILynxGlobalConfigService iLynxGlobalConfigService = this.a;
        if (iLynxGlobalConfigService != null) {
            Map<String, Object> constants = iLynxGlobalConfigService.getConstants(contextProviderFactory);
            if (constants == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return constants;
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
