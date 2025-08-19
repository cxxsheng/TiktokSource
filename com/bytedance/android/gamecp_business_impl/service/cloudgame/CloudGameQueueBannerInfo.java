package com.bytedance.android.gamecp_business_impl.service.cloudgame;

import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameQueueBannerInfo extends BannerInfo {
    public final Function0<Unit> bannerClickListener;
    public final String gameIcon;
    public final Function1<Boolean, Unit> onWindowDismiss;
    public final Function0<Unit> onWindowShow;

    public final Function0<Unit> getBannerClickListener() {
        return this.bannerClickListener;
    }

    public final String getGameIcon() {
        return this.gameIcon;
    }

    public final Function1<Boolean, Unit> getOnWindowDismiss() {
        return this.onWindowDismiss;
    }

    public final Function0<Unit> getOnWindowShow() {
        return this.onWindowShow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CloudGameQueueBannerInfo(String gameIcon, Function0<Unit> bannerClickListener, Function0<Unit> onWindowShow, Function1<? super Boolean, Unit> onWindowDismiss) {
        Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
        Intrinsics.checkNotNullParameter(bannerClickListener, "bannerClickListener");
        Intrinsics.checkNotNullParameter(onWindowShow, "onWindowShow");
        Intrinsics.checkNotNullParameter(onWindowDismiss, "onWindowDismiss");
        this.gameIcon = gameIcon;
        this.bannerClickListener = bannerClickListener;
        this.onWindowShow = onWindowShow;
        this.onWindowDismiss = onWindowDismiss;
    }
}
