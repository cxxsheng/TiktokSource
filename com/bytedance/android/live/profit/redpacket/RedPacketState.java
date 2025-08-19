package com.bytedance.android.live.profit.redpacket;

import X.C17SY;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes39.dex */
public abstract class RedPacketState {
    public final C17SY info;

    public static final class Rushed extends RedPacketState {
        public final RedPacketRushResult result;

        public final RedPacketRushResult getResult() {
            return this.result;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rushed(C17SY info, RedPacketRushResult result) {
            super(info);
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }
    }

    public final C17SY getInfo() {
        return this.info;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName());
        sb.append('(');
        sb.append(this.info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public RedPacketState(C17SY c17sy) {
        this.info = c17sy;
    }

    public static final class Available extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Available(C17SY info) {
            super(info);
            Intrinsics.checkNotNullParameter(info, "info");
        }
    }

    public static final class Disposed extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disposed(C17SY info) {
            super(info);
            Intrinsics.checkNotNullParameter(info, "info");
        }
    }

    public static final class Empty extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Empty(C17SY info) {
            super(info);
            Intrinsics.checkNotNullParameter(info, "info");
        }
    }

    public static final class Expired extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Expired(C17SY info) {
            super(info);
            Intrinsics.checkNotNullParameter(info, "info");
        }
    }

    public static final class Rushing extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rushing(C17SY info) {
            super(info);
            Intrinsics.checkNotNullParameter(info, "info");
        }
    }

    public static final class Waiting extends RedPacketState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Waiting(C17SY info) {
            super(info);
            Intrinsics.checkNotNullParameter(info, "info");
        }
    }
}
