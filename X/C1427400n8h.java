package X;

import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427400n8h {
    public static LiveStickerDialogV2 LIZ(C1427400n8h c1427400n8h, LiveEffectContextFactoryDelegate$Type type, LiveEffectScene liveEffectScene, C1427410n8i dynamicProxy, List stickerApplyInterceptorList, String str, List list, String str2, boolean z, int i) {
        C1431490nFI dataConfig;
        List specialTabList = list;
        boolean z2 = z;
        String defaultTabKey = str2;
        String panel = str;
        if ((i & 16) != 0) {
            panel = C1431860nFt.LIZJ;
        }
        if ((i & 32) != 0) {
            dataConfig = LiveEffectSettings.LIVE_ANCHOR_STICKER_DIALOG_CONFIG.getValue();
        } else {
            dataConfig = null;
        }
        if ((i & 64) != 0) {
            specialTabList = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 128) != 0) {
            defaultTabKey = "hot";
        }
        if ((i & 256) != 0) {
            z2 = false;
        }
        c1427400n8h.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        Intrinsics.checkNotNullParameter(dynamicProxy, "dynamicProxy");
        Intrinsics.checkNotNullParameter(stickerApplyInterceptorList, "stickerApplyInterceptorList");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(dataConfig, "dataConfig");
        Intrinsics.checkNotNullParameter(specialTabList, "specialTabList");
        Intrinsics.checkNotNullParameter(defaultTabKey, "defaultTabKey");
        if (defaultTabKey.length() == 0) {
            defaultTabKey = "hot";
        }
        return new LiveStickerDialogV2(type, liveEffectScene, dynamicProxy, stickerApplyInterceptorList, panel, dataConfig, specialTabList, defaultTabKey, z2);
    }
}
