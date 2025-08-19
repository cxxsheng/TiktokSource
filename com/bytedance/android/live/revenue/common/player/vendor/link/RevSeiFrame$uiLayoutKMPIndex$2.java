package com.bytedance.android.live.revenue.common.player.vendor.link;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public /* synthetic */ class RevSeiFrame$uiLayoutKMPIndex$2 extends FunctionReferenceImpl implements Function0<Integer> {
    public RevSeiFrame$uiLayoutKMPIndex$2(Object obj) {
        super(0, obj, RevSeiFrame.class, "parseUILayoutKMPIndex", "parseUILayoutKMPIndex()I", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) ((RevSeiFrame) this.receiver).LIZ, "ui_layout_kmp", 0, false, 6, (Object) null));
    }
}
