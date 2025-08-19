package com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy;

import X.AbstractC1587520rIx;
import X.C1590170rNE;
import X.C1591000rOZ;
import X.InterfaceC1590980rOX;
import X.InterfaceC1591290rP2;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.SelectedMsgABHelper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SelectedMsgBuffer {
    public final InterfaceC1591290rP2 LIZ;
    public final List<InterfaceC1590980rOX> LIZIZ;
    public final Deque<AbstractC1587520rIx<?>> LIZJ;
    public final Deque<AbstractC1587520rIx<?>> LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class DropReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DropReason[] $VALUES;
        public static final DropReason BUFFER_SIZE_LIMIT;
        public static final DropReason OVER_TIME;

        public static EnumEntries<DropReason> getEntries() {
            return $ENTRIES;
        }

        public static DropReason[] values() {
            return (DropReason[]) $VALUES.clone();
        }

        static {
            DropReason dropReason = new DropReason("OVER_TIME", 0);
            OVER_TIME = dropReason;
            DropReason dropReason2 = new DropReason("BUFFER_SIZE_LIMIT", 1);
            BUFFER_SIZE_LIMIT = dropReason2;
            DropReason[] dropReasonArr = {dropReason, dropReason2};
            $VALUES = dropReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dropReasonArr);
        }

        public static DropReason valueOf(String str) {
            return (DropReason) Enum.valueOf(DropReason.class, str);
        }

        public DropReason(String str, int i) {
        }
    }

    public SelectedMsgBuffer(C1591000rOZ selectedDataSource) {
        Intrinsics.checkNotNullParameter(selectedDataSource, "selectedDataSource");
        this.LIZ = selectedDataSource;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayDeque();
        this.LIZLLL = new ArrayDeque();
    }

    public final void LIZ(AbstractC1587520rIx<?> message) {
        int i;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.LIZ.LIZIZ()) {
            i = 50;
        } else {
            i = SelectedMsgABHelper.LIZIZ().LJ;
        }
        C1590170rNE.LIZ(this.LIZJ, i, message, new ALambdaS969S0100000_32(this, 90));
    }
}
