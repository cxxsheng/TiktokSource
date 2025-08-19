package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ShowCustomDIYPage implements GiftPanelEffect {
    public final String schemaUrl;

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public ShowCustomDIYPage(String schemaUrl) {
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        this.schemaUrl = schemaUrl;
    }
}
