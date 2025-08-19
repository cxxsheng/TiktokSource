package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ShowReceiverDialog implements GiftPanelEffect {
    public final Uri dialogUri;

    public final Uri getDialogUri() {
        return this.dialogUri;
    }

    public ShowReceiverDialog(Uri dialogUri) {
        Intrinsics.checkNotNullParameter(dialogUri, "dialogUri");
        this.dialogUri = dialogUri;
    }
}
