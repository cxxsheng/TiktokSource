package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C1651860syj;
import X.InterfaceC21102317bG;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class GiftListBusinessState implements InterfaceC21102317bG {

    public static final class Idle extends GiftListBusinessState {
    }

    public static final class GiftCombo extends GiftListBusinessState {
        public final int comboNum;
        public final ComboState currentStatus;
        public final C1651860syj iconModel;
        public final int position;
        public final int selectCounterPosition;
        public final int selectedPagePosition;
        public final int topicPagerPosition;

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

        public final int getSelectCounterPosition() {
            return this.selectCounterPosition;
        }

        public final int getSelectedPagePosition() {
            return this.selectedPagePosition;
        }

        public final int getTopicPagerPosition() {
            return this.topicPagerPosition;
        }

        public GiftCombo(int i, int i2, int i3, ComboState currentStatus, C1651860syj c1651860syj, int i4, int i5) {
            Intrinsics.checkNotNullParameter(currentStatus, "currentStatus");
            this.selectedPagePosition = i;
            this.position = i2;
            this.comboNum = i3;
            this.currentStatus = currentStatus;
            this.iconModel = c1651860syj;
            this.selectCounterPosition = i4;
            this.topicPagerPosition = i5;
        }
    }

    public static final class GiftSelected extends GiftListBusinessState {
        public final C1651860syj iconModel;
        public final int selectCounterPosition;
        public final int selectedPagePosition;
        public final int selectedPosition;
        public final SelectedStatus selectedStatus;
        public final long selectedTopicId;
        public final int topicPagerPosition;

        public final C1651860syj getIconModel() {
            return this.iconModel;
        }

        public final int getSelectCounterPosition() {
            return this.selectCounterPosition;
        }

        public final int getSelectedPagePosition() {
            return this.selectedPagePosition;
        }

        public final int getSelectedPosition() {
            return this.selectedPosition;
        }

        public final SelectedStatus getSelectedStatus() {
            return this.selectedStatus;
        }

        public final long getSelectedTopicId() {
            return this.selectedTopicId;
        }

        public final int getTopicPagerPosition() {
            return this.topicPagerPosition;
        }

        public GiftSelected(int i, int i2, C1651860syj c1651860syj, SelectedStatus selectedStatus, int i3, int i4, long j) {
            Intrinsics.checkNotNullParameter(selectedStatus, "selectedStatus");
            this.selectedPagePosition = i;
            this.selectedPosition = i2;
            this.iconModel = c1651860syj;
            this.selectedStatus = selectedStatus;
            this.selectCounterPosition = i3;
            this.topicPagerPosition = i4;
            this.selectedTopicId = j;
        }
    }
}
