package X;

import com.bytedance.android.live.base.model.message.IRoomIndicatorMessage;
import com.bytedance.android.live.room.incentiveinfo.model.CarouselTabType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605160rlP {
    public final CarouselTabType LIZ;
    public IMessage LIZIZ;
    public Boolean LIZJ;
    public String LIZLLL;
    public Integer LJ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveInfoModel(carouselTabType=");
        sb.append(this.LIZ);
        sb.append(", messageData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1605160rlP(CarouselTabType carouselTabType) {
        Intrinsics.checkNotNullParameter(carouselTabType, "carouselTabType");
        this.LIZ = carouselTabType;
        this.LIZJ = Boolean.TRUE;
        this.LJ = 0;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        CarouselTabType carouselTabType;
        Long l;
        IMessage iMessage;
        IRoomIndicatorMessage iRoomIndicatorMessage;
        IRoomIndicatorMessage iRoomIndicatorMessage2;
        C1605160rlP c1605160rlP;
        if (this == obj) {
            return true;
        }
        Long l2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1605160rlP.class, cls)) {
            return false;
        }
        CarouselTabType carouselTabType2 = this.LIZ;
        if ((obj instanceof C1605160rlP) && (c1605160rlP = (C1605160rlP) obj) != null) {
            carouselTabType = c1605160rlP.LIZ;
        } else {
            carouselTabType = null;
        }
        if (carouselTabType2 != carouselTabType) {
            return false;
        }
        IMessage iMessage2 = this.LIZIZ;
        if ((iMessage2 instanceof IRoomIndicatorMessage) && (iRoomIndicatorMessage2 = (IRoomIndicatorMessage) iMessage2) != null) {
            l = iRoomIndicatorMessage2.b;
        } else {
            l = null;
        }
        C1605160rlP c1605160rlP2 = (C1605160rlP) obj;
        if (c1605160rlP2 != null) {
            iMessage = c1605160rlP2.LIZIZ;
        } else {
            iMessage = null;
        }
        if ((iMessage instanceof IRoomIndicatorMessage) && (iRoomIndicatorMessage = (IRoomIndicatorMessage) iMessage) != null) {
            l2 = iRoomIndicatorMessage.b;
        }
        if (Intrinsics.areEqual(l, l2)) {
            return true;
        }
        return false;
    }
}
