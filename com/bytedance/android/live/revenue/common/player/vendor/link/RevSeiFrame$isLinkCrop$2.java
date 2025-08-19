package com.bytedance.android.live.revenue.common.player.vendor.link;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$isLinkCrop$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public RevSeiFrame$isLinkCrop$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseIsLinkCrop", "parseIsLinkCrop()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        if (((RevSeiFrame) this.receiver).LJIILL() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
