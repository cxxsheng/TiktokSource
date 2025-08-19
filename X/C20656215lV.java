package X;

import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelContext;
import com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem;
import com.ss.android.ugc.aweme.search.vision.share.ShareItemAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15lV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20656215lV extends SSPOutsideShareItem {
    public final InterfaceC1081140e8D LJIIIIZZ;
    public final int LJIIIZ;
    public final Lazy LJIIJ;

    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem
    public final InterfaceC1081140e8D getChannelKey() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
    public final Integer getIconRes() {
        return Integer.valueOf(this.LJIIIZ);
    }

    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem, com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
    public final boolean clickable() {
        this.LJIIJ.getValue().getClass();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem, com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
    public final boolean enable() {
        return ((ShareItemAction) this.LJIIJ.getValue()).canShow();
    }

    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem, com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
    public final void onClick() {
        ((ShareItemAction) this.LJIIJ.getValue()).execute();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20656215lV(ScreenshotPanelContext sContext, ChannelKey channelKey, int i) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        this.LJIIIIZZ = channelKey;
        this.LJIIIZ = i;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS567S0200000_42(sContext, this, 46));
    }
}
