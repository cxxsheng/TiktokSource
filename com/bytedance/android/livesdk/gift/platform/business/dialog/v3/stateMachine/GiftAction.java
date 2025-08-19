package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC289520BGh;
import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class GiftAction implements InterfaceC289520BGh {
    public final long createTs;

    @TraceExclude
    public final boolean needListen;

    @TraceExclude
    public final String tag;

    public final long getCreateTs() {
        return this.createTs;
    }

    public final boolean getNeedListen() {
        return this.needListen;
    }

    public final String getTag() {
        return this.tag;
    }

    public String toString() {
        return this.tag;
    }

    public GiftAction(boolean z, String tag, long j) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.needListen = z;
        this.tag = tag;
        this.createTs = j;
    }
}
