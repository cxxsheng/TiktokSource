package com.bytedance.android.live.revenue.common.player.vendor.link;

import X.C21000716zy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$isGameLink$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public RevSeiFrame$isGameLink$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseIfIsGameLink", "parseIfIsGameLink()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        RevSeiFrame revSeiFrame = (RevSeiFrame) this.receiver;
        boolean z = false;
        if (StringsKt__StringsKt.contains$default((CharSequence) revSeiFrame.LIZ, (CharSequence) "multi_view_data", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) revSeiFrame.LIZ, (CharSequence) "horizontal_grids", false, 2, (Object) null)) {
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (((Boolean) C21000716zy.LJIILIIL.getValue(c21000716zy, C21000716zy.LIZIZ[11])).booleanValue()) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
