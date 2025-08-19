package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicAreaBadge {
    public final long LIZ;
    public final IImageModel LIZIZ;

    public final IImageModel getBadgeImage() {
        return this.LIZIZ;
    }

    public final long getBadgeType() {
        return this.LIZ;
    }

    public PublicAreaBadge(long j, IImageModel badgeImage) {
        Intrinsics.checkNotNullParameter(badgeImage, "badgeImage");
        this.LIZ = j;
        this.LIZIZ = badgeImage;
    }
}
