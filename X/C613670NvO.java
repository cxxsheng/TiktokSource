package X;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynxV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613670NvO {
    public static IECPlayerView LIZ(Context context, String roomID) {
        IECPlayerViewService playerViewService;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (playerViewService = iAdapterService.getPlayerViewService()) != null) {
            if (!HybridLiveBoxForLynxV2.l.getValue().booleanValue() && !HybridLiveBoxForLynxV2.f9073m.getValue().booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            return IECPlayerViewService.DefaultImpls.getPlayView$default(playerViewService, context, null, 0, roomID, "ec_mall_homepage_live_card_preview_native", z, false, IECPlayerViewService.RenderViewType.KEEP_TEXTURE_RENDER_VIEW, null, 320, null);
        }
        return null;
    }
}
