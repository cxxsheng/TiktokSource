package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerActivity;

/* renamed from: X.0uCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699000uCl {
    public static final void LIZ(VideoPlayEvent videoPlayEvent) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d0", null);
        btmItemBuilder.withBtmPage(CompilationInnerActivity.L1);
        videoPlayEvent.LIZLLL("btm_id", btmSDK.obtainEventBtmParams(btmItemBuilder.build()));
    }
}
