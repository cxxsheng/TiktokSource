package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftTopVisibleChanged implements GiftPanelEffect {
    public final boolean isSearch;
    public final int pagerPosition;
    public final int selectedPosition;
    public final UpdateTopViewSource source;
    public final boolean visible;

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final UpdateTopViewSource getSource() {
        return this.source;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final boolean isSearch() {
        return this.isSearch;
    }

    public GiftTopVisibleChanged(boolean z, int i, int i2, UpdateTopViewSource source, boolean z2) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.visible = z;
        this.pagerPosition = i;
        this.selectedPosition = i2;
        this.source = source;
        this.isSearch = z2;
    }
}
