package com.bytedance.android.livesdk.gift.banner;

import X.C1486800ogV;
import X.C1519305qO;
import X.C17AI;
import X.InterfaceC1486810ogW;
import X.InterfaceC824070WEg;
import android.content.Context;
import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BannerGiftHelperKt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, IBannerInRoom banner, Map map) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        if (context == null) {
            return;
        }
        int actionType = banner.getActionType();
        int i = 1;
        if (actionType != 1) {
            if (actionType != 2) {
                if (actionType != 3) {
                    UrlBuilder urlBuilder = new UrlBuilder(banner.getSchemaUrl());
                    urlBuilder.addParam(MiPushMessage.KEY_TITLE, banner.getTitle());
                    InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
                    String strBuild = urlBuilder.build();
                    Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
                    interfaceC824070WEg.S(context, strBuild);
                    return;
                }
                ((C17AI) C1486800ogV.LIZ(C17AI.class)).py0(context, banner.getSchemaUrl(), new ALambdaS927S0100000_43(banner, 286));
                return;
            }
            UrlBuilder urlBuilder2 = new UrlBuilder(banner.getSchemaUrl());
            IBaseUseHonor userHonor = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getUserHonor();
            if (userHonor == null || userHonor.getLevel() <= 0) {
                i = 0;
            }
            urlBuilder2.addParam("is_first_consume", String.valueOf(i));
            if (map != null) {
                HashMap map2 = (HashMap) map;
                if (map2.size() > 0) {
                    for (Map.Entry entry : map2.entrySet()) {
                        urlBuilder2.addParam((String) entry.getKey(), entry.getValue().toString());
                    }
                }
            }
            RxBus.LIZJ().LIZ(new C1519305qO(urlBuilder2.build(), "banner", 17, banner.getWidth(), banner.getHeight(), 2));
            return;
        }
        UrlBuilder urlBuilder3 = new UrlBuilder(banner.getSchemaUrl());
        urlBuilder3.addParam(MiPushMessage.KEY_TITLE, banner.getTitle());
        InterfaceC824070WEg interfaceC824070WEg2 = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
        String strBuild2 = urlBuilder3.build();
        Intrinsics.checkNotNullExpressionValue(strBuild2, "build(...)");
        interfaceC824070WEg2.S(context, strBuild2);
    }
}
