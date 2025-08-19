package com.bytedance.android.ec.model.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class CartCountChangeEvent {
    public final int count;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.count)};
    }

    public final CartCountChangeEvent copy(int i) {
        return new CartCountChangeEvent(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CartCountChangeEvent) {
            return CheckNpe.checkEqual(((CartCountChangeEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CartCountChangeEvent:%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public CartCountChangeEvent(int i) {
        this.count = i;
    }
}
