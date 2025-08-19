package com.bytedance.android.live.revenue.common.player.vendor.link;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$hasMixGrids$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public RevSeiFrame$hasMixGrids$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseHasMixGrids", "parseHasMixGrids()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        if (StringsKt__StringsKt.indexOf$default((CharSequence) ((RevSeiFrame) this.receiver).LIZ, "mix_grids", 0, false, 6, (Object) null) >= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
