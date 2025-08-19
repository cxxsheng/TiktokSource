package X;

import com.bytedance.android.livesdk.message.model.AnchorRoomDataChangeMessage;
import com.bytedance.android.livesdk.model.UserInfoSubTitleAnimEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ry4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613010ry4 implements InterfaceC1613350ryc {
    public final AbstractC1612870rxq LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public UserInfoSubTitleAnimEvent LJ;
    public IMessage LJFF;

    @Override // X.InterfaceC1613350ryc
    public final AbstractC1612870rxq getTabType() {
        return this.LIZ;
    }

    public final int hashCode() {
        return hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfoTabModel(tabType=");
        sb.append(this.LIZ);
        sb.append(", renderType=");
        sb.append(this.LIZIZ);
        sb.append(", isAnchor=");
        sb.append(this.LIZJ);
        sb.append(", tabLine=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1613010ry4(C1613180ryL tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = tabType;
        this.LIZLLL = 1;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        Long lValueOf;
        AnchorRoomDataChangeMessage anchorRoomDataChangeMessage;
        AnchorRoomDataChangeMessage anchorRoomDataChangeMessage2;
        if (this == obj) {
            return true;
        }
        Long lValueOf2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1613010ry4.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.room.navi.userinfo_p.flipper.business.model.UserInfoTabModel");
        C1613010ry4 c1613010ry4 = (C1613010ry4) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1613010ry4.LIZ)) {
            return false;
        }
        IMessage iMessage = this.LJFF;
        if ((iMessage instanceof AnchorRoomDataChangeMessage) && (anchorRoomDataChangeMessage2 = (AnchorRoomDataChangeMessage) iMessage) != null) {
            lValueOf = Long.valueOf(anchorRoomDataChangeMessage2.a);
        } else {
            lValueOf = null;
        }
        IMessage iMessage2 = c1613010ry4.LJFF;
        if ((iMessage2 instanceof AnchorRoomDataChangeMessage) && (anchorRoomDataChangeMessage = (AnchorRoomDataChangeMessage) iMessage2) != null) {
            lValueOf2 = Long.valueOf(anchorRoomDataChangeMessage.a);
        }
        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return true;
        }
        return false;
    }
}
