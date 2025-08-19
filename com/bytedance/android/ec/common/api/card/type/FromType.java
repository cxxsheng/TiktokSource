package com.bytedance.android.ec.common.api.card.type;

/* loaded from: classes7.dex */
public final class FromType {
    public final int LIZ;

    public final int getFromType() {
        return this.LIZ;
    }

    public final boolean isFromLive() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public final boolean isFromStore() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public FromType(int i) {
        this.LIZ = i;
    }
}
