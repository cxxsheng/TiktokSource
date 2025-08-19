package com.bytedance.android.live.revenue.common.player.vendor.link;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$layoutTypeIndex$2 extends FunctionReferenceImpl implements Function0<Integer> {
    public RevSeiFrame$layoutTypeIndex$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseLayoutTypeIndex", "parseLayoutTypeIndex()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) ((RevSeiFrame) this.receiver).LIZ, "layout_type", 0, false, 6, (Object) null));
    }
}
