package com.bytedance.android.live.revlink.aio.impl;

import X.C07VH;
import X.C20954616sX;
import X.InterfaceC20901816k1;
import X.InterfaceC20946916rI;
import X.InterfaceC20964616u9;
import X.InterfaceC20983116x8;
import X.InterfaceC20983216x9;
import X.InterfaceC20988316xy;
import com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AutoMatchService implements InterfaceC20988316xy, C07VH {
    public final InterfaceC20901816k1 a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes8.dex */
    public static final class AutoMatchEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AutoMatchEvent[] $VALUES;
        public static final AutoMatchEvent CANCEL;
        public static final AutoMatchEvent ERROR;
        public static final AutoMatchEvent MATCHED;
        public static final AutoMatchEvent START;
        public static final AutoMatchEvent TIMEOUT;
        public static final AutoMatchEvent UNDEFINED;

        public static EnumEntries<AutoMatchEvent> getEntries() {
            return $ENTRIES;
        }

        public static AutoMatchEvent[] values() {
            return (AutoMatchEvent[]) $VALUES.clone();
        }

        static {
            AutoMatchEvent autoMatchEvent = new AutoMatchEvent("UNDEFINED", 0);
            UNDEFINED = autoMatchEvent;
            AutoMatchEvent autoMatchEvent2 = new AutoMatchEvent("START", 1);
            START = autoMatchEvent2;
            AutoMatchEvent autoMatchEvent3 = new AutoMatchEvent("CANCEL", 2);
            CANCEL = autoMatchEvent3;
            AutoMatchEvent autoMatchEvent4 = new AutoMatchEvent("MATCHED", 3);
            MATCHED = autoMatchEvent4;
            AutoMatchEvent autoMatchEvent5 = new AutoMatchEvent("TIMEOUT", 4);
            TIMEOUT = autoMatchEvent5;
            AutoMatchEvent autoMatchEvent6 = new AutoMatchEvent("ERROR", 5);
            ERROR = autoMatchEvent6;
            AutoMatchEvent[] autoMatchEventArr = {autoMatchEvent, autoMatchEvent2, autoMatchEvent3, autoMatchEvent4, autoMatchEvent5, autoMatchEvent6};
            $VALUES = autoMatchEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(autoMatchEventArr);
        }

        public static AutoMatchEvent valueOf(String str) {
            return (AutoMatchEvent) Enum.valueOf(AutoMatchEvent.class, str);
        }

        public AutoMatchEvent(String str, int i) {
        }
    }

    public AutoMatchService(InterfaceC20901816k1 interfaceC20901816k1) {
        this.a = interfaceC20901816k1;
    }

    @Override // X.InterfaceC20988316xy
    public final void updateAutoMatchState(long j, int i) {
        InterfaceC20946916rI interfaceC20946916rIZ0;
        List<InterfaceC20983216x9> listeners;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20964616u9 interfaceC20964616u9O1;
        ArrayList<InterfaceC20983116x8> listeners2;
        if (!C20954616sX.LIZ) {
            return;
        }
        int i2 = (int) j;
        if (i2 != 1 && i2 != 12) {
            if ((i2 == 4 || i2 == 9 || i2 == 10 || i2 == 11 || i2 == 6 || i2 == 7) && (interfaceC20901816k1 = this.a) != null && (interfaceC20964616u9O1 = interfaceC20901816k1.O1()) != null && (listeners2 = interfaceC20964616u9O1.getListeners()) != null) {
                Iterator<InterfaceC20983116x8> it = listeners2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC20983116x8 next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LLIIIJ(i, i2);
                }
                return;
            }
            return;
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.a;
        if (interfaceC20901816k12 != null && (interfaceC20946916rIZ0 = interfaceC20901816k12.Z0()) != null && (listeners = interfaceC20946916rIZ0.getListeners()) != null) {
            Iterator<InterfaceC20983216x9> it2 = listeners.iterator();
            while (it2.hasNext()) {
                it2.next().LLIIIJ(i, i2);
            }
        }
    }

    @Override // X.InterfaceC20988316xy
    public final void updateAutoMatchPredictWaitTime(long j, long j2, long j3, IAutoMatchPreviewUser previewUser) {
        InterfaceC20946916rI interfaceC20946916rIZ0;
        List<InterfaceC20983216x9> listeners;
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC20964616u9 interfaceC20964616u9O1;
        ArrayList<InterfaceC20983116x8> listeners2;
        Intrinsics.checkNotNullParameter(previewUser, "previewUser");
        if (!C20954616sX.LIZ) {
            return;
        }
        int i = (int) j;
        if (i != 1 && i != 12) {
            if ((i == 4 || i == 9 || i == 10 || i == 11 || i == 6 || i == 7) && (interfaceC20901816k1 = this.a) != null && (interfaceC20964616u9O1 = interfaceC20901816k1.O1()) != null && (listeners2 = interfaceC20964616u9O1.getListeners()) != null) {
                Iterator<InterfaceC20983116x8> it = listeners2.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC20983116x8 next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LLLIILIL(j2, j3, previewUser);
                }
                return;
            }
            return;
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.a;
        if (interfaceC20901816k12 != null && (interfaceC20946916rIZ0 = interfaceC20901816k12.Z0()) != null && (listeners = interfaceC20946916rIZ0.getListeners()) != null) {
            Iterator<InterfaceC20983216x9> it2 = listeners.iterator();
            while (it2.hasNext()) {
                it2.next().LLLIILIL(j2, j3, previewUser);
            }
        }
    }

    @Override // X.InterfaceC20988316xy
    public final void updateMatchBell(long j, String precisionMatchId, long j2, long j3, int i, IBattlePrecisionMatcher ownerAnchor, IBattlePrecisionMatcher oppositeAnchor) {
        Intrinsics.checkNotNullParameter(precisionMatchId, "precisionMatchId");
        Intrinsics.checkNotNullParameter(ownerAnchor, "ownerAnchor");
        Intrinsics.checkNotNullParameter(oppositeAnchor, "oppositeAnchor");
        boolean z = C20954616sX.LIZ;
        boolean z2 = C20954616sX.LIZ;
    }
}
