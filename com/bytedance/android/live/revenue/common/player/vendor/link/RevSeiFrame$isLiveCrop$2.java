package com.bytedance.android.live.revenue.common.player.vendor.link;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$isLiveCrop$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public RevSeiFrame$isLiveCrop$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseIsLiveCrop", "parseIsLiveCrop()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        if (((RevSeiFrame) this.receiver).LJIILLIIL() != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
