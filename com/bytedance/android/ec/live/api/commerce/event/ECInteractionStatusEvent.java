package com.bytedance.android.ec.live.api.commerce.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECInteractionStatusEvent {
    public final Status LIZ;

    public static abstract class Status {
        public /* synthetic */ Status(int i) {
            this();
        }

        public Status() {
        }

        public static final class Hide extends Status {
            public static final Hide INSTANCE = new Hide();

            public Hide() {
                super(0);
            }
        }

        public static final class Show extends Status {
            public static final Show INSTANCE = new Show();

            public Show() {
                super(0);
            }
        }
    }

    public final Status getStatus() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECInteractionStatusEvent:%s", this.LIZ);
    }

    public ECInteractionStatusEvent(Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECInteractionStatusEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ECInteractionStatusEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
