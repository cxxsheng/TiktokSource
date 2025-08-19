package com.bytedance.android.live.profit.taskcenter.panel.model;

import X.C1481900oYb;
import X.C21230917w0;
import X.C21231117w2;
import X.InterfaceDialogInterfaceOnDismissListenerC1481950oYg;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PanelInfo {
    public final Context LIZ;
    public final Uri LIZIZ;
    public final Bundle LIZJ;
    public final int LIZLLL;
    public final C21231117w2 LJ;
    public final boolean LJFF;
    public final InterfaceDialogInterfaceOnDismissListenerC1481950oYg LJI;
    public final PropertyOwner<State> LJII;
    public final PropertyOwner LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PanelInfo) {
            return CheckNpe.checkEqual(((PanelInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PanelInfo:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DISMISSED;
        public static final State READY;
        public static final State SHOWING;
        public static final State WAITING;
        public final int value;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("WAITING", 0, 0);
            WAITING = state;
            State state2 = new State("READY", 1, 1);
            READY = state2;
            State state3 = new State("SHOWING", 2, 2);
            SHOWING = state3;
            State state4 = new State("DISMISSED", 3, 3);
            DISMISSED = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public final boolean isAtLeast(State target) {
            Intrinsics.checkNotNullParameter(target, "target");
            if (this.value >= target.value) {
                return true;
            }
            return false;
        }

        public State(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final void LIZIZ(State target, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(target, "target");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelInfo  moveToState  target=");
        sb.append(target);
        sb.append("  dialog=");
        sb.append(dialogInterface);
        ALogger.i("TaskPanelManager", StringBuilderCache.release(sb));
        if (this.LJII.c.isAtLeast(target)) {
            return;
        }
        this.LJII.LIZJ(target);
        int i = C21230917w0.LIZ[target.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ((C1481900oYb) this.LJI).onDismiss(dialogInterface);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                this.LJI.getClass();
                ALogger.i("BaseHybridHandler", "handlePopupSchemaEnqueue---IPanelCallBack---showing");
                return;
            }
            this.LJI.getClass();
            ALogger.i("BaseHybridHandler", "handlePopupSchemaEnqueue---IPanelCallBack---readyToShow");
            return;
        }
        this.LJI.getClass();
        ALogger.i("BaseHybridHandler", "handlePopupSchemaEnqueue---IPanelCallBack---waiting");
    }

    public PanelInfo(Context context, Uri uri, Bundle bundle, int i, C21231117w2 frequencyParams, InterfaceDialogInterfaceOnDismissListenerC1481950oYg callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(frequencyParams, "frequencyParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = uri;
        this.LIZJ = bundle;
        this.LIZLLL = i;
        this.LJ = frequencyParams;
        this.LJFF = false;
        this.LJI = callback;
        PropertyOwner<State> propertyOwner = new PropertyOwner<>(State.WAITING);
        this.LJII = propertyOwner;
        this.LJIIIIZZ = propertyOwner;
    }
}
