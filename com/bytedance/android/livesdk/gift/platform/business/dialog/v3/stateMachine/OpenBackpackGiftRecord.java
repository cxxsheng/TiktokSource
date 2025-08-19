package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import android.content.Context;
import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class OpenBackpackGiftRecord extends GiftUIAction {

    @TraceExclude
    public final Context context;

    public final Context getContext() {
        return this.context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenBackpackGiftRecord(Context context) {
        super(true, "OpenBackpackGiftRecord");
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }
}
