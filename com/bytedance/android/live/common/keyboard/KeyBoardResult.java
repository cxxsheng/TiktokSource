package com.bytedance.android.live.common.keyboard;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class KeyBoardResult {
    public final boolean LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KeyBoardResult) {
            return CheckNpe.checkEqual(((KeyBoardResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KeyBoardResult:%s,%s", LIZ());
    }

    public final int getKeyboardHeight() {
        return this.LIZIZ;
    }

    public final boolean getKeyboardVisible() {
        return this.LIZ;
    }

    public KeyBoardResult(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
