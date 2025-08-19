package com.bytedance.android.live.base;

import X.InterfaceC18487075u;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class EpisodePlayItemDelegate implements InterfaceC18487075u {
    public final Episode a;

    @Override // X.C0B2E
    public final long getId() {
        return this.a.getIdExt();
    }

    @Override // X.InterfaceC18487075u
    public final String getRequestId() {
        return this.a.getRequestId();
    }

    @Override // X.C0B2E
    public final IUser author() {
        User owner = getOwner();
        if (owner == null) {
            return new User();
        }
        return owner;
    }

    @Override // X.C0B2E
    public final String getMixId() {
        String mixId = this.a.getMixId();
        Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
        return mixId;
    }

    @Override // X.InterfaceC18487075u
    public final User getOwner() {
        return (User) ModelUtilsKt.LIZ(User.class, this.a.getOwner());
    }

    public EpisodePlayItemDelegate(Episode episode) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        this.a = episode;
    }
}
