package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622120sCl {
    public final Context LIZ;
    public final MiddlewareRoomContext LIZIZ;
    public final DataCenter LIZJ;
    public final C1622190sCs LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1622120sCl)) {
            return false;
        }
        C1622120sCl c1622120sCl = (C1622120sCl) obj;
        return Intrinsics.areEqual(this.LIZ, c1622120sCl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1622120sCl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1622120sCl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1622120sCl.LIZLLL);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        MiddlewareRoomContext middlewareRoomContext = this.LIZIZ;
        int iHashCode2 = (iHashCode + (middlewareRoomContext == null ? 0 : middlewareRoomContext.hashCode())) * 31;
        DataCenter dataCenter = this.LIZJ;
        return ((iHashCode2 + (dataCenter != null ? dataCenter.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(context=");
        sb.append(this.LIZ);
        sb.append(", roomContext=");
        sb.append(this.LIZIZ);
        sb.append(", dataCenter=");
        sb.append(this.LIZJ);
        sb.append(", tbDataSource=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1622120sCl(Context context, MiddlewareRoomContext middlewareRoomContext, DataCenter dataCenter, C1622190sCs tbDataSource) {
        Intrinsics.checkNotNullParameter(tbDataSource, "tbDataSource");
        this.LIZ = context;
        this.LIZIZ = middlewareRoomContext;
        this.LIZJ = dataCenter;
        this.LIZLLL = tbDataSource;
    }
}
