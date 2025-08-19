package com.bytedance.android.live.profit.redpacket;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes39.dex */
public abstract class RedPacketAction {

    public static final class Dispose extends RedPacketAction {
        public static final Dispose INSTANCE = new Dispose();
    }

    public static final class MarkEmpty extends RedPacketAction {
        public static final MarkEmpty INSTANCE = new MarkEmpty();
    }

    public static final class MarkExpired extends RedPacketAction {
        public static final MarkExpired INSTANCE = new MarkExpired();
    }

    public static final class Ready extends RedPacketAction {
        public static final Ready INSTANCE = new Ready();
    }

    public static final class Rush extends RedPacketAction {
        public static final Rush INSTANCE = new Rush();
    }

    public static final class MarkRushed extends RedPacketAction {
        public final RedPacketRushResult result;

        private Object[] getObjects() {
            return new Object[]{this.result};
        }

        public final MarkRushed copy(RedPacketRushResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new MarkRushed(result);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof MarkRushed) {
                return CheckNpe.checkEqual(((MarkRushed) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        @Override // com.bytedance.android.live.profit.redpacket.RedPacketAction
        public String toString() {
            return CheckNpe.toStringFormat("RedPacketAction$MarkRushed:%s", getObjects());
        }

        public final RedPacketRushResult getResult() {
            return this.result;
        }

        public MarkRushed(RedPacketRushResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }
    }

    public String toString() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        if (simpleName == null) {
            return "";
        }
        return simpleName;
    }
}
