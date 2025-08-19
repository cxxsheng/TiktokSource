package X;

import Y.AObjectS38S0000000_30;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;

/* renamed from: X.0njI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450090njI {
    public Pair<RoomContext, Disposable> LIZ;
    public final DataCenter LIZIZ;
    public final Context LIZJ;

    public final RoomContext LIZ() {
        if (this.LIZ == null) {
            this.LIZ = C183P.LIZ(new AObjectS38S0000000_30(5));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CreateRoomContext this=");
            sb.append(hashCode());
            sb.append(" context=");
            sb.append(this.LIZ.getFirst().hashCode());
            ALogger.i("LiveBroadcastFragment", StringBuilderCache.release(sb));
        }
        this.LIZ.getFirst().yl1().setValue(this.LIZIZ);
        return this.LIZ.getFirst();
    }

    public C1450090njI(Context context, DataCenter dataCenter) {
        this.LIZIZ = dataCenter;
        this.LIZJ = context;
    }
}
