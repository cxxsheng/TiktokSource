package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble;

import X.C07DM;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class BubbleEnv {
    public final RoomContext LIZ;
    public final DataCenter LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(202));

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BubbleEnv)) {
            return false;
        }
        BubbleEnv bubbleEnv = (BubbleEnv) obj;
        return Intrinsics.areEqual(this.LIZ, bubbleEnv.LIZ) && Intrinsics.areEqual(this.LIZIZ, bubbleEnv.LIZIZ);
    }

    public final int hashCode() {
        RoomContext roomContext = this.LIZ;
        int iHashCode = (roomContext == null ? 0 : roomContext.hashCode()) * 31;
        DataCenter dataCenter = this.LIZIZ;
        return iHashCode + (dataCenter != null ? dataCenter.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleEnv(roomContext=");
        sb.append(this.LIZ);
        sb.append(", dataCenter=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C07DM LIZ() {
        return (C07DM) this.LIZJ.getValue();
    }

    public BubbleEnv(RoomContext roomContext, DataCenter dataCenter) {
        this.LIZ = roomContext;
        this.LIZIZ = dataCenter;
    }
}
