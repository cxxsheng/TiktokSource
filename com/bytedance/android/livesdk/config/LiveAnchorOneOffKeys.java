package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes34.dex */
public final class LiveAnchorOneOffKeys {
    public final boolean dot_in_room_used;
    public final boolean dot_preview_used;
    public final boolean popup_in_room_used;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.dot_preview_used), Boolean.valueOf(this.dot_in_room_used), Boolean.valueOf(this.popup_in_room_used)};
    }

    public final LiveAnchorOneOffKeys copy(boolean z, boolean z2, boolean z3) {
        return new LiveAnchorOneOffKeys(z, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveAnchorOneOffKeys) {
            return CheckNpe.checkEqual(((LiveAnchorOneOffKeys) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveAnchorOneOffKeys:%s,%s,%s", getObjects());
    }

    public final boolean getDot_in_room_used() {
        return this.dot_in_room_used;
    }

    public final boolean getDot_preview_used() {
        return this.dot_preview_used;
    }

    public final boolean getPopup_in_room_used() {
        return this.popup_in_room_used;
    }

    public LiveAnchorOneOffKeys() {
        this(false, false, false);
    }

    public LiveAnchorOneOffKeys(boolean z, boolean z2, boolean z3) {
        this.dot_preview_used = z;
        this.dot_in_room_used = z2;
        this.popup_in_room_used = z3;
    }
}
