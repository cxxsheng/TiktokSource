package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class LivePlayerStackPrint {
    public final boolean enable_player_print_stack;
    public final int player_stack_depth;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable_player_print_stack), Integer.valueOf(this.player_stack_depth)};
    }

    public final LivePlayerStackPrint copy(boolean z, int i) {
        return new LivePlayerStackPrint(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LivePlayerStackPrint) {
            return CheckNpe.checkEqual(((LivePlayerStackPrint) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LivePlayerStackPrint:%s,%s", getObjects());
    }

    public final boolean getEnable_player_print_stack() {
        return this.enable_player_print_stack;
    }

    public final int getPlayer_stack_depth() {
        return this.player_stack_depth;
    }

    public LivePlayerStackPrint() {
        this(false, 10);
    }

    public LivePlayerStackPrint(boolean z, int i) {
        this.enable_player_print_stack = z;
        this.player_stack_depth = i;
    }
}
