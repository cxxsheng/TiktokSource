package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C1651860syj;
import X.InterfaceC21102317bG;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class GiftSearchBusinessState implements InterfaceC21102317bG {

    public static final class Idle extends GiftSearchBusinessState {
    }

    public static final class GiftCombo extends GiftSearchBusinessState {
        public final int comboNum;
        public final ComboState currentStatus;
        public final C1651860syj iconModel;
        public final int position;

        public final int getComboNum() {
            return this.comboNum;
        }

        public final ComboState getCurrentStatus() {
            return this.currentStatus;
        }

        public final C1651860syj getIconModel() {
            return this.iconModel;
        }

        public final int getPosition() {
            return this.position;
        }

        public GiftCombo(int i, int i2, ComboState currentStatus, C1651860syj c1651860syj) {
            Intrinsics.checkNotNullParameter(currentStatus, "currentStatus");
            this.position = i;
            this.comboNum = i2;
            this.currentStatus = currentStatus;
            this.iconModel = c1651860syj;
        }
    }

    public static final class GiftSelected extends GiftSearchBusinessState {
        public final C1651860syj iconModel;
        public final int selectedPosition;
        public final SelectedStatus selectedStatus;

        public final C1651860syj getIconModel() {
            return this.iconModel;
        }

        public final int getSelectedPosition() {
            return this.selectedPosition;
        }

        public final SelectedStatus getSelectedStatus() {
            return this.selectedStatus;
        }

        public GiftSelected(int i, C1651860syj c1651860syj, SelectedStatus selectedStatus) {
            Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
            this.selectedPosition = i;
            this.iconModel = c1651860syj;
            this.selectedStatus = selectedStatus;
        }
    }
}
