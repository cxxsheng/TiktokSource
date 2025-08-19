package com.alibaba.gaiax.template;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GXEventBinding {
    public final GXIExpression event;

    private Object[] getObjects() {
        return new Object[]{this.event};
    }

    public final GXEventBinding copy(GXIExpression event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return new GXEventBinding(event);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXEventBinding) {
            return CheckNpe.checkEqual(((GXEventBinding) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXEventBinding:%s", getObjects());
    }

    public final GXIExpression getEvent() {
        return this.event;
    }

    public GXEventBinding(GXIExpression event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
    }
}
