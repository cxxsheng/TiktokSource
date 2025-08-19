package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C1651860syj;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class OpenGiftGroupConfirmDialog implements GiftPanelEffect {
    public final int groupCount;
    public final C1651860syj iconModel;
    public final int position;

    public final int getGroupCount() {
        return this.groupCount;
    }

    public final C1651860syj getIconModel() {
        return this.iconModel;
    }

    public final int getPosition() {
        return this.position;
    }

    public OpenGiftGroupConfirmDialog(C1651860syj iconModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        this.iconModel = iconModel;
        this.groupCount = i;
        this.position = i2;
    }
}
